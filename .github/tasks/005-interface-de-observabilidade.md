# 005 — Interface de observabilidade

**Prioridade:** P0  
**Status:** A fazer  
**Referência:** `docs/definitions.md` — seção 8

## Objetivo

Criar uma interface React que permita acompanhar saúde dos serviços, infraestrutura, incidentes e detalhes de investigações.

## Escopo

- Dashboard principal, Service Explorer e Incident Management.
- Detalhes de investigação com resumo, timeline, evidências e serviços afetados.
- Visualização de Kubernetes e mapa de dependências como refinamentos posteriores.

## Critérios de aceite

- [ ] O dashboard mostra serviços, saúde, incidentes e indicadores operacionais essenciais.
- [ ] É possível abrir um incidente e consultar suas evidências e linha do tempo.
- [ ] Os estados de saudável, degradado e indisponível são compreensíveis.
- [ ] A interface consome dados reais ou fixtures versionadas do backend.

## Dependências e observações

- Depende do contrato de dados da tarefa 004.

