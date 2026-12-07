# BananaTrace
## Intelligent Observability & AI-Powered Root Cause Analysis

**Hackathon:** GFT AI Studio Hackathon  
**Equipe:** AI Minions  
**Produto:** BananaTrace  
**Categoria:** Observabilidade inteligente, investigação de incidentes e análise de causa-raiz.

---

# 1. Visão geral do produto

## 1.1. Objetivo

O BananaTrace é uma plataforma de observabilidade inteligente voltada para ambientes distribuídos e arquiteturas de microsserviços.

A solução monitora infraestrutura, aplicações, bancos de dados e mensageria, correlacionando eventos e métricas para identificar anomalias, investigar possíveis causas-raiz e apresentar recomendações técnicas contextualizadas.

O diferencial do BananaTrace é utilizar inteligência artificial para transformar dados operacionais em investigações técnicas estruturadas.

A plataforma deverá responder perguntas como:

- Por que determinado serviço está consumindo tanta memória?
- Quais operações estão provocando maior pressão sobre a JVM?
- O problema está relacionado à aplicação, infraestrutura ou dependências externas?
- Existe alguma consulta ao banco que esteja causando degradação?
- O serviço está apresentando problemas de concorrência?
- Existe propagação de falhas entre microsserviços?
- Quais evidências sustentam o diagnóstico?
- Quais melhorias podem ser aplicadas para evitar recorrência?

## 1.2. Proposta de valor

**BananaTrace — From Observability to Understanding.**

Não queremos construir apenas mais um dashboard de monitoramento.

Queremos uma plataforma capaz de identificar problemas, investigar comportamentos anormais e explicar tecnicamente por que determinado serviço está apresentando degradação.

---

# 2. Arquitetura geral da solução

O projeto será dividido em três grandes frentes:

1. Backend e infraestrutura: aplicações monitoradas, coleta de telemetria, APIs, cenários de falha e processamento dos dados.
2. Frontend: dashboards, visualização de serviços, incidentes, alertas e investigações.
3. Inteligência artificial: análise de evidências, investigação de causa-raiz, identificação de padrões e recomendações técnicas.

## 2.1. Fluxo arquitetural

Aplicações monitoradas (Java 8 e Java moderno), Kubernetes, bancos de dados e mensageria.

↓

Coleta de métricas, logs, traces e eventos.

↓

Ingestão e normalização dos dados.

↓

Motor de correlação e detecção de anomalias.

↓

Motor de investigação e análise com IA.

↓

Apresentação de diagnósticos, evidências e recomendações no BananaTrace.

↓

Notificações e relatórios pelo Slack via MCP.

---

# PARTE 1 — BACKEND E INFRAESTRUTURA

# 3. Aplicações monitoradas

Uma das principais características do ambiente de demonstração será possuir aplicações com diferentes características arquiteturais e versões de Java.

A proposta é criar um ambiente que represente situações comuns em empresas que possuem sistemas legados convivendo com aplicações modernas.

## 3.1. API Legacy — Java 8

Criar uma ou duas APIs utilizando Java 8 e Spring Boot em uma configuração compatível com essa versão.

Essas aplicações deverão simular comportamentos de sistemas legados que apresentam problemas de performance, consumo de memória e limitações arquiteturais.

### Cenários de implementação

**Cenário A — Processamento de arquivos**

Criar uma operação que realiza leitura e processamento de arquivos grandes.

Possíveis problemas:

- Carregamento de arquivos inteiros em memória.
- Processamento de grandes volumes de registros.
- Criação excessiva de objetos.
- Acúmulo de objetos no heap.
- Aumento da frequência de Garbage Collection.

Objetivo da análise:

Identificar operações que provocam pressão de memória e apresentar evidências relacionadas ao processamento de arquivos.

**Cenário B — Consultas ao banco de dados**

Criar operações que realizam consultas em tabelas com grande volume de registros.

Possíveis problemas:

- Consultas sem paginação.
- Retorno de grandes coleções de entidades.
- Carregamento desnecessário de relacionamentos.
- Problemas de N+1 queries.
- Consultas com alto tempo de execução.
- Acúmulo de objetos gerenciados pelo Hibernate.

Objetivo da análise:

