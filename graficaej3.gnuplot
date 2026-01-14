# --- Configuración general ---
set title "Tiempo de ejecución vs Número de hebras (Matriz por vector de 1000 elementos)"
set xlabel "Número de hebras"
set ylabel "Tiempo (segundos)"
set grid

# Estilo visual
set style data linespoints
set pointsize 1.8
set linetype 1 pointtype 7 linewidth 2 lc rgb "blue"

# Salida en PDF
set terminal pdfcairo enhanced color font "Helvetica,12" size 6,4
set output "grafica_tiemposej3.pdf"

# Dibujar
plot "graficaej3.dat" using 1:2 title "Tiempos de ejecución" with linespoints
