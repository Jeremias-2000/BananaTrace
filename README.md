# 🍌 BananaTrace

<p align="center">
  <img src="assets/bananatrace-mark.svg" alt="BananaTrace — Observe, Investigate, Understand" width="640" />
</p>

<p align="center">
  <strong>Observabilidade inteligente para descobrir quem deixou a produção escorregar na casca.</strong><br />
  Telemetria, investigação de causa-raiz e IA explicável para equipes que precisam agir com confiança.
</p>

<p align="center">
  <a href="#-o-que-é">O que é</a> ·
  <a href="#-a-operação">A operação</a> ·
  <a href="#-superpoderes">Superpoderes</a> ·
  <a href="#-cenários-de-laboratório">Cenários</a> ·
  <a href="#-tecnologia">Tecnologia</a> ·
  <a href="#-time-ai-minions">Time</a>
</p>

---

## 🚨 O que é

**BananaTrace** é uma plataforma de observabilidade inteligente para ambientes distribuídos e microsserviços. Ela transforma métricas, logs, traces e eventos em uma investigação técnica clara: o que aconteceu, quem foi afetado, qual é a hipótese mais provável e — principalmente — quais evidências sustentam essa conclusão.

Em vez de entregar mais um painel cheio de sinais soltos, nossa missão é ajudar a equipe a responder à pergunta que realmente importa durante um incidente:

> **Por que o sistema está degradando e o que prova isso?**

<table>
  <tr>
    <td align="center">🍌<br /><strong>Observe</strong><br />Veja os sinais.</td>
    <td align="center">🔎<br /><strong>Investigate</strong><br />Conecte as pistas.</td>
    <td align="center">💡<br /><strong>Understand</strong><br />Aja com contexto.</td>
  </tr>
</table>

## 🕵️ A operação

Um incidente raramente começa e termina em um único gráfico. A informação está lá — mas espalhada entre JVM, Kubernetes, banco, filas, logs e serviços dependentes. O BananaTrace organiza esse caos em uma investigação rastreável.

```mermaid
flowchart LR
    subgraph FONTES[Ambiente monitorado]
        APP["Aplicações\nJava 8 · Java 21"]
        K8S["Kubernetes\nPods · Deployments · Eventos"]
        DB["Banco de dados\nConsultas · Conexões"]
        MQ["Mensageria\nFilas · Consumers · DLQ"]
    end

    subgraph SINAIS[Telemetria]
        TEL["Métricas · Logs\nTraces · Eventos"]
    end

    subgraph CEREBRO[BananaTrace Intelligence]
        CORR["Correlação e\ndetecção de anomalias"]
        RCA["Investigação de causa-raiz\nassistida por IA"]
        EVID["Evidências · Timeline\nConfiança · Recomendações"]
    end

    subgraph ACAO[Operação]
        UI["Dashboard e\nDetalhes do incidente"]
        SLACK["Alertas e relatórios\nvia Slack / MCP"]
    end

    APP & K8S & DB & MQ --> TEL --> CORR --> RCA --> EVID
    EVID --> UI
    EVID --> SLACK

    classDef source fill:#FFF4B0,stroke:#F6B73C,color:#241A00,stroke-width:2px
    classDef signal fill:#DCFCE7,stroke:#34D399,color:#052E16,stroke-width:2px
    classDef brain fill:#E0F2FE,stroke:#38A7FF,color:#082F49,stroke-width:2px
    classDef action fill:#F3E8FF,stroke:#A855F7,color:#3B0764,stroke-width:2px
    class APP,K8S,DB,MQ source
    class TEL signal
    class CORR,RCA,EVID brain
    class UI,SLACK action
```

### Um princípio sem macaquices

A IA ajuda a investigar; ela não inventa certezas. Cada diagnóstico deixa explícito o que foi **observado**, o que foi **inferido** e quanta confiança existe na hipótese. Heap alto, por exemplo, é um sinal importante — não uma sentença automática de *memory leak*.

## ⚡ Superpoderes

