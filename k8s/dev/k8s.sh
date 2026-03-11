#!/bin/bash

set -e

APP_IMAGE="soat_fiap_t13-app:latest"
PORT=8080
STRESS_URL="http://localhost:${PORT}/swagger-ui/index.html"

check_image() {
  echo "🐳 Verificando imagem no Minikube..."
  if ! minikube image ls | grep -q "$APP_IMAGE"; then
    echo "⬆️  Imagem não encontrada no Minikube. Enviando..."
    minikube image load $APP_IMAGE
  else
    echo "✅ Imagem '$APP_IMAGE' já existe no Minikube. Pulando upload."
  fi
}

deploy() {
  trap rollback ERR

  check_image

  echo "🚀 Aplicando recursos do PostgreSQL..."
  kubectl apply -f database/

  echo "⚙️  Aplicando recursos da aplicação SIAES..."
  kubectl apply -f app/

  echo "🌐 Aplicando Ingress..."
  kubectl apply -f ingress.yaml

  echo "✅ Deploy concluído com sucesso!"
  kubectl get pods -o wide
}

destroy() {
  echo "🗑️  Removendo todos os recursos da aplicação..."
  kubectl delete -f ingress.yaml --ignore-not-found
  kubectl delete -f app/ --ignore-not-found
  kubectl delete -f database/ --ignore-not-found

  echo "✨ Ambiente limpo!"
}

rollback() {
  echo "⚠️  Falha detectada! Iniciando rollback..."
  kubectl delete -f ingress.yaml
  kubectl delete -f app/
  kubectl delete -f database/
  echo "🧹 Rollback concluído."
}

stress() {
  echo "🔥 Iniciando stress test com 5 loops simultâneos..."

  echo "🔗 Iniciando port-forward do pod 'siaes' para localhost:${PORT}..."
  kubectl port-forward deployment/siaes ${PORT}:8080 &
  PORT_FORWARD_PID=$!

  sleep 2

  echo "URL de teste: $STRESS_URL"
  echo "Pressione CTRL+C para parar."

  for i in {1..5}; do
    (
      while true; do
        curl -so /dev/null -w "[$i] %{http_code} %{time_total}s\n" "$STRESS_URL"
        sleep 0.05
      done
    ) &
    echo "➡️  Loop $i iniciado"
  done

  trap "echo '🛑 Parando port-forward...'; kill $PORT_FORWARD_PID; exit" SIGINT

  wait
}

case "$1" in
  deploy) deploy ;;
  destroy) destroy ;;
  stress) stress ;;
  *) echo "Uso: $0 {deploy|destroy|stress}" ;;
esac