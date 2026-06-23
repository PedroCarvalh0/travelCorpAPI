#!/usr/bin/env bash

#Se tiver docker desktop é só subir uma instância postgres e rodar o arquivo para criar o banco.

CONTAINER="${1:-postgres}"
USER="${2:-postgres}"
PASSWORD="${3:-postgres}"
DB_NAME="prova_pratica"

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if ! command -v docker &>/dev/null; then
    echo "docker nao encontrado no PATH."
    exit 1
fi

if ! docker ps --format '{{.Names}}' | grep -q "^${CONTAINER}$"; then
    echo "Container '$CONTAINER' nao encontrado ou nao esta rodando."
    echo "Containers ativos:"
    docker ps --format '  {{.Names}}'
    exit 1
fi

echo "Criando banco '$DB_NAME' no container '$CONTAINER'..."
docker exec -e PGPASSWORD="$PASSWORD" "$CONTAINER" \
    psql -U "$USER" -c "CREATE DATABASE $DB_NAME;" 2>&1 | grep -v "already exists" || true

echo "Executando script SQL..."
docker exec -i -e PGPASSWORD="$PASSWORD" "$CONTAINER" \
    psql -U "$USER" -d "$DB_NAME" < "$SCRIPT_DIR/create-database.sql"

if [ $? -eq 0 ]; then
    echo "Banco configurado com sucesso!"
    echo "Proximo passo: mvn spring-boot:run"
else
    echo "Falha ao executar o script SQL."
    exit 1
fi
