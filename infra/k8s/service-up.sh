#!/bin/sh
set -eu
service=${1:?use legacy-api or modern-api}
case "$service" in legacy-api|modern-api) ;; *) exit 2;; esac
kubectl -n bananatrace-lab scale deployment/"$service" --replicas=1
kubectl -n bananatrace-lab rollout status deployment/"$service"
