public class ComparadorEscenarios {

    // TODO 3: Ejecutar bubble.ordenar(datos) e insertion.ordenar(datos) e imprimir en dos lineas
    // nombre, resultado, comparaciones y movimientos de cada algoritmo.
    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        MetricasOrdenamiento resBubble = bubble.ordenar(datos); // Ejecuta Bubble Sort optimizado sobre una copia de los datos
        MetricasOrdenamiento resInsertion = insertion.ordenar(datos); // Ejecuta Insertion Sort sobre una copia de los datos

        System.out.println("Escenario " + nombreEscenario + ": " + resBubble.resumenDatos()); // Imprime el nombre del escenario y el arreglo ordenado
        System.out.println("  Bubble Opt. | comp=" + resBubble.getComparaciones() + ", intercambios=" + resBubble.getMovimientos()); // Muestra las métricas de Bubble Sort
        System.out.println("  Insertion   | comp=" + resInsertion.getComparaciones() + ", desplazamientos=" + resInsertion.getMovimientos()); // Muestra las métricas de Insertion Sort
    }
}
