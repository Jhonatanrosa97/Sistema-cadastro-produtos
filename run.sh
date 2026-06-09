#!/bin/bash
# ============================================================
# Script de inicialização do projeto sistema-cadastro
# Resolve o conflito de versões Java (11, 17 e 21) no Linux,
# forçando o uso do JDK 17 exigido pelo pom.xml.
# ============================================================

set -e

# Detectar automaticamente o Java 17 instalado
JAVA_17_PATH="/usr/lib/jvm/java-17-openjdk-amd64"

if [ ! -d "$JAVA_17_PATH" ]; then
    echo "❌ ERRO: JDK 17 não encontrado em $JAVA_17_PATH"
    echo "   Instale com: sudo apt install openjdk-17-jdk"
    exit 1
fi

# Configurar variáveis de ambiente ANTES de qualquer chamada Maven/Java
export JAVA_HOME="$JAVA_17_PATH"
export PATH="$JAVA_HOME/bin:$PATH"

# Encerrar qualquer instância anterior que esteja ocupando a porta 8080
if ss -tln 2>/dev/null | grep -q ':8080'; then
    echo "⚠️  Porta 8080 ocupada. Encerrando processo anterior..."
    pkill -9 -f sistema-cadastro 2>/dev/null || true
    pkill -9 -f "spring-boot:run" 2>/dev/null || true
    sleep 3
fi

echo "✅ JAVA_HOME configurado para: $JAVA_HOME"
echo "✅ Java em uso: $(java -version 2>&1 | head -1)"
echo "🚀 Iniciando aplicação Spring Boot..."
echo ""

# Repassar todos os argumentos (ex.: ./run.sh clean spring-boot:run)
./mvnw "$@"