Identificar operações que consomem recursos excessivos durante consultas e processamento de dados.

**Cenário C — Dependências externas**

Criar uma operação que depende de chamadas para outras APIs.

Possíveis problemas:

- Chamadas síncronas encadeadas.
- Ausência de timeout adequado.
- Retentativas excessivas.
- Bloqueio de threads.
- Acúmulo de requisições simultâneas.

Objetivo da análise:

Identificar dependências que contribuem para aumento de latência e degradação do serviço.

## 3.2. API moderna — Java 21

Criar pelo menos uma API utilizando Java 21 e uma versão compatível do Spring Boot.

Essa aplicação servirá como referência para comparar comportamentos entre uma aplicação legada e uma aplicação moderna.

Cenários sugeridos:

- Processamento concorrente.
- Alto volume de requisições.
- Utilização de virtual threads, quando aplicável.
- Operações assíncronas.
- Integração com banco de dados.
- Comunicação entre microsserviços.

O objetivo não é demonstrar que Java 21 resolve automaticamente problemas de performance, mas permitir comparar comportamentos, estratégias de implementação e consumo de recursos.

## 3.3. Comparação entre aplicações

O BananaTrace deverá conseguir monitorar as diferentes aplicações e apresentar indicadores comparativos.

| Indicador | Java 8 | Java 21 |
|---|---|---|
| Consumo de memória | Monitorado | Monitorado |
| CPU | Monitorado | Monitorado |
| Garbage Collection | Monitorado | Monitorado |
| Threads | Monitorado | Monitorado |
| Latência | Monitorada | Monitorada |
| Erros | Monitorados | Monitorados |
| Requisições | Monitoradas | Monitoradas |

A comparação deverá considerar limites de recursos, carga aplicada, configuração da JVM e comportamento da aplicação. Não deverá presumir que uma versão é necessariamente mais eficiente que outra.

---

# 4. Kubernetes e infraestrutura

O ambiente deverá funcionar localmente utilizando Docker Compose e Kubernetes.

## 4.1. Docker Compose

Disponibilizar uma configuração que permita subir todo o ambiente de demonstração.

Componentes:

- BananaTrace Backend.
- BananaTrace Frontend.
- PostgreSQL.
- Redis, se necessário.
- Kafka ou RabbitMQ.
- API Legacy Java 8.
- API moderna Java 21.
- Gerador de carga.
- Componentes de observabilidade.

## 4.2. Kubernetes

Utilizar Kind ou Minikube para disponibilizar um ambiente local.

Funcionalidades:

- Monitoramento de pods.
- Monitoramento de deployments.
- CPU e memória.
- Quantidade de reinicializações.
- OOMKilled.
- CrashLoopBackOff.
- Readiness e liveness probes.
- Réplicas desejadas e disponíveis.
- Indisponibilidade de serviços.

## 4.3. Limites de recursos

Configurar limites de CPU e memória nos pods para permitir a reprodução controlada de problemas.

Exemplo ilustrativo:

| Aplicação | Memory Request | Memory Limit |
|---|---:|---:|
| Legacy API 1 | 64Mi | 128Mi |
| Legacy API 2 | 96Mi | 192Mi |
| Modern API | 256Mi | 512Mi |

Os valores deverão ser ajustados após testes de baseline para garantir que a aplicação consiga iniciar e que os cenários de degradação sejam reproduzíveis.

O objetivo é demonstrar situações nas quais uma aplicação apresenta consumo de memória incompatível com os limites configurados.

---

# 5. Cenários de falhas e simulações

O ambiente deverá possuir cenários controlados para testar a capacidade de detecção e investigação do BananaTrace.

## 5.1. Memory Pressure

Provocar consumo progressivo de memória em uma aplicação.

Exemplos:

- Leitura de arquivos grandes.
- Retenção desnecessária de objetos.
- Acúmulo de coleções.
- Processamento de grandes volumes de registros.

Resultado esperado:

- Identificação de crescimento do heap.
- Identificação de pressão de memória.
- Identificação de aumento de Garbage Collection.
- Identificação de OOMKilled, quando ocorrer.
- Correlação com operações executadas.

## 5.2. Race Condition

Criar uma operação compartilhada acessada simultaneamente por múltiplas threads.

Resultado esperado:

