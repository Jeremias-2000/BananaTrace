param([ValidateSet('legacy-api','modern-api')][string]$Service)
kubectl -n bananatrace-lab scale deployment/$Service --replicas=1
kubectl -n bananatrace-lab rollout status deployment/$Service
