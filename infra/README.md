# Documentação de Infraestrutura - SIAES

Esta documentação descreve a infraestrutura como código (IaC) do projeto SI AES, implementada com Terraform na AWS.

## 🎯 Visão Geral

A infraestrutura é composta por:

- **VPC**: Rede isolada com subnets públicas e privadas
- **EKS**: Cluster Kubernetes gerenciado
- **RDS PostgreSQL**: Banco de dados gerenciado
- **ECR**: Registro de imagens Docker
- **AWS Load Balancer Controller**: Gerenciamento de load balancers
- **S3 Backend**: Armazenamento do estado do Terraform

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────────────────┐
│                AWS Cloud (us-east-1)                    │
│                                                         │
│  ┌──────────────────────────────────────────────────┐   │
│  │              VPC (10.0.0.0/16)                   │   │
│  │                                                  │   │
│  │  ┌──────────────┐      ┌──────────────┐          │   │
│  │  │ Subnets      │      │ Subnets      │          │   │
│  │  │ Públicas     │      │ Privadas     │          │   │
│  │  │              │      │              │          │   │
│  │  │ • NAT Gateway│      │ • EKS Nodes  │          │   │
│  │  │ • IGW        │      │ • RDS        │          │   │
│  │  └──────────────┘      └──────────────┘          │   │
│  └──────────────────────────────────────────────────┘   │
│                                                         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐   │
│  │ ECR          │  │ S3 Backend   │  │ ALB          │   │
│  │ siaes-image  │  │ tf-state     │  │ (dinâmico)   │   │
│  └──────────────┘  └──────────────┘  └──────────────┘   │
└─────────────────────────────────────────────────────────┘
```

## 📦 Componentes

### VPC (`vpc.tf`)
- CIDR: `10.0.0.0/16`
- 3 zonas de disponibilidade (us-east-1a, 1b, 1c)
- Subnets públicas: `10.0.101.0/24`, `10.0.102.0/24`, `10.0.103.0/24`
- Subnets privadas: `10.0.1.0/24`, `10.0.2.0/24`, `10.0.3.0/24`
- NAT Gateway (single para economia)

### EKS (`eks.tf`)
- Kubernetes versão: `1.33`
- Node Group: `t3.medium` (AL2023)
- Scaling: Min 1, Max 3, Desired 1
- Addons: CoreDNS, kube-proxy, VPC-CNI, Pod Identity

### RDS (`rds.tf`)
- PostgreSQL 15.15
- Instance: `db.t3.micro`
- Storage: 20-100GB (auto-scaling, criptografado)
- Database: `siaes`
- Acesso apenas dentro da VPC

### ECR (`ecr.tf`)
- Repository: `siaes-image`
- Image scanning habilitado
- Lifecycle policy: mantém 2 imagens mais recentes

### Backend (`backend.tf`)
- Bucket S3: `tf-state-backend-siaes`
- Key: `siaes/terraform.tfstate`

## 🚀 Como Funciona

### 1. Infraestrutura (Terraform) - Manual

A criação e atualização da infraestrutura é feita **manualmente** executando os comandos Terraform:

```bash
cd infra

# Configurar variáveis
cp terraform.tfvars.example terraform.tfvars
# Editar terraform.tfvars com cluster_name e db_password

# Inicializar
terraform init

# Planejar mudanças
terraform plan

# Aplicar (cria/atualiza infraestrutura)
terraform apply
```

**Pré-requisitos:**
- Terraform instalado
- AWS CLI configurado
- Bucket S3 criado para backend:
  ```bash
  aws s3 mb s3://tf-state-backend-siaes --region us-east-1
  aws s3api put-bucket-versioning \
    --bucket tf-state-backend-siaes \
    --versioning-configuration Status=Enabled
  ```

### 2. Deploy da Aplicação - Automático via GitHub Actions

O deploy da aplicação é **automático** através do GitHub Actions. Ao fazer push para a branch `terraform-kubernets`, o workflow `.github/workflows/deploy.yml` é executado:

```
Push para master (terraform-kubernets)
    ↓
GitHub Actions Trigger
    ↓
┌─────────────────────────────────────┐
│ Job 1: build-and-push               │
│  • Build Docker image               │
│  • Push para ECR                    │
└─────────────────────────────────────┘
    ↓
┌─────────────────────────────────────┐
│ Job 2: deploy                       │
│  • Configurar kubectl               │
│  • Aplicar Secrets                  │
│  • Aplicar Manifests (k8s/prod/)    │
│  • Verificar rollout                │
└─────────────────────────────────────┘
```

**Secrets necessários no GitHub:**
- `AWS_ACCESS_KEY_ID`
- `AWS_SECRET_ACCESS_KEY`
- `AWS_REGION`
- `AWS_ACCOUNT_ID`
- `AWS_EKS_CLUSTER_NAME`
- `AWS_ECR_REPO`
- `APP_DB_PASSWORD`
- `APP_API_TOKEN_SECRET`

## 📁 Estrutura de Arquivos

```
infra/
├── backend.tf              # Backend S3
├── providers.tf            # Providers AWS e Helm
├── variables.tf            # Variáveis
├── terraform.tfvars        # Valores (não versionado)
├── terraform.tfvars.example
├── vpc.tf                  # VPC
├── eks.tf                  # EKS + Load Balancer Controller
├── rds.tf                  # RDS PostgreSQL
├── ecr.tf                  # ECR
└── README.md              # Esta documentação
```

## ⚙️ Variáveis

| Variável | Padrão | Descrição |
|----------|--------|-----------|
| `cluster_name` | `siaes-cluster` | Nome do cluster EKS |
| `db_password` | - | Senha do PostgreSQL (sensitive) |

## 🔧 Comandos Úteis

### Terraform
```bash
terraform init          # Inicializar
terraform plan          # Ver mudanças
terraform apply         # Aplicar mudanças
terraform destroy       # Destruir tudo (cuidado!)
terraform output        # Ver outputs
```


### Configurar kubectl
```bash
aws eks update-kubeconfig --name siaes-cluster --region us-east-1
```

### Verificar Recursos
```bash
# EKS
aws eks describe-cluster --name siaes-cluster --region us-east-1
kubectl get nodes

# RDS
aws rds describe-db-instances --db-instance-identifier siaes-cluster-postgres

# ECR
aws ecr describe-repositories --repository-names siaes-image
```

## 📝 Notas Importantes

- **Versão Kubernetes**: A versão `1.33` pode não estar disponível. Verifique versões disponíveis e ajuste em `eks.tf` se necessário
- **Custos**: Estimativa ~$150-200/mês (desenvolvimento)
- **Produção**: Considere múltiplos NAT Gateways e instâncias maiores
- **Segurança**: RDS não é público, apenas acessível da VPC

## 🔄 Fluxo Completo

1. **Setup inicial** (uma vez):
   - Criar bucket S3
   - Configurar `terraform.tfvars`
   - Executar `terraform apply` (manual)

2. **Desenvolvimento**:
   - Fazer push para `terraform-kubernets`
   - GitHub Actions faz deploy automático

3. **Atualizar infraestrutura** (quando necessário):
   - Modificar arquivos `.tf`
   - Executar `terraform apply` (manual)
