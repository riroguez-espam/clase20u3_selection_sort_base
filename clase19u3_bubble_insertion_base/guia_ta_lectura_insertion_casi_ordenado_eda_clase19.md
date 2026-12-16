# Guía de Lectura Autónomo (TA — 1.0h) — Sesión 19 (Unidad 3)

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Martes `15/12/2026`  
**Actividad SGA:** Lectura sobre el desempeño `O(n)` de Insertion Sort en datos casi ordenados

---

## Lectura Breve: ¿Por qué Insertion Sort vuela cuando los datos están casi ordenados?

Cuando escuchamos que Bubble Sort e Insertion Sort son algoritmos `O(n²)`, solemos pensar que siempre son lentos. Sin embargo, **Insertion Sort tiene una ventaja oculta muy valiosa en sistemas reales**: si los datos ya vienen ordenados o tienen muy pocos elementos fuera de lugar, su tiempo baja de `O(n²)` a **`O(n)` (lineal)**.

### ¿Por qué ocurre esto paso a paso?
1. En Insertion Sort, cada elemento nuevo (`clave`) se compara **primero contra el elemento inmediatamente anterior (`datos[i - 1]`)**.
2. Si `datos[i - 1] <= clave`, el ciclo `while` **termina de inmediato tras 1 sola comparación y 0 desplazamientos**.
3. Si el arreglo está completamente ordenado (o casi ordenado con apenas 1 o 2 desajustes), casi cada elemento avanza con **1 comparación**:
   - Arreglo de 6 elementos casi ordenado `[1, 2, 3, 5, 4, 6]` -> hace apenas **`6` comparaciones y `1` desplazamiento**.
   - Arreglo invertido `[6, 5, 4, 3, 2, 1]` -> hace **`15` comparaciones y `15` desplazamientos**.

### ¿Dónde se aprovecha esto en sistemas reales?
- En un **monitor de alertas** o **log bancario**, casi todos los registros llegan en orden por hora (`09:01, 09:02, 09:03`), pero alguno llega 2 segundos tarde por red. Reordenar ese bloque con Insertion Sort toma tiempo casi lineal `O(n)`.
- En algoritmos avanzados de librerías modernas (como TimSort en Python o Java), se combinan algoritmos rápidos con **Insertion Sort** para bloques pequeños o casi ordenados.

---

## Actividades de Comprensión Lectora (Completar e incluir en tu informe PDF)

### 1. Traza rápida de operaciones
Completa las operaciones de Insertion Sort comparando ambos escenarios (`n = 5`):

| Arreglo de entrada | Comparaciones realizadas | Desplazamientos realizados | Comportamiento observado (`O(n)` o `O(n²)`) |
| :--- | :---: | :---: | :---: |
| `[1, 2, 3, 5, 4]` *(casi ordenado)* | | | |
| `[5, 4, 3, 2, 1]` *(invertido)* | | | |

### 2. Preguntas cortas aplicadas
1. En tus propias palabras, ¿por qué Insertion Sort se detiene tan rápido cuando el arreglo está casi ordenado?
2. Si en Bubble Sort optimizado olvidamos la bandera `huboIntercambio`, ¿qué ocurre cuando recibe un arreglo ya ordenado `[1, 2, 3, 4, 5, 6]`?
3. Da un ejemplo de la vida real o de sistemas donde los datos suelan llegar casi ordenados y explica por qué conviene Insertion Sort.
