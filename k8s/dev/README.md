# Como testar manifests do Kubernetes localmente?
Para testar localmente os manifests do Kubernetes antes de aplicá-los em um cluster, você pode seguir os passos abaixo:

1. **Instalar o Minikube**: O Minikube é uma ferramenta que facilita a execução do Kubernetes localmente. Você pode instalá-lo seguindo as instruções na [documentação oficial do Minikube](https://minikube.sigs.k8s.io/docs/start/).
2. **Iniciar o Minikube**: Após a instalação, inicie o Minikube com o comando:
   ```bash
    minikube start --driver=docker --memory=4096 --cpus=2
   ```
3. **Realizar o build da imagem do projeto**: Na raiz do projeto, rode o seguinte comando para gerar a imagem do projeto:
```bash
docker build -t soat_fiap_t13-app:latest .
```
4. **Aplicar os Manifests**: Para isso rode o script de deploy localizado em `k8s/dev/k8s.sh`:
   ```bash
   chmod +x ./k8s
   ./k8s.sh deploy
   ```
   > Isso aplicará todos os manifests do Kubernetes no cluster local do Minikube.

4. **Verificar os Recursos**: Você pode verificar se os recursos foram criados corretamente usando os comandos:
   ```bash
   kubectl get pods
   kubectl get services
   kubectl get ingress
   ```
5. **Instale o Metrics Server e o Ingress**: Para monitorar o uso de recursos do cluster e gerenciar o acesso externo às aplicações, ative o Metrics Server e o Ingress com os comandos abaixo:
   ```bash
   minikube addons enable metrics-server
   minikube addons enable ingress
   ```
6. **Monitore o HPA** Abra um terminal e deixe aberto e rode o seguinte comando para monitorar a escala horizontal
   ```bash
   kubectl get hpa --watch
   ```

> Geralmente, demora uns 2 minutos para o Métrics começar coletar as métricas.
   
7. **Gerando Carga de Trabalho**: Para testar o Horizontal Pod Autoscaler (HPA), precisamos gerar uma carga de trabalho

```bash
./k8s.sh stress
```

> Veja subir até 3 replicas, após atingir este pico, cancele o stress e aguarde uns minutos para voltar a 1 replica.