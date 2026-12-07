## Context

O repositório ainda não possui serviços executáveis nem infraestrutura local. A tarefa P0 requer um laboratório que simule a convivência de uma API legada e uma API moderna, com banco de dados, mensageria e falhas reproduzíveis. O ambiente deve funcionar no computador do time tanto por Docker Compose quanto em Kubernetes local, sem expor mecanismos de falha fora desse escopo.

Os consumidores iniciais são a equipe AI Minions e os componentes futuros de telemetria do BananaTrace. Eles precisam identificar com clareza o runtime de cada API, alcançar endpoints de saúde e repetir os mesmos cenários durante desenvolvimento e demonstração.

## Goals / Non-Goals

**Goals:**

- Manter duas aplicações Spring Boot isoladas em diretórios próprios, com ciclos de build e imagens independentes.
- Suportar Java 8 na API legacy e Java 21 na API moderna, com um endpoint de informações que exponha nome do serviço e runtime.
- Fornecer Docker Compose como caminho rápido de desenvolvimento e Kind como referência de Kubernetes local reproduzível.
- Incluir PostgreSQL e RabbitMQ no ambiente base, com configuração externa por variáveis de ambiente.
- Definir cenários de Memory Pressure e Service Down que sejam acionáveis somente no laboratório, tenham limite de duração e possam ser revertidos.
- Documentar pré-requisitos, portas, comandos de operação e critérios de verificação.

**Non-Goals:**

- Construir o backend, frontend ou motor de investigação do BananaTrace.
- Instalar ou configurar uma stack completa de observabilidade nesta mudança.
- Automatizar remediação de workloads ou permitir ações destrutivas em clusters externos.
- Simular todos os cenários de falha previstos no produto.

## Decisions

### Estrutura por serviço, com Maven Wrapper local

Serão criados diretórios de primeiro nível para `services/legacy-api` e `services/modern-api`. Cada um conterá seu próprio projeto Spring Boot, Maven Wrapper, `Dockerfile` e configuração específica. Isso preserva as diferenças reais entre os runtimes e evita que o build de Java 21 acople a API Java 8.

**Alternativa considerada:** monorepo Maven com módulos. Foi descartada porque a matriz de plugins, versões de Spring Boot e JDKs torna o build menos direto para uma demonstração de runtimes distintos.

### Compatibilidade de runtime orientada pelo Spring Boot

A API legacy usará uma linha de Spring Boot compatível com Java 8 (Spring Boot 2.7.x); a API moderna usará uma linha compatível com Java 21 (Spring Boot 3.x). Ambas exporão Spring Boot Actuator e um endpoint de identificação próprio. Cada resposta informará serviço, versão da aplicação e versão da JVM, sem depender de inferência pelo nome da imagem.

**Alternativa considerada:** usar a mesma versão do Spring Boot em ambas as APIs. Foi descartada porque as versões atuais não preservam suporte a Java 8.

### Compose para desenvolvimento e Kind para paridade de orquestração

`docker-compose.yml` iniciará as aplicações, PostgreSQL e RabbitMQ em uma rede interna, publicando somente as portas necessárias ao uso local. `infra/kind` conterá a configuração do cluster e `infra/k8s` os manifests de namespace, ConfigMaps/Secrets de desenvolvimento, Deployments e Services.

Kind foi escolhido como caminho documentado de Kubernetes local por ser reproduzível com imagens Docker e por não exigir uma instalação completa de Minikube. Os manifests permanecerão compatíveis com Kubernetes padrão para facilitar uma futura troca de ambiente.

**Alternativa considerada:** usar somente Docker Compose. Foi descartada porque não permite demonstrar limites de recursos, reinicializações de pods e indisponibilidade na camada de orquestração.

### Dependências compartilhadas como serviços de infraestrutura

PostgreSQL e RabbitMQ serão serviços únicos do laboratório, configurados por variáveis de ambiente. Cada API terá credenciais e nomes de fila/banco configuráveis para reduzir acoplamento e possibilitar testes separados. Volumes nomeados preservarão dados enquanto o ambiente estiver em uso, com documentação para reinicialização explícita.

**Alternativa considerada:** embutir banco e broker nas aplicações. Foi descartada por se afastar do ambiente distribuído que a demonstração precisa observar.

### Falhas explicitamente habilitadas apenas no laboratório

Os endpoints ou perfis que disparam falhas existirão somente com o perfil `lab` ativo. O cenário de pressão de memória terá parâmetros limitados e prazo máximo; o de indisponibilidade escalará ou removerá somente o workload de laboratório identificado por namespace e labels. Cada cenário terá um procedimento de parada e de recuperação documentado.

**Alternativa considerada:** expor endpoints de falha permanentemente. Foi descartada por introduzir comportamento perigoso fora do laboratório.

## Risks / Trade-offs

- [Disponibilidade de imagens antigas para Java 8] → Fixar imagens base compatíveis e validar o build em CI quando ele for introduzido.
- [Pressão de memória derrubar o ambiente local] → Aplicar limites de memória conservadores, parâmetros máximos e instruções de recuperação.
- [Diferença entre Compose e Kubernetes] → Manter as mesmas variáveis e dependências nos dois caminhos e validar os endpoints de saúde em ambos.
- [Dados persistentes interferirem em demonstrações] → Documentar comando de reinicialização dos volumes e disponibilizar dados iniciais determinísticos.
- [Cenário de indisponibilidade atingir o alvo errado] → Restringir comandos ao namespace `bananatrace-lab` e selecionar workloads por labels específicas.

## Migration Plan

1. Adicionar a estrutura dos serviços e os arquivos de infraestrutura sem alterar sistemas existentes.
2. Validar builds e endpoints localmente por Docker Compose.
3. Criar o cluster Kind e aplicar os manifests no namespace exclusivo do laboratório.
4. Executar e documentar a validação dos cenários de pressão de memória e indisponibilidade.
5. Em caso de falha, derrubar somente os recursos do namespace `bananatrace-lab` ou o Compose do projeto; nenhum recurso externo é alterado.

## Open Questions

- Qual ferramenta de carga será adotada na demonstração posterior para gerar tráfego repetível?
- A mensageria inicial deve usar apenas RabbitMQ ou manter uma abstração que facilite a inclusão de Kafka em uma próxima fase?
- Quais limites de CPU e memória representam melhor as máquinas de desenvolvimento da equipe após o baseline das APIs?
