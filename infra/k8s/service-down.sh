#!/bin/sh
set -eu
service=${1:?use legacy-api or modern-api}
case "$service" in legacy-api|modern-api) ;; *) exit 2;; esac
kubectl -n bananatrace-lab get deployment "$service" -l 'app.kubernetes.io/part-of=bananatrace-lab,app.kubernetes.io/component=api' >/dev/null
kubectl -n bananatrace-lab scale deployment/"$service" --replicas=0
