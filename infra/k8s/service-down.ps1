param([ValidateSet('legacy-api','modern-api')][string]$Service)
$namespace = 'bananatrace-lab'
$deployment = kubectl -n $namespace get deployment $Service -o json 2>$null | ConvertFrom-Json
if (
    $LASTEXITCODE -ne 0 -or
    $null -eq $deployment -or
    $deployment.metadata.labels.'app.kubernetes.io/part-of' -ne 'bananatrace-lab' -or
    $deployment.metadata.labels.'app.kubernetes.io/component' -ne 'api'
) {
    throw 'Only labeled BananaTrace lab APIs may be scaled.'
}
kubectl -n $namespace scale deployment/$Service --replicas=0
