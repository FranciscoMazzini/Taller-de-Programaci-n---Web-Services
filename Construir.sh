#!/bin/bash

CURRENT_DIR=$(pwd)
SERVER_PID=""

export JAVA_HOME=/usr/lib/jvm/java-21-openjdk
export PATH=$JAVA_HOME/bin:$PATH
echo
echo "==============================================================="
echo "  BUILD AUTOMATIZADO - Proyecto Grupo 16"
echo "==============================================================="
echo

cleanup() {
    if [ ! -z "$SERVER_PID" ] && kill -0 $SERVER_PID 2>/dev/null; then
        kill $SERVER_PID 2>/dev/null
        wait $SERVER_PID 2>/dev/null
    fi
}

trap cleanup EXIT INT TERM

echo "[1/3] Maven clean install - ServidorCentralWS..."
cd "$CURRENT_DIR/ServidorCentralWS"
mvn clean install -q
if [ $? -ne 0 ]; then
    echo "[ERROR] Falló ServidorCentralWS"
    exit 1
fi
echo "[OK]"
echo


echo "[2/3] Maven clean install - NavegadorDinamicoWS y MovilDinamicoWS..."
cd "$CURRENT_DIR/NavegadorDinamicoWS"
mvn clean install -q
if [ $? -ne 0 ]; then
    echo "[ERROR] Falló NavegadorDinamicoWS"
    exit 1
fi

cd "$CURRENT_DIR/MovilDinamicoWS"
mvn clean install -q
if [ $? -ne 0 ]; then
    echo "[ERROR] Falló MovilDinamicoWS"
    exit 1
fi
echo "[OK]"
echo

echo "[3/3] Maven clean install - EstacionDeTrabajoWS..."
cd "$CURRENT_DIR/EstacionDeTrabajoWS"
mvn clean install -q
if [ $? -ne 0 ]; then
    echo "[ERROR] Falló EstacionDeTrabajoWS"
    exit 1
fi
echo "[OK]"
echo


cd "$CURRENT_DIR"
echo "==============================================================="
echo "  BUILD COMPLETADO"
echo "==============================================================="
echo
