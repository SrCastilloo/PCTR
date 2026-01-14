#!/bin/bash

# Compilar el programa (si aún no está compilado)
javac usoprodEscalaParalelo.java

# Comprobar si la compilación fue exitosa
if [ $? -ne 0 ]; then
  echo "❌ Error al compilar el programa."
  exit 1
fi

echo "✅ Programa compilado correctamente."
echo "-----------------------------------"

# Ejecutar el programa 20 veces
for i in {1..20}
do
  echo "🔹 Ejecución número $i:"
  
  # Registrar el tiempo de inicio
  inicio=$(date +%s%N)
  
  # Ejecutar el programa
  java usoprodEscalaParalelo
  
  # Registrar el tiempo de fin
  fin=$(date +%s%N)
  
  # Calcular duración en milisegundos
  duracion=$(( (fin - inicio) / 1000000 ))
  
  echo "⏱️  Duración: ${duracion} ms"
  echo "-----------------------------------"
done
