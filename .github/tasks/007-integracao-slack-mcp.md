# 007 — Integração Slack via MCP

**Prioridade:** P0  
**Status:** A fazer  
**Referência:** `docs/definitions.md` — seção 10

## Objetivo

Disponibilizar um servidor MCP com operações seguras para enviar alertas e relatórios de investigação ao Slack.

## Escopo

- Ferramentas `send_incident_alert`, `send_investigation_report`, `get_incident_status`, `get_incident_details` e `list_active_incidents`.
- Notificação de incidentes críticos e compartilhamento de investigações.
- Controle de permissões e auditoria das operações.

## Critérios de aceite

- [ ] Um incidente crítico envia uma mensagem com serviço, evidências e causa provável.
- [ ] As consultas retornam somente dados autorizados.
- [ ] O servidor não permite executar comandos arbitrários no Kubernetes.
- [ ] Falhas de integração são registradas sem comprometer o fluxo de incidentes.

## Dependências e observações

- Depende da tarefa 004; o relatório enriquecido depende da 006.
