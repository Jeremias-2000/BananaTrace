## 1. Estrutura e convenções do laboratório

- [x] 1.1 Criar os diretórios `services/legacy-api`, `services/modern-api`, `infra/kind` e `infra/k8s`.
- [x] 1.2 Definir nomes de serviços, portas, imagens, variáveis de ambiente e labels do laboratório em documentação compartilhada.
- [x] 1.3 Adicionar arquivos de exemplo para configuração local sem versionar credenciais reais.

## 2. API legacy Java 8

- [x] 2.1 Inicializar `services/legacy-api` como projeto Spring Boot 2.7.x com Maven Wrapper e compilação Java 8.
- [x] 2.2 Implementar endpoints de health e identificação que retornem serviço, versão da aplicação e versão da JVM.
- [x] 2.3 Adicionar configuração externalizada para PostgreSQL e RabbitMQ, incluindo perfil `lab`.
- [x] 2.4 Criar Dockerfile multiestágio ou imagem de build compatível com Java 8 e validar a imagem localmente.
- [x] 2.5 Adicionar testes do endpoint de identificação e da disponibilidade do health endpoint.

## 3. API moderna Java 21

- [x] 3.1 Inicializar `services/modern-api` como projeto Spring Boot 3.x com Maven Wrapper e compilação Java 21.
- [x] 3.2 Implementar endpoints de health e identificação que retornem serviço, versão da aplicação e versão da JVM.
- [x] 3.3 Adicionar configuração externalizada para PostgreSQL e RabbitMQ, incluindo perfil `lab`.
- [x] 3.4 Criar Dockerfile multiestágio ou imagem de build compatível com Java 21 e validar a imagem localmente.
- [x] 3.5 Adicionar testes do endpoint de identificação e da disponibilidade do health endpoint.

## 4. Ambiente Docker Compose

- [x] 4.1 Criar `docker-compose.yml` para iniciar as duas APIs, PostgreSQL e RabbitMQ na rede do laboratório.
- [x] 4.2 Configurar healthchecks e ordem de inicialização baseada na prontidão das dependências.
- [x] 4.3 Declarar volumes nomeados para dados locais e publicar somente as portas documentadas.
- [x] 4.4 Validar que o Compose inicia do zero e que ambos os endpoints de identificação e health respondem corretamente.

## 5. Kubernetes local com Kind

- [x] 5.1 Criar a configuração do cluster Kind e o namespace `bananatrace-lab`.
- [x] 5.2 Criar manifests de PostgreSQL e RabbitMQ para desenvolvimento local, incluindo Services e configuração não sensível.
- [x] 5.3 Criar Deployments e Services para as APIs com labels consistentes, variáveis de ambiente e probes de health.
- [x] 5.4 Definir requests e limits de CPU e memória para cada API e registrar os valores escolhidos.
- [x] 5.5 Validar a aplicação dos manifests em um cluster Kind novo e o acesso local aos endpoints das APIs.

## 6. Cenários controlados de falha

- [x] 6.1 Implementar o controle de pressão de memória somente sob o perfil `lab`, com limites de entrada e mecanismo de recuperação.
- [x] 6.2 Documentar e validar o cenário de pressão de memória em Kubernetes, incluindo observação de consumo e recuperação do pod.
- [x] 6.3 Criar procedimento ou automação que torne indisponível somente um workload rotulado no namespace `bananatrace-lab`.
- [x] 6.4 Documentar e validar a restauração da disponibilidade e da contagem de réplicas após o cenário Service Down.
- [x] 6.5 Verificar que os controles de falha não ficam expostos quando o perfil `lab` não está ativo.

## 7. Documentação e validação final

- [x] 7.1 Documentar pré-requisitos, builds, startup, validação, shutdown e reset para Docker Compose e Kind.
- [x] 7.2 Documentar portas, imagens, recursos, endpoints e resultados esperados dos dois cenários.
- [ ] 7.3 Executar o roteiro completo a partir de um checkout limpo e registrar qualquer ajuste necessário nos comandos ou limites.