- Identificação de inconsistências.
- Registro de erros.
- Correlação com aumento de concorrência.
- Investigação das operações envolvidas.

## 5.3. High Traffic / Bottleneck

Utilizar ferramentas de geração de carga para aumentar progressivamente o número de requisições.

Resultado esperado:

- Aumento de latência P95 e P99.
- Aumento de erros HTTP.
- Saturação de CPU ou memória.
- Identificação de gargalos.
- Identificação de dependências lentas.

## 5.4. Service Down

Derrubar intencionalmente uma das APIs monitoradas.

Resultado esperado:

- Identificação de indisponibilidade.
- Detecção de falhas de conexão.
- Identificação de serviços dependentes afetados.
- Correlação temporal dos acontecimentos.

O BananaTrace deverá continuar operacional mesmo quando uma aplicação monitorada estiver indisponível.

## 5.5. Database Bottleneck

Criar cenários com tabelas contendo grande volume de registros.

Exemplos:

- Consultas sem paginação.
- Consultas com filtros pouco seletivos.
- Consultas com alto tempo de execução.
- Processamento de grandes coleções.
- Relacionamentos carregados desnecessariamente.

Resultado esperado:

Identificar possíveis gargalos relacionados à camada de persistência, utilizando métricas, traces e logs disponíveis.

---

# 6. Mensageria e DLQ

Implementar monitoramento de filas e consumidores.

Indicadores:

- Queue Depth.
- Consumer Lag.
- Throughput.
- Processing Rate.
- Mensagens em DLQ.
- Idade das mensagens.
- Erros de processamento.

O sistema deverá conseguir identificar quando um consumidor deixa de processar mensagens adequadamente e relacionar esse comportamento com problemas da aplicação.

---

# 7. Coleta e normalização de telemetria

Sugestão de tecnologias:

- OpenTelemetry para instrumentação e traces.
- Prometheus para coleta de métricas.
- Grafana para apoio à visualização técnica, se necessário.
- Logs estruturados.
- PostgreSQL para persistência dos dados de domínio.

A coleta deverá contemplar:

- Métricas da JVM.
- Métricas de infraestrutura.
- Métricas HTTP.
- Logs de aplicação.
- Distributed Tracing.
- Métricas de banco de dados.
- Métricas de mensageria.

É importante diferenciar métricas observadas de inferências da IA. A plataforma deverá manter a origem das evidências utilizadas em cada investigação.

---

# PARTE 2 — FRONTEND

# 8. Interface do BananaTrace

O frontend deverá apresentar uma interface moderna, com foco em observabilidade, investigação e experiência de uso para engenheiros de software e SREs.

Tecnologia sugerida: React.

## 8.1. Dashboard principal

Exibir uma visão geral do ambiente monitorado.

Indicadores:

- Serviços monitorados.
- Serviços saudáveis.
- Serviços degradados.
- Serviços indisponíveis.
- Incidentes ativos.
- Alertas recentes.
- Pods com maior consumo de memória.
- Filas com maior backlog.

### Exemplo de tela

**Dashboard — Overview**

Cards superiores:

- Total Services: 12.
- Healthy: 8.
- Degraded: 3.
- Down: 1.
- Active Incidents: 2.

Gráficos:

- CPU Usage.
- Memory Usage.
- Request Rate.
- Error Rate.
- Latency P95.
- Queue Backlog.

Tabela de serviços:

| Service | Runtime | Status | Memory | Restarts |
|---|---|---|---:|---:|
| payment-legacy | Java 8 | Degraded | 94% | 5 |
| customer-legacy | Java 8 | Healthy | 48% | 0 |
| payment-modern | Java 21 | Healthy | 35% | 0 |

Valores ilustrativos para demonstração.

## 8.2. Service Explorer

Tela dedicada à visualização dos serviços monitorados.

Informações:

- Nome do serviço.
- Linguagem e versão do runtime.
- Ambiente.
- Status.
- Pods associados.
- Dependências.
- Métricas.
- Incidentes relacionados.

Permitir selecionar um serviço e visualizar sua situação operacional.

## 8.3. Kubernetes Explorer

Tela de monitoramento da infraestrutura.

Exibir:

