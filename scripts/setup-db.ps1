#Mesma coisa do script bash, mas esse eu não sei se está 100% correto

param(
    [string]$Container = "postgres",
    [string]$User      = "postgres",
    [string]$Password  = "postgres",
    [string]$DbName    = "prova_pratica"
)

if (-not (Get-Command docker -ErrorAction SilentlyContinue)) {
    Write-Host "docker nao encontrado no PATH." -ForegroundColor Red
    exit 1
}

$running = docker ps --format "{{.Names}}" | Where-Object { $_ -eq $Container }
if (-not $running) {
    Write-Host "Container '$Container' nao encontrado ou nao esta rodando." -ForegroundColor Red
    Write-Host "Containers ativos:" -ForegroundColor Yellow
    docker ps --format "  {{.Names}}"
    exit 1
}

Write-Host "Criando banco '$DbName' no container '$Container'..." -ForegroundColor Yellow
$createResult = docker exec -e "PGPASSWORD=$Password" $Container `
    psql -U $User -c "CREATE DATABASE $DbName;" 2>&1

if ($createResult -match "already exists") {
    Write-Host "Banco ja existe, continuando..." -ForegroundColor DarkYellow
} elseif ($LASTEXITCODE -ne 0) {
    Write-Host "Falha ao criar o banco:" -ForegroundColor Red
    Write-Host $createResult
    exit 1
}

Write-Host "Executando script SQL..." -ForegroundColor Yellow
$scriptPath = Join-Path $PSScriptRoot "create-database.sql"
Get-Content $scriptPath | docker exec -i -e "PGPASSWORD=$Password" $Container `
    psql -U $User -d $DbName

if ($LASTEXITCODE -ne 0) {
    Write-Host "Falha ao executar o script SQL." -ForegroundColor Red
    exit 1
}

Write-Host "Banco configurado com sucesso!" -ForegroundColor Green
Write-Host "Proximo passo: mvn spring-boot:run" -ForegroundColor Cyan
