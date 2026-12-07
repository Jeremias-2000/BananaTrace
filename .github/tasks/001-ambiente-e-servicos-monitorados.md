# 001 — Ambiente e serviços monitorados

**Prioridade:** P0  
**Status:** A fazer  
**Referência:** `docs/definitions.md` — seções 3, 4 e 5

## Objetivo

Disponibilizar um ambiente local reproduzível com serviços Java 8 e Java 21, banco de dados, mensageria e cenários controlados de falha.

## Escopo

- Docker Compose para subir o ambiente de demonstração.
- Kubernetes local com Kind ou Minikube e limites de recursos.
- Uma API legacy Java 8 e uma API moderna Java 21.
- Cenários iniciais: pressão de memória e indisponibilidade de serviço.

## Critérios de aceite

- [ ] O ambiente sobe a partir de instruções documentadas.
- [ ] As duas APIs estão acessíveis e identificáveis por runtime.
- [ ] Limites de CPU e memória permitem reproduzir um cenário controlado.
- [ ] Os cenários de pressão de memória e service down têm execução e resultado esperados documentados.

## Dependências e observações

- Definir serviços, portas, imagens e recursos antes da implementação.
- Não expor cenários de falha fora do ambiente de laboratório.