- Clusters.
- Namespaces.
- Deployments.
- Pods.
- CPU.
- Memória.
- Restarts.
- Eventos Kubernetes.
- Status de readiness e liveness.

Permitir identificar visualmente pods com pressão de memória ou reinicializações recorrentes.

## 8.4. Service Dependency Map

Mapa visual das dependências entre microsserviços.

Exemplo:

API Gateway → Payment API → Payment Processor → Database

O mapa deverá destacar:

- Serviços saudáveis.
- Serviços degradados.
- Serviços indisponíveis.
- Dependências afetadas.
- Propagação de falhas.

## 8.5. Incident Management

Tela de gerenciamento de incidentes.

Informações:

- Incident ID.
- Serviço afetado.
- Severidade.
- Status.
- Data de identificação.
- Origem do alerta.
- Causa provável.
- Evidências.

Filtros por serviço, severidade e status.

## 8.6. Investigation Details

Uma das telas mais importantes do produto.

Deverá apresentar:

**Resumo do incidente**

Descrição do problema identificado.

**Timeline**

Sequência cronológica dos eventos.

**Evidence**

Métricas, logs, traces e eventos utilizados na investigação.

**Root Cause Analysis**

Hipótese principal de causa-raiz, explicação técnica e nível de confiança.

**Recommendations**

Sugestões de melhorias técnicas.

**Affected Services**

Serviços afetados direta ou indiretamente.

## 8.7. Scenario Runner

Tela para execução de cenários controlados de falha.

Cenários:

- Memory Pressure.
- Race Condition.
- High Traffic.
- Database Bottleneck.
- Service Down.

Funcionalidades:

- Selecionar cenário.
- Selecionar serviço de teste.
- Configurar duração.
- Configurar intensidade dentro de limites seguros.
- Iniciar simulação.
- Acompanhar execução.
- Interromper simulação.
- Consultar resultado.

O Scenario Runner deverá operar exclusivamente em ambientes de laboratório.

## 8.8. Alert Management

Tela de configuração de alertas.

Permitir visualizar, criar e editar regras.

Dois alertas iniciais obrigatórios:

**Alerta 01 — Pod Memory Critical**

Condição:

Consumo superior a 90% do limite de memória durante 30 segundos.

**Alerta 02 — DLQ Message Accumulation**

Condição:

Mais de 50 mensagens acumuladas na DLQ durante 60 segundos.

Exibir severidade, condição, serviço associado e histórico de disparos.

---

# PARTE 3 — INTELIGÊNCIA ARTIFICIAL

# 9. AI Investigation Engine

O motor de inteligência será responsável por analisar os dados coletados e produzir investigações técnicas.

A IA não deverá se limitar a receber um alerta e gerar uma descrição textual.

Ela deverá receber um contexto estruturado, consultar evidências disponíveis e identificar relações entre os acontecimentos.

## 9.1. Análise de consumo de memória

Uma das principais perguntas que o BananaTrace deverá responder:

**Quais rotinas da aplicação estão consumindo mais memória e por quê?**

Possíveis fontes de análise:

- Garbage Collection.
- Heap Usage.
- Allocation Rate.
- Classes e objetos.
- Heap Dumps, quando disponíveis.
- Java Flight Recorder.
- Métricas da JVM.
- Distributed Tracing.
- Logs de aplicação.

Exemplos de hipóteses:

1. Processamento de arquivos inteiros em memória.
2. Consultas que retornam grandes coleções.
3. Retenção excessiva de objetos.
4. Cache sem política adequada de expiração.
5. Acúmulo de requisições simultâneas.
6. Vazamento de memória.
7. Processamento concorrente sem controle adequado.

A IA deverá diferenciar hipóteses de conclusões comprovadas.

Por exemplo, um aumento de heap não comprova sozinho a existência de memory leak. Para confirmar essa hipótese, serão necessárias evidências adicionais.

## 9.2. Análise de banco de dados

A IA deverá investigar comportamentos relacionados à persistência.

Perguntas:

- Quais consultas apresentam maior latência?
- Existem consultas retornando muitos registros?
- Existe ausência de paginação?
- Existem consultas N+1?
- O tempo de execução do banco está afetando a API?
- Existe saturação do pool de conexões?

A investigação deverá correlacionar métricas de banco, traces e comportamento da aplicação.

