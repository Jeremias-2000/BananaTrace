# 002 — Telemetria e normalização

**Prioridade:** P0  
**Status:** A fazer  
**Referência:** `docs/definitions.md` — seções 6, 7 e 11

## Objetivo

Coletar e normalizar métricas, logs, traces e eventos das aplicações, infraestrutura, banco e mensageria, mantendo a origem de cada evidência.

## Escopo

- Instrumentação com OpenTelemetry.
- Métricas JVM, HTTP, Kubernetes, banco e filas/DLQ.
- Logs estruturados e traces distribuídos.
- Modelo de evento normalizado e persistência das evidências.

## Critérios de aceite

- [ ] Há telemetria correlacionável para as APIs legacy e moderna.
- [ ] Métricas de pod, JVM, HTTP e mensageria são coletadas.
- [ ] Cada evidência informa fonte, horário e serviço relacionados.
- [ ] Métricas observadas são distinguíveis de inferências produzidas pela IA.

## Dependências e observações

- Depende da tarefa 001.
- Definir contratos de evento e retenção de dados em uma proposta OpenSpec antes de estabilizá-los.

