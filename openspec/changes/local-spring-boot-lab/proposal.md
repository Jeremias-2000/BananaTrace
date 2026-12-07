## Why

O BananaTrace precisa de um laboratório local reproduzível para demonstrar observabilidade em serviços com gerações diferentes de Java. Hoje não há um ambiente executável que permita subir, identificar e submeter esses serviços a falhas controladas com segurança.

## What Changes

- Criar a estrutura inicial de APIs Spring Boot separadas para uma aplicação legacy em Java 8 e uma aplicação moderna em Java 21.
- Definir uma execução local por Docker Compose, incluindo serviços de aplicação, banco de dados e mensageria necessários ao laboratório.
- Definir manifests e instruções para executar os serviços em um cluster Kubernetes local com limites de CPU e memória.
- Disponibilizar cenários documentados e restritos ao laboratório para pressão de memória e indisponibilidade de serviço.
- Documentar portas, imagens, dependências, recursos e procedimentos de inicialização e validação.

## Capabilities

### New Capabilities

- `local-lab-environment`: ambiente local reproduzível com Docker Compose e Kubernetes local para o laboratório BananaTrace.
- `monitored-spring-services`: APIs Spring Boot independentes, identificáveis por runtime Java 8 e Java 21.
- `controlled-failure-scenarios`: execução segura e documentada dos cenários de pressão de memória e indisponibilidade de serviço.

### Modified Capabilities

Nenhuma.

## Impact

- Novos diretórios para as APIs legacy e moderna, configurações de Docker Compose, imagens Docker e manifests Kubernetes.
- Novas dependências de execução local: Docker, Docker Compose e Kind ou Minikube; JDKs e Maven compatíveis com cada serviço para desenvolvimento.
- Banco de dados e mensageria passam a compor o ambiente de demonstração local.
- A documentação do repositório passa a orientar a inicialização, a validação e a execução segura dos cenários.
