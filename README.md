

# Pós Tech FIAP - Tech Challenge - Grupo 58

## SIAES - Sistema de Gestão Integrada (Fase 02)

![SIAES](https://img.shields.io/badge/SIAES-Sistema%20de%20Gest%C3%A3o-blue)

<div align="center">

### 👨‍💼👩‍💼‍ Autores

Este é um projeto desenvolvido por:

![](https://img.shields.io/badge/RM367742-Douglas%20Andrade%20Severa-blue)
<br>
![](https://img.shields.io/badge/RM367169-Edmar%20Dias%20Santos-blue)
<br>
![](https://img.shields.io/badge/RM362288-Felipe%20Martines%20Kurjata-blue)
<br>
![](https://img.shields.io/badge/RM368027-Maximiliano%20Provença%20de%20Andrade-blue)
<br>
![](https://img.shields.io/badge/RM367946-Vinícius%20Louzada%20Valente-blue)
</div>

Bem-vindo(a) ao projeto **SOAT FIAP**! Este repositório faz parte da **Pós-Graduação em Arquitetura de Software da FIAP (fase 02)**, e tem como objetivo demonstrar a evolução de suas funcionalidades onde a aplicação foi desenvolvida em **Java** com **Spring Boot** e persistência de dados em **PostgreSQL**, além de estar preparada para execução em **Docker**.
O foco desta fase é transformar uma aplicação funcional em uma solução de nível empresarial, priorizando resiliência, automação de infraestrutura e qualidade de código através de Clean Code.

## 💻 O problema

Após a implantação do sistema inicial para gestão de ordens de
serviço, veículos, clientes e controle de peças, a oficina mecânica conquistou
maior eficiência no atendimento. Porém, com o aumento da demanda, a
expansão para novas unidades e a necessidade de garantir alta disponibilidade
do sistema, surgiu a necessidade de evoluir a aplicação. Agora, a oficina
busca:

* Reduzir riscos operacionais por meio de infraestrutura escalável;
* Automatizar o provisionamento e o deploy do ambiente;
* Melhorar a qualidade e a organização do código, mantendo a evolução sustentável;
* Preparar a aplicação para suportar grandes volumes de ordens de serviço em horários de pico, com escalabilidade dinâmica.

O objetivo é evoluir a aplicação desenvolvida anteriormente para garantir qualidade, resiliência e escalabilidade, incorporando práticas modernas de infraestrutura e automação..

Link da explicação do projeto: https://www.youtube.com/watch?v=7FwvDX7eNpA

### Pontos de Atenção da Fase

* **Escalabilidade Dinâmica**: Preparar o sistema para suportar picos de demanda em grandes volumes;

* **Resiliência Operacional**: Reduzir riscos de downtime através de infraestrutura moderna seguindo os principais metodos no mercado;

* **Automação (CI/CD)**: Criação de um ambiente automatizado garantindo um ambiente saúdavel e livre de falhas desde os teste unitário até o deploy;

* **Arquitetura Limpa**: Refatoração e manutenção do código seguindo os princípios da Clean Architecture.

## 🛠 Stack Tecnológica
[![Java](https://img.shields.io/badge/java_21-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)](https://docs.oracle.com/en/java/javase/21/)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)
[![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)](https://docs.spring.io/spring-boot/documentation.html)
[![PostgreSQL](https://img.shields.io/badge/postgresql-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/docs/current/)
[![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://docs.docker.com/manuals/)
[![Swagger](https://img.shields.io/badge/-Swagger-%23Clojure?style=for-the-badge&logo=swagger&logoColor=white)](https://swagger.io/docs/)


## 💫 Como Este Projeto se Destaca

1. **Kubernetes (K8s)**: Orquestração dos containers para garantir escalabilidade horizontal dinâmica (HPA);
2. **Clean Architecture**: Desenvolvimento de Software em camadas independentes, separando dominio, regras de negócio e pontos mais técnicos;
3. **GitHub Actions**: Ferramenta de CI/CD que automatiza build, testes e deploy diretamente no GitHub;
4. **Uso de PostgreSQL**: Utiliza banco de dados relacional com esquema rígido, garantindo integridade referencial, suporte avançado a transações e consultas SQL otimizadas;
5. **Documentação com Swagger**: A aplicação inclui uma interface Swagger para facilitar a exploração das APIs, tornando o desenvolvimento e testes mais ágeis;


## 🏗️ Arquitetura de Desenvolvimento

A escolha da arquitetura foi a Clean Architecture porque ela demonstra ser mais completa no quesito das camadas, protegendo o núcleo da regra de negócio, frameworks são de fácil de substituição e assim facilitando a evolução do projeto

![img_clean_archicteture](https://github.com/user-attachments/assets/083fa179-5202-4016-a975-d5165f8b67cb)


1. **Domain (O Coração)**

Camada mais interna, aqui ficam as regras de negócio essenciais. Ela não conhece bancos de dados, frameworks ou APIs.

* **Model**: Elas representam os objetos de negócio e suas validações internas.
* **Enums**: Definições constantes que moldam o negócio .
* **Events**: Define os eventos na camada de domínio. São apenas definições, sem a lógica de disparo.

2. **Application (Casos de Uso)**

Esta camada coordena o fluxo de dados para e das entidades. Ela contém as regras de negócio da aplicação

* **UseCase**: Cada arquivo aqui representa uma ação específica que executa um fluxo de negócio que o usuário pode realizar no sistema.
* **Gateways (Interfaces)**: São contratos que a camada de aplicação usa para se comunicar com o mundo externo 
* **Event**: Contém a lógica de que prepara o evento para integrar com o framework 

3. **Interfaces (Adaptadores)**

Camada de entrada e saída dos dados, ele converte os dados do formato mais conveniente para as camadas (como por exemplo HTTP), para o formato usado pelos Casos de Uso e Entidades.

* **Controller**: Onde ficam os endpoints da API. Eles recebem a requisição e chamam os use Case correspondentes.
* **Dto**: Objetos de transferência de dados (Request/Response). Servem para não expor suas entidades diretamente na API.
* **Listener**: Adaptadores que monitoram os eventos e reagem a eles, fazendo a ponte entre o evento disparado e a ação necessária.

4. **Infrastructure (Frameworks e Drivers)**

A camada mais externa, camadas dos recursos mais tecnicos, aqui tudo pode ser trocado e a camada de domínio e regras de negócios continuaram intactas.

* **Config**: Configurações de infraestrutura (Segurança, Swagger, CORS).
* **Gateways**:São inplementações que conectam os Ports da aplicação a infra (JPA, serviços, etc).
* **Persistence**:Aqui a camada de persistência do JPA e Spring Data


## 🛠️ Infraestrutura e Escalabilidade

A solução foi projetada para alta disponibilidade e escalabilidade dinâmica, utilizando recursos nativos de nuvem e orquestração de containers:

* **Orquestração (Kubernetes)**: O cluster gerencia o ciclo de vida da aplicação, garantindo que o estado desejado seja mantido;
* **Exposição de Serviço (AWS ALB Ingress)**: Utilizamos o AWS Load Balancer Controller para expor a API via Internet. O Ingress configura automaticamente um Application Load Balancer (ALB) que distribui o tráfego externo para o siaes-service na porta 80;
* **Persistência (AWS RDS)**: O banco de dados PostgreSQL é externo ao cluster (gerenciado via RDS), garantindo persistência de dados e backups automáticos;
* **Segurança de Credenciais (K8s Secrets)**: Informações sensíveis, como senhas de banco e chaves de API, são injetadas via Secret de forma segura.

A aplicação está preparada para grandes volumes de ordens de serviço da oficina através do Horizontal Pod Autoscaler (HPA):

* **Escalonamento Automático**: O sistema monitora o uso de CPU (alvo de 60%) e Memória (alvo de 70%).
* **Elasticidade**: O número de réplicas varia automaticamente entre 1 e 3 pods, conforme a demanda de pico é identificada.
* **Resiliência (Probes)**: Implementamos livenessProbe e readinessProbe com a função de verifica se o pod está pronto para receber tráfego e monitoram a saúde e se o pod está vivo, reiniciando se travar, permitindo que o Kubernetes reinicie containers travados ou remova do balanceamento pods que ainda não inicializaram.

Pode-se observar a figura abaixo que retrata a arquitetura de implantação da aplicação no Kubernetes, destacando os principais componentes e fluxos de dados.

### Arquitetura no Kubernetes

<img src="assets/diagrama-k8s.svg" width="1000">


## Fluxo de Deploy e Integração Contínua

O fluxo de deploy foi automatizado para garantir que cada evolução do código chegue ao ambiente produtivo de forma segura:

* **Build e Push**: A imagem Docker da aplicação é gerada e enviada para o Amazon ECR (Elastic Container Registry);
* **Configuração Dinâmica**: Utilizamos ConfigMaps para gerenciar variáveis de ambiente (como URLs de banco de dados) sem a necessidade de rebuild da imagem;
* **Deployment**: O Kubernetes aplica o arquivo app-deployment.yaml, realizando um Rolling Update. Isso significa que a aplicação nunca fica fora do ar, um novo pod é levantado apenas quando ele passa no teste de saúde (readinessProbe), o pod antigo é finalizado.


## 🔄 Fluxo de CI/CD (GitHub Actions)

O projeto utiliza GitHub Actions para automatizar o ciclo de vida da aplicação, garantindo que cada alteração na branch "**master**" seja testada, empacotada e implantada sem intervenção manual.

**O Pipeline está dividido em dois estágios principais:**

1. **Build e Push (build-and-push)**
* **Checkout & AWS Auth**: O pipeline baixa o código e se autentica na AWS utilizando chaves seguras armazenadas nos GitHub Secrets;
* **Docker Registry**: Realiza o login no **Amazon ECR**;
* **Versionamento Imutável**: A imagem Docker é construída e etiquetada utilizando o github.run_id. Isso garante que cada deploy tenha uma versão única, facilitando rollbacks se necessário;
* **Armazenamento**: A imagem é enviada para o repositório privado no ECR.

2. **Estágio de Deploy (deploy)**

* **Provisionamento de Credenciais**: Utiliza o comando **aws eks update-kubeconfig** para ganhar acesso administrativo ao **cluster EKS**;
* **Injeção de Segredos Dinâmicos**: Através do utilitário envsubst, o pipeline injeta as senhas reais do banco de dados (armazenadas no GitHub) no arquivo app-secret.yaml antes de aplicá-lo ao cluster. Isso evita que senhas fiquem expostas no repositório.
* **Atualização de Imagem**: O pipeline utiliza o comando "**sed -i "s|image: .*|image: $IMAGE_URI|" k8s/prod/app/app-deployment.yaml**" para substituir a imagem do arquivo app-deployment.yaml pela imagem real recém-criada;
* **Orquestração K8s**: O comando **kubectl apply -f k8s/prod/app/ -n $NAMESPACE** aplica todos os manifestos (ConfigMap, Deployment, Service, HPA, Ingress) de forma dinâmica;
* **Validação de Saúde**: O comando **kubectl rollout status deployment/$DEPLOYMENT_NAME -n $NAMESPACE --timeout=5m** monitora o deploy e garante que o pipeline só termine com sucesso se os novos Pods passarem nos testes de readinessProbe.


Após todos os estagios serem concluídos com sucesso, teremos uma arquitetura igual a imagem abaixo:


### Arquitetura na AWS

<img src="assets/diagrama-aws.svg" width="1000">

## 🐳 Executando a aplicação localmente com Docker Compose

O projeto possui configuração completa para execução via Docker Compose.

```bash
# Build e execução do projeto
docker compose up --build -d

# Verificar logs
docker compose logs -f

# Parar containers
docker compose down
```
📌 Endpoints do Swagger

Após subir a aplicação, você pode acessar a documentação Swagger em:
```
http://localhost:8080/swagger-ui/index.html
```

## 👤 Usuários de Teste

Para acessar a API via Swagger ou autenticar via endpoint `/auth/login`, utilize os seguintes usuários:

| Usuário       | Login        | Senha        | Role         |
| ------------- | ------------ | ------------ | ------------ |
| Administrador | admin        | admin        | ADMIN        |
| Colaborador   | collaborator | collaborator | COLLABORATOR |
| Cliente       | client       | 123          | CLIENT       |


> ⚠️ Senhas em ambiente de produção devem ser alteradas.


🔑 Exemplos de Autenticação

Login
```
POST /auth/login
Content-Type: application/json
{
    "login": "admin",
    "password": "admin"
}

```

Retorno
```
{
    "token": "jwt-token-aqui",
    "refreshToken": "refresh-token-aqui",
    "username": "Administrador",
    "role": "ADMIN"
}

```

Use o token retornado no Swagger ou em requisições autenticadas no header:
> Authorization: Bearer <token>

🛠️ Observações

O JWT expira em 8 horas e o refresh token em 30 dias.




## 📚 Dictionary - Ubiquitous Language

### Contexto: Gestão de Ordens de Serviço (Domínio Principal)

- **Ordem de Serviço | Service Order | OS**: O documento principal que detalha todos os serviços, peças e insumos necessários para um reparo. Representa o ciclo de vida completo do trabalho no veículo.

- **Orçamento | Estimate**: A estimativa de custo gerada automaticamente, com base nos serviços e peças incluídas na OS. É enviado ao cliente para aprovação.
- **Status OS**: O estágio atual da Ordem de Serviço. Os valores definidos são: Recebida, Em diagnóstico, Aguardando Aprovação, Em execução, Finalizada e Entregue.
- **Serviço Solicitado** | **Service Labor** : Um trabalho específico requerido pelo cliente (ex: "Troca de Óleo").
- **Reparo Adicional | Additional Repair**: Um serviço que não foi solicitado inicialmente, mas que foi diagnosticado como necessário. Precisa de aprovação do cliente.
- **Tempo Médio de Execução | Average Execution Time**: O tempo estimado para a conclusão de um serviço, usado para monitorar a eficiência da oficina.

#### Contexto: Gestão de Clientes e Veículos (Subdomínio de Suporte)

- **Cliente | client**: A pessoa ou empresa que solicita um serviço.
- **Veículo | Vehicle**: O carro ou moto que será consertado.
- **Placa | Plate**: O identificador único do veículo.
- **Histórico do Veículo | Vehicle History**: O registro de todas as Ordens de Serviço já realizadas em um veículo

#### Contexto: Gestão de Peças e Insumos (Subdomínio de Suporte)

- **Peça | Part**: Um componente físico que será instalado no veículo (ex: "Filtro de Óleo").
- **Insumo | Supply**: Um material consumível usado no serviço, mas que não é uma peça (ex: "Óleo do Motor").
- **Controle de Estoque | Stock Control**: O processo de gerenciamento da quantidade de peças e insumos disponíveis.

#### Contexto: Gestão de Serviços (Subdomínio de Suporte)

- **Serviço | Service**: Uma descrição padronizada de um trabalho a ser realizado (ex: "Troca de Óleo", "Alinhamento e Balanceamento").
- **Preço Padrão do Serviço | Standard Service Price**: O valor pré-definido para um serviço específico.

### Domínios e Subdomínios

#### Domínio Principal (Core Domain)

- **Gestão de Ordens de Serviço | Service Order Management (OS)** e Acompanhamento de Serviços: Este é o nosso domínio principal. A criação, a alteração de status, o acompanhamento em tempo real e a autorização de serviços são as funcionalidades mais importantes para a oficina. É o diferencial competitivo. A "Ordem de Serviço" é um dos agregados mais importantes aqui.

#### Subdomínios de Suporte (Supporting Subdomains)

- **Gestão de Peças e Insumos | Parts and Supplies Management**: Essencial para o fluxo, mas o sistema de controle de estoque não é o diferencial competitivo da oficina, e sim uma parte de apoio para garantir que a Ordem de Serviço seja concluída.
- **Gestão de Serviços | Service Management**: É outro suporte para o domínio principal. É como um "cardápio" de opções. O sistema precisa saber quais serviços estão disponíveis e qual é o preço para poder gerar um orçamento e criar uma Ordem de Serviço.
- **Gestão de Clientes e Veículos | Customer and Vehicle Management**: O CRUD (criação, leitura, atualização, exclusão) de clientes e veículos é crucial para o negócio, mas é uma funcionalidade de suporte ao domínio principal de "Gestão de OS".

#### Subdomínios Genéricos (Generic Subdomains)

- **Autenticação e Autorização |
  Authentication and Authorization**: A segurança do sistema (autenticação JWT) é um requisito genérico. Podemos usar bibliotecas ou frameworks para isso (como Spring Security, por exemplo) sem precisar reinventar a roda.


## 📚 Domain Storytelling - Fluxo de Criação e Acompanhamento da Ordem de Serviço

![Domain_Storytelling](https://github.com/user-attachments/assets/34610f6a-bd65-4bf3-bf1f-b80f4b5daa79)


## 📚 MIRO - Event Storming

![Event_Storming](https://github.com/user-attachments/assets/7bdce63e-70bc-4755-875e-de87e3a920f4)

Para mais detalhes acesse MIRO com o Domain Storytelling / Event Storming:
[Event Storming](https://miro.com/welcomeonboard/RmZjaThmY2QrTmVGa2lFSW5kaDFwVmdCUm5RQWVndHplYUFUWTAwUFNxbW4vaDRLQ1ZOQzgyNkRTaVprZVFlK0FjMVU5V2o0bmxQcmE1eUNXemxqVlVkYTIxbVFDN3hPMXhLTUNEaXkyMUVVcGZOcFhqNFhOb282L2FQbmJLbkR0R2lncW1vRmFBVnlLcVJzTmdFdlNRPT0hdjE=?share_link_id=156423143991)

## 🔐 Análise de Vulnerabilidades

A análise de vulnerabilidades é realizada de forma estática pelo SonarQube, permitindo identificar riscos de segurança diretamente no código antes da execução.

## 🧪 Qualidade de Código e Cobertura de Testes

O projeto adota ferramentas de **análise de qualidade**, **cobertura de testes** e **segurança estática** para garantir a confiabilidade e a manutenibilidade do código.

---

### 🧩 JaCoCo — Cobertura de Testes

**JaCoCo (Java Code Coverage)** é utilizado para medir o quanto do código-fonte é efetivamente coberto por testes automatizados.

Durante a execução dos testes (`mvn test` ou `mvn verify`), o JaCoCo:
- Instrumenta o código para medir cobertura;
- Gera relatórios em formatos **HTML**, **CSV** e **XML**;
- Indica quais classes, métodos e linhas foram ou não executados pelos testes;
- Identifica partes do código não cobertas por testes;
- Prepara o arquivo jacoco.xml este arquivo é lido pelo SonarQube;

📁 **Relatório padrão gerado:**

```
target\site\jacoco\jacoco.xml
```
```
target\site\jacoco\index.html
```

💡 *Configuração no `pom.xml`:*

```
             <plugin>
				<groupId>org.jacoco</groupId>
				<artifactId>jacoco-maven-plugin</artifactId>
				<version>0.8.14</version>
				<executions>
					<execution>
						<goals>
							<goal>prepare-agent</goal>
						</goals>
					</execution>
					<execution>
						<id>report</id>
						<phase>verify</phase>
						<goals>
							<goal>report</goal>
						</goals>
					</execution>
				</executions>
			</plugin>
```
## 🔍 JaCoCo - Relatório

![index_rel_jacoco](https://github.com/user-attachments/assets/9c95a309-c565-4f2b-ad31-0458f2584845)


###  🧠 SonarQube — Análise Estática e Métricas de Qualidade

O **SonarQube** é utilizado para realizar **análise estática de código (SAST)** e consolidar métricas de qualidade, incluindo:
- 🐞 *Bugs e vulnerabilidades*;
- 🚨 *Code Smells* (más práticas e complexidade);
- 🧮 *Cobertura de testes* (dados fornecidos pelo JaCoCo);
- 🔐 *Alertas de segurança*.

📘 **Por que utilizar:**
- Detecta problemas antes da execução em produção;
- Mantém padrões de qualidade uniformes entre os módulos;
- Permite monitorar a evolução da qualidade do projeto ao longo do tempo.

### 🔗 Integração entre JaCoCo e SonarQube

O **SonarQube** consome o relatório XML gerado pelo **JaCoCo** para exibir as métricas de cobertura.

### 📊 Iniciando o teste no SonarQube

Neste estudo, o SonarQube foi integrado ao ambiente definido pelo docker-compose, utilizando o seguinte caminho:

```
http://localhost:9000
```
### Primeiro acesso
- Realize o login inicial com as credenciais padrão:
  - **Usuário:** `admin`
  - **Senha:** `admin`
- Após o login, será necessário gerar um **token de autenticação**.
  - Esse token será utilizado para configurar a análise de código no projeto.
  - Para gerar o token, acesse:
```
"http://localhost:9000/account/security"
```
### Observações
- Certifique-se de que o container do SonarQube esteja em execução antes de acessar o endereço.
- O token gerado deve ser armazenado com segurança pelo que pesquisei só é possivél a visualização nesse momento caso contrario excluir e gerar outro.

O Token será utilizado no comando abaixo:
```
-Dsonar.login=<seu_token_aqui>
```
execute o camando:
```
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=siaes \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=COLE_SEU_TOKEN_AQUI \
  -Ddependency-check.skip=true
```

Relatório SonarQube

<img width="1035" height="919" alt="sonar" src="https://github.com/user-attachments/assets/99bab23d-5a56-4f96-b8e6-1c37b8859544" />


### ⚙️ OWASP Dependency-Check

O OWASP Dependency-Check é uma ferramenta que analisa as dependências do projeto e identifica vulnerabilidades conhecidas (CVE) com base no banco de dados NVD (National Vulnerability Database).

O plugin verifica bibliotecas inseguras e gera relatórios em HTML, XML e JSON, permitindo identificar riscos de segurança nas dependências utilizadas.

Plugin Utilizado:

```
             <plugin>
				<groupId>org.owasp</groupId>
				<artifactId>dependency-check-maven</artifactId>
				<version>12.1.8</version>
				<executions>
					<execution>
						<goals>
							<goal>check</goal>
						</goals>
					</execution>
				</executions>
			</plugin>
```
Para executar:
```
mvn verify

```
Relatório por padrão:
```
target/dependency-check-report.html
```

Relatório OWASP Dependency-Check

<img width="941" height="910" alt="owsap" src="https://github.com/user-attachments/assets/5239a7d1-e396-467e-8951-20290d1159ef" />

