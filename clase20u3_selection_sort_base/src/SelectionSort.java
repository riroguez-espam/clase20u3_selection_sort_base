import java.util.Arrays;

public class SelectionSort {

    // TODO 1: Implementar Selection Sort ascendente contando comparaciones e intercambios.
    // - Copiar original en un nuevo arreglo datos.
    // - En cada pasada i (0 hasta n - 2), buscar indiceMin desde j = i + 1 hasta n - 1.
    // - Incrementar comparaciones en cada evaluacion (datos[j] < datos[indiceMin]).
    // - Solo si indiceMin != i, intercambiar datos[i] con datos[indiceMin] e incrementar intercambios.
    // - Retornar new MetricasOrdenamiento(datos, comparaciones, intercambios).
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] datos = Arrays.copyOf(original, original.length); // Copia el arreglo original para no modificarlo
        int n = datos.length; // Guarda la longitud del arreglo
        int comparaciones = 0; // Inicializa el contador de comparaciones
        int intercambios = 0; // Inicializa el contador de intercambios

        for (int i = 0; i < n - 1; i++) { // Recorre cada posición donde se colocará el mínimo
            int indiceMin = i; // Asume que el elemento actual i es el menor
            for (int j = i + 1; j < n; j++) { // Busca en la parte no ordenada del arreglo
                comparaciones++; // Cuenta cada comparación realizada
                if (datos[j] < datos[indiceMin]) { // Verifica si encontró un valor menor
                    indiceMin = j; // Actualiza el índice del nuevo mínimo
                }
            }
            if (indiceMin != i) { // Solo intercambia si el mínimo está en otra posición
                int temp = datos[i]; // Respalda temporalmente el valor en i
                datos[i] = datos[indiceMin]; // Mueve el mínimo encontrado a la posición i
                datos[indiceMin] = temp; // Coloca el valor respaldado en indiceMin
                intercambios++; // Incrementa el contador de intercambios
            }
        }

        return new MetricasOrdenamiento(datos, comparaciones, intercambios); // Retorna el arreglo ordenado y sus métricas
    }
}