## 9.3. Análise de dependências externas

Investigar chamadas entre microsserviços.

Perguntas:

- Qual dependência está causando aumento de latência?
- Existem chamadas síncronas encadeadas?
- Há falhas recorrentes em determinada API?
- Existem retentativas excessivas?
- Algum serviço está bloqueando o processamento de outro?

## 9.4. Análise de concorrência

Investigar cenários de alta concorrência.

Perguntas:

- Existem operações concorrentes sobre o mesmo recurso?
- Existem bloqueios de threads?
- Existem inconsistências de estado?
- Existe contenção de recursos?
- A concorrência está provocando aumento de latência?

A IA deverá apresentar evidências concretas sempre que disponíveis, como logs, traces, registros de execução e resultados de testes.

## 9.5. Root Cause Analysis

O resultado de cada investigação deverá possuir uma estrutura padronizada:

- Incident ID.
- Serviço afetado.
- Resumo técnico.
- Sintomas identificados.
- Timeline.
- Evidências.
- Causa-raiz provável.
- Nível de confiança.
- Serviços impactados.
- Recomendações.
- Informações ainda necessárias para confirmar o diagnóstico.

## 9.6. AI Assistant

Disponibilizar um assistente dentro da interface do BananaTrace.

Exemplos de perguntas:

- Por que o payment-legacy está consumindo tanta memória?
- Quais serviços foram afetados por esse incidente?
- Existe relação entre o aumento de memória e as consultas ao banco?
- O problema parece estar na aplicação ou na infraestrutura?
- Quais evidências sustentam a hipótese de gargalo?
- Compare o comportamento da API Java 8 com a API Java 21.
- Quais melhorias podem evitar a recorrência desse problema?

A IA deverá utilizar somente informações disponíveis na plataforma e indicar quando não possuir evidências suficientes.

---

# 10. Integração com Slack via MCP

Criar um servidor MCP responsável pela integração entre o BananaTrace e o Slack.

Ferramentas sugeridas:

- send_incident_alert
- send_investigation_report
- get_incident_status
- get_incident_details
- list_active_incidents

Funcionalidades:

- Envio de alertas.
- Notificação de incidentes críticos.
- Compartilhamento de investigações.
- Consulta de status.
- Envio de recomendações técnicas.

Exemplo de mensagem:

**BananaTrace — Critical Incident**

Service: payment-legacy

Runtime: Java 8

Environment: local-kubernetes

Problem: Memory Pressure

Evidence:
- Memory Usage: 96%.
- Pod Restarts: 5.
- Status: OOMKilled.

Probable Cause: Excessive memory consumption during application processing.

Incident: INC-001.

O servidor MCP deverá possuir permissões restritas. A integração com Slack não deverá permitir execução arbitrária de comandos no Kubernetes.

---

# 11. Modelo de domínio sugerido

Entidades principais:

| Entidade | Responsabilidade |
|---|---|
| Service | Cadastro dos microsserviços |
| ServiceDependency | Dependências entre serviços |
| Environment | Ambientes monitorados |
| Cluster | Clusters Kubernetes |
| Workload | Deployments e workloads |
| PodMetric | Métricas de pods |
| JvmMetric | Métricas da JVM |
| DatabaseMetric | Métricas de banco |
| Queue | Filas e tópicos |
| QueueMetric | Métricas de mensageria |
| TelemetryEvent | Eventos normalizados |
| AlertRule | Regras de alerta |
| Alert | Alertas disparados |
| Incident | Incidentes identificados |
| Investigation | Investigações |
| Evidence | Evidências utilizadas |
| Recommendation | Recomendações técnicas |
| Scenario | Cenários de falha |
| ScenarioExecution | Execuções dos cenários |

---

# 12. Tecnologias sugeridas

## Backend

- Python.
- FastAPI.
- PostgreSQL.
- Redis, se necessário.
- OpenTelemetry.
- Prometheus.
- Kafka ou RabbitMQ.
- MCP.

## Aplicações monitoradas

- Java 8.
- Spring Boot compatível com Java 8.
- Java 21.
- Spring Boot moderno.
- Hibernate/JPA.

## Frontend

