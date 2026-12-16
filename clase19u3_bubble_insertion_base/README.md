# Taller Sesión 19 (Unidad 3) — Bubble Sort Optimizado e Insertion Sort (`O(n²)`)

**Institución:** ESPAM MFL • Carrera de Desarrollo de Software  
**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Martes `15/12/2026` (`17:00 – 20:00` • 3 horas)

---

## 1. Contenido del Repositorio

- `guia_ta_lectura_insertion_casi_ordenado_eda_clase19.md`: **Guía de Lectura TA** sobre desempeño `O(n)` de Insertion Sort en datos casi ordenados.
- `src/MetricasOrdenamiento.java` y `src/RegistroNota.java`: clases modelo ya listas.
- `src/BubbleSortOptimizado.java`: **`TODO 1`** (Bubble Sort con bandera `huboIntercambio` contando operaciones).
- `src/InsertionSort.java`: **`TODO 2`** (Insertion Sort contando comparaciones y desplazamientos).
- `src/ComparadorEscenarios.java`: **`TODO 3`** (comparar escenarios aleatorio, casi ordenado e invertido).
- `src/VerificadorEstabilidad.java`: **`TODO 4`** (ordenamiento estable de `RegistroNota[]`).
- `src/Main.java`: programa principal compilable desde el inicio.

---

## 2. Compilar y Ejecutar en Consola (JDK 17)

```bash
javac -d out src/*.java
java -cp out Main
```

---

## 3. Salida Esperada de Referencia al Completar Todos los `TODO`

```text
Escenario Aleatorio: [1, 2, 3, 5, 8, 9]
  Bubble Opt. | comp=14, intercambios=9
  Insertion   | comp=12, desplazamientos=9
Escenario Casi ordenado: [1, 2, 3, 4, 5, 6]
  Bubble Opt. | comp=9, intercambios=1
  Insertion   | comp=6, desplazamientos=1
Escenario Invertido: [1, 2, 3, 4, 5, 6]
  Bubble Opt. | comp=15, intercambios=15
  Insertion   | comp=15, desplazamientos=15
Estabilidad notas: [Luis (7.5), Mateo (8.0), Ana (9.0), Carla (9.0)]
```

---

## 4. Flujo Obligatorio de Trabajo en GitHub Público

1. Haz **Fork** o crea tu **repositorio público propio** en GitHub a partir de este repositorio base.
2. Crea un **Issue** por cada `TODO` (`TODO 1`..`TODO 4`).
3. Crea una **rama** nueva desde `main` por cada Issue (ejemplo: `git checkout -b feat/todo1-bubble-optimizado`).
4. Resuelve el `TODO`, compila y ejecuta (`javac -d out src/*.java && java -cp out Main`), haz `commit` y `push`.
5. Abre un **Pull Request** hacia `main` y fusiónalo.
6. En Moodle entrega tu **informe PDF** (respuestas de la lectura TA `guia_ta_lectura_insertion_casi_ordenado_eda_clase19.md` y capturas de consola) junto con el **enlace público a tu repositorio en GitHub**.
