import java.util.Arrays;

public class BubbleSortOptimizado {

    // TODO 1: Implementar Bubble Sort optimizado sobre una copia de "original".
    // Usa bandera boolean huboIntercambio para detener el ciclo externo si no hubo intercambios.
    // Cuenta comparaciones e intercambios y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length); // Copia el arreglo original para no modificarlo

        int n = copia.length; // Guarda el tamaño del arreglo
        int comparaciones = 0; // Contador de comparaciones realizadas
        int intercambios = 0; // Contador de intercambios realizados

        for (int i = 0; i < n - 1; i++) { // Recorre cada pasada del ordenamiento
            boolean huboIntercambio = false; // Reinicia la bandera en cada pasada
            for (int j = 0; j < n - 1 - i; j++) { // Compara elementos adyacentes sin revisar los ya ordenados
                comparaciones++; // Cuenta una comparación antes de evaluar
                if (copia[j] > copia[j + 1]) { // Verifica si el elemento actual es mayor que el siguiente
                    int temp = copia[j]; // Guarda temporalmente el valor actual
                    copia[j] = copia[j + 1]; // Mueve el valor menor a la izquierda
                    copia[j + 1] = temp; // Coloca el valor mayor a la derecha
                    intercambios++; // Cuenta el intercambio realizado
                    huboIntercambio = true; // Marca que hubo al menos un cambio en esta pasada
                }
            }
            if (!huboIntercambio) { // Si no hubo intercambios, el arreglo ya está ordenado
                break; // Detiene el algoritmo antes de tiempo
            }
        }

        return new MetricasOrdenamiento(copia, comparaciones, intercambios); // Devuelve el arreglo ordenado y sus métricas
    }
}
