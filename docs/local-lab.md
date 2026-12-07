# Laboratório local

| Serviço | Imagem | Porta | Endpoint |
| --- | --- | --- | --- |
| legacy-api | `bananatrace/legacy-api:local` | 8081 | `/api/identity`, `/actuator/health` |
| modern-api | `bananatrace/modern-api:local` | 8082 | `/api/identity`, `/actuator/health` |
| PostgreSQL | `postgres:16-alpine` | 5432 | — |
| RabbitMQ | `rabbitmq:3.13-management-alpine` | 5672, 15672 | interface em 15672 |

As APIs recebem `SPRING_DATASOURCE_URL`, `SPRING_RABBITMQ_HOST`, `SPRING_RABBITMQ_PORT`, `SPRING_PROFILES_ACTIVE` e `APP_VERSION`. Os recursos do laboratório usam `app.kubernetes.io/part-of=bananatrace-lab` e `app.kubernetes.io/component`.

## Compose

Pré-requisito: Docker Desktop. Copie `.env.example` para `.env` e troque as senhas locais, depois execute:

```sh
docker compose up --build -d
curl http://localhost:8081/api/identity
curl http://localhost:8082/actuator/health
docker compose down                 # parar
docker compose down -v              # resetar dados locais
```

## Kind

Pré-requisitos: Docker, `kind` e `kubectl`. Crie as imagens locais antes do cluster:

```sh
docker build -t bananatrace/legacy-api:local services/legacy-api
docker build -t bananatrace/modern-api:local services/modern-api
kind create cluster --name bananatrace --config infra/kind/cluster.yaml
kind load docker-image bananatrace/legacy-api:local bananatrace/modern-api:local --name bananatrace
kubectl apply -f infra/k8s/lab.yaml
kubectl apply -f infra/k8s/apis.yaml
kubectl -n bananatrace-lab rollout status deployment/legacy-api
kubectl -n bananatrace-lab rollout status deployment/modern-api
kubectl -n bananatrace-lab port-forward service/legacy-api 8081:8080
```

Em outro terminal, valide `curl http://localhost:8081/api/identity`; faça o mesmo para `modern-api` na porta 8082. Para encerrar, execute `kind delete cluster --name bananatrace`.

## Argo CD local

Argo CD executa como controlador no cluster Kind e não deve ser incluído no
Dockerfile das APIs. Para instalar ou reinstalar no cluster local:

```powershell
kubectl create namespace argocd
kubectl apply --server-side --force-conflicts -n argocd `
  -f https://raw.githubusercontent.com/argoproj/argo-cd/stable/manifests/install.yaml
kubectl -n argocd rollout status deployment/argocd-server --timeout=300s
```

Exponha a interface localmente:

```powershell
kubectl -n argocd port-forward service/argocd-server 16443:443
```

Abra `https://localhost:16443` e aceite o certificado local. O usuário inicial
é `admin`; obtenha a senha sem gravá-la no repositório:

```powershell
$encoded = kubectl -n argocd get secret argocd-initial-admin-secret `
  -o jsonpath='{.data.password}'
[Text.Encoding]::UTF8.GetString([Convert]::FromBase64String($encoded))
```

As APIs têm requests/limits de `100m`/`250m` e `128Mi`/`256Mi`, respectivamente: valores pequenos e estáveis para demonstrações locais.

## Falhas controladas

Os controles de memória só existem com o perfil Spring `lab`. Para elevar memória da API moderna dentro do limite do pod:

```sh
kubectl -n bananatrace-lab port-forward service/modern-api 8082:8080
curl -X POST 'http://localhost:8082/lab/memory-pressure?megabytes=64&seconds=30'
kubectl -n bananatrace-lab top pod -l app.kubernetes.io/name=modern-api
```

O valor é limitado a 1–128 MiB e a duração a 1–60 segundos; a memória é liberada automaticamente. Se o pod reiniciar, aguarde `kubectl -n bananatrace-lab rollout status deployment/modern-api`.

Para simular Service Down, use PowerShell `./infra/k8s/service-down.ps1 modern-api` ou Bash `./infra/k8s/service-down.sh modern-api`. Se a política de execução do PowerShell bloquear scripts, use `powershell.exe -ExecutionPolicy Bypass -File ./infra/k8s/service-down.ps1 modern-api`. Ambos validam namespace e labels antes de escalar a zero. Restaure com `./infra/k8s/service-up.ps1 modern-api` (ou `.sh`), que retorna ao valor configurado de uma réplica. Sem o perfil `lab`, `/lab/memory-pressure` responde 404.

## Builds sem Docker

Cada serviço é independente: use JDK 8 em `services/legacy-api` e JDK 21 em `services/modern-api`, depois execute `./mvnw test` (PowerShell: `./mvnw.cmd test`). O wrapper baixa Maven 3.9.9 na primeira execução.