| Poder | O que entrega |
|---|---|
| **Visão unificada** | Métricas de JVM, HTTP, infraestrutura, banco, filas, logs estruturados e tracing distribuído no mesmo contexto. |
| **Investigação explicável** | Sintomas, timeline, evidências, causa provável, confiança e próximos passos em uma única visão. |
| **Service Explorer** | Runtime, dependências, pods, métricas e incidentes de cada serviço. |
| **Kubernetes Explorer** | Deployments, pods, CPU, memória, reinicializações, OOMKilled, probes e disponibilidade. |
| **Mapa de dependências** | Topologia de serviços e propagação visual de falhas. |
| **Incidentes e alertas** | Triagem por severidade, serviços afetados e histórico da investigação. |
| **Mensageria sob controle** | Queue depth, consumer lag, throughput, DLQ, idade de mensagens e erros de processamento. |
| **Slack via MCP** | Alertas críticos e relatórios de investigação com permissões restritas. |

## 🧪 Cenários de laboratório

Aqui as bananas escorregam de propósito — exclusivamente em ambiente controlado.

| Cenário | Sinais observados | O que a investigação procura |
|---|---|---|
| **Memory Pressure** | Heap crescente, GC intenso, OOMKilled e restarts | A rotina associada à pressão de memória. |
| **High Traffic / Bottleneck** | Latência P95/P99 alta, erros e recursos saturados | O gargalo e as dependências lentas. |
| **Service Down** | Indisponibilidade, falhas de conexão e impactos em cadeia | A propagação temporal do incidente. |
| **Database Bottleneck** | Consultas lentas e pool de conexões pressionado | Paginação ausente, N+1 e problemas de persistência. |
| **Race Condition** | Inconsistências, erros e contenção sob concorrência | As operações concorrentes envolvidas. |
| **Mensageria / DLQ** | Backlog, consumer lag e mensagens em DLQ | A relação entre o consumidor, o erro e a fila. |

## 🖥️ Experiência do produto

- **Dashboard:** saúde do ambiente, incidentes ativos, alertas e consumo de recursos.
- **Service Explorer:** contexto operacional por serviço e suas dependências.
- **Kubernetes Explorer:** observação detalhada dos workloads.
- **Dependency Map:** visão da topologia e do raio de impacto.
- **Incident Management:** acompanhamento do alerta à resolução.
- **Investigation Details:** timeline, evidências, hipótese e recomendações.
- **Scenario Runner:** execução segura dos cenários de laboratório.

## 🧰 Tecnologia

| Camada | Tecnologias previstas |
|---|---|
| **Backend** | Python, FastAPI, PostgreSQL e Redis quando aplicável |
| **Frontend** | React, TypeScript, gráficos e visualização de grafos |
| **Telemetria** | OpenTelemetry, Prometheus, logs estruturados e tracing distribuído |
| **Aplicações monitoradas** | Java 8, Java 21, Spring Boot e Hibernate/JPA |
| **Infraestrutura** | Docker, Docker Compose, Kubernetes, Kind ou Minikube e Helm quando necessário |
| **Integrações** | Kafka ou RabbitMQ; Slack via MCP |
| **Inteligência** | LLM, regras determinísticas, correlação temporal e contexto estruturado de incidentes |

## 🎯 Missão de demonstração

1. Um serviço legado entra em pressão de memória.
2. O BananaTrace detecta a degradação e o impacto nas dependências.
3. Métricas, logs, traces e eventos são correlacionados.
4. A investigação apresenta a hipótese de causa-raiz, as evidências e o nível de confiança.
5. O time recebe o resumo no Slack e sai da caça às bananas com um plano de ação.

## 🗺️ Próximas bananas no cacho

- [ ] Ambiente local com Docker Compose e Kubernetes
- [ ] APIs demonstrativas em Java 8 e Java 21
- [ ] Coleta de métricas, logs, traces e eventos de pods
- [ ] Monitoramento de filas e DLQ
- [ ] Dashboard, exploradores e gestão de incidentes
- [ ] Cenários iniciais: Memory Pressure e Service Down
- [ ] Investigação de causa-raiz e integração Slack via MCP

Para a visão de produto, arquitetura e backlog detalhados, consulte [as definições do projeto](docs/definitions.md).

## 🤖 Time AI Minions

Desenvolvido pela **AI Minions** para o **GFT AI Studio Hackathon**.

> Pequenos no nome. Gigantes no rastreio de incidentes. 🍌

---

<p align="center">
  <strong>BananaTrace</strong><br />
  <em>Observe. Investigate. Understand.</em>
</p>
