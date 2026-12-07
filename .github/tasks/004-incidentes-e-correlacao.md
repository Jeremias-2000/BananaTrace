# 004 — Incidentes e correlação

**Prioridade:** P0  
**Status:** A fazer  
**Referência:** `docs/definitions.md` — seções 5, 9.5 e 11

## Objetivo

Transformar alertas e eventos correlacionados em incidentes investigáveis, com linha do tempo e serviços afetados.

## Escopo

- Entidades de incidente, investigação e evidência.
- Correlação temporal entre métricas, logs, traces e eventos.
- Identificação de serviços afetados diretamente e por dependência.

## Critérios de aceite

- [ ] Um incidente possui ID, serviço, severidade, status e origem do alerta.
- [ ] A linha do tempo reúne evidências relacionadas em ordem cronológica.
- [ ] O cenário de service down identifica dependentes impactados.
- [ ] O sistema continua disponível se uma aplicação monitorada ficar indisponível.

## Dependências e observações

- Depende das tarefas 002 e 003.
- Alterações no modelo de domínio devem ser especificadas via OpenSpec.