- React.
- TypeScript.
- Biblioteca de gráficos.
- Biblioteca de visualização de grafos.
- Interface responsiva.

## Infraestrutura

- Docker.
- Docker Compose.
- Kubernetes.
- Kind ou Minikube.
- Helm, se necessário.

## Inteligência artificial

- LLM para investigação e explicação.
- Engine de regras determinísticas.
- Correlação temporal.
- Análise de métricas e traces.
- Contexto estruturado de incidentes.

A IA deverá complementar o motor de regras, não substituir a coleta de dados nem a análise determinística.

---

# 13. Backlog consolidado

## P0 — Essencial para o hackathon

- [ ] Docker Compose funcional.
- [ ] Kubernetes local funcional.
- [ ] API Legacy Java 8.
- [ ] API moderna Java 21.
- [ ] Serviço de teste independente.
- [ ] Coleta de métricas da JVM.
- [ ] Monitoramento de pods.
- [ ] Monitoramento de filas e DLQ.
- [ ] Coleta de logs e traces.
- [ ] Dois alertas de demonstração.
- [ ] Correlação de eventos.
- [ ] Dashboard principal.
- [ ] Service Explorer.
- [ ] Incident Management.
- [ ] Investigation Details.
- [ ] Root Cause Analysis.
- [ ] Cenário Memory Pressure.
- [ ] Cenário Service Down.
- [ ] Integração Slack via MCP.

## P1 — Diferenciais

- [ ] Scenario Runner completo.
- [ ] Race Condition.
- [ ] High Traffic.
- [ ] Database Bottleneck.
- [ ] AI Assistant.
- [ ] Comparação Java 8 versus Java 21.
- [ ] Relatórios técnicos.
- [ ] Recomendações contextualizadas.

## P2 — Evolução do produto

- [ ] Integração com ambientes Kubernetes externos.
- [ ] Detecção estatística de anomalias.
- [ ] Histórico avançado de investigações.
- [ ] Recomendações baseadas em incidentes anteriores.
- [ ] Remediação automatizada com aprovação humana.

---

# 14. Roteiro sugerido para demonstração

A apresentação deverá contar uma história técnica.

**Etapa 1 — Apresentação do ambiente**

Mostrar as aplicações Java 8 e Java 21 executando no Kubernetes.

**Etapa 2 — Provocação do problema**

Executar um cenário de leitura de arquivos grandes na API Legacy, com limite reduzido de memória.

**Etapa 3 — Identificação**

O BananaTrace detecta aumento de consumo de memória e identifica a degradação do pod.

**Etapa 4 — Propagação**

O serviço começa a falhar e os consumidores apresentam aumento de erros ou acúmulo de mensagens.

**Etapa 5 — Investigação**

O motor de IA analisa métricas, logs, traces e eventos para identificar a operação mais suspeita e apresentar as evidências disponíveis.

**Etapa 6 — Resultado**

A plataforma apresenta a hipótese de causa-raiz, o nível de confiança e as recomendações técnicas.

**Etapa 7 — Slack**

O BananaTrace envia um relatório da investigação para o canal da equipe via MCP.

---

# 15. Critérios de sucesso

O BananaTrace deverá demonstrar que consegue:

1. Monitorar aplicações Java com diferentes versões de runtime.
2. Identificar problemas de memória e infraestrutura.
3. Detectar gargalos de processamento.
4. Identificar problemas de mensageria.
5. Correlacionar eventos entre serviços.
6. Investigar possíveis causas-raiz.
7. Apresentar evidências técnicas.
8. Gerar recomendações contextualizadas.
9. Notificar incidentes pelo Slack.
10. Continuar operacional durante a indisponibilidade dos serviços monitorados.

---

# 16. Posicionamento final

O BananaTrace não é apenas uma ferramenta para acompanhar CPU, memória e disponibilidade.

É uma plataforma que busca responder uma pergunta muito mais importante para equipes de engenharia:

**Por que meu sistema está falhando e quais evidências demonstram a origem do problema?**

O produto conecta observabilidade, investigação técnica e inteligência artificial para reduzir o tempo necessário para compreender e resolver incidentes em ambientes distribuídos.

**Equipe:** AI Minions  
**Produto:** BananaTrace  
**Slogan:** Observe. Investigate. Understand.