---
name: organizador-sorts-html
description: >-
  Construye un organizador grafico HTML autocontenido que explica el codigo
  y los algoritmos Bubble Sort optimizado, Insertion Sort y Selection Sort en src/.
---

# Guía de Ejecución: Organizador Gráfico HTML de Algoritmos de Ordenamiento

Cuando el docente o estudiante solicite generar el organizador gráfico HTML del proyecto, sigue exactamente estos pasos:

1. **Leer el código fuente en `src/` (en `clase20u3_selection_sort_base/src/`):**
   - Revisa obligatoriamente `BubbleSortOptimizado.java`, `InsertionSort.java`, `SelectionSort.java` y `OrdenadorObjetosSelection.java` para extraer la lógica real de comparaciones, intercambios/desplazamientos, búsqueda de `indiceMin` y ordenamiento de `ProductoTienda`.
   - Si necesitas contexto adicional de métricas o ejecución, apóyate también en `MetricasOrdenamiento.java`, `ProductoTienda.java` y `Main.java`.

2. **Generar el archivo HTML autocontenido `organizador_sorts.html`:**
   - Créalo en la raíz del proyecto (`clase20u3_selection_sort_base/organizador_sorts.html`), con CSS limpio (tema oscuro legible) y JavaScript vanilla sin dependencias externas obligatorias.
   - Debe incluir exactamente los siguientes bloques visuales y de contenido:
     1. **Mapa conceptual y cuadro comparativo de los 3 algoritmos** (`Bubble Sort optimizado`, `Insertion Sort` y `Selection Sort`):
        - Columnas para *Comparaciones*, *Intercambios / Desplazamientos*, *Mejor caso*, *Peor caso* y *Estabilidad*.
        - Destaca explícitamente por qué **Insertion Sort** alcanza desempeño lineal `O(n)` en arreglos ya ordenados o casi ordenados (termina el ciclo interno tras 1 comparación y 0 desplazamientos cuando `datos[i - 1] <= clave`) y cómo la bandera `huboIntercambio` optimiza a **Bubble Sort**.
     2. **Diagrama visual de pasadas:**
        - Representación paso a paso (interactiva o visual por pasadas) de los algoritmos, destacando por qué **Selection Sort** realiza como máximo `n - 1` intercambios (un intercambio por pasada solo cuando `indiceMin != i`).
     3. **Explicación guiada del código fuente del proyecto Java:**
        - Explica de forma clara cada clase y método real leído de `src/` (`BubbleSortOptimizado`, `InsertionSort`, `SelectionSort` y `OrdenadorObjetosSelection`), citando sus nombres exactos y cómo contabilizan métricas.

3. **Tono académico y resumen final:**
   - Redacta todo el contenido en español claro y académico.
   - Al finalizar, muestra un resumen breve indicando la ruta del archivo `organizador_sorts.html` generado y cómo abrirlo en el navegador.
