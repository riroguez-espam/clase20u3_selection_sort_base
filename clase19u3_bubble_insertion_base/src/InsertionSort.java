import java.util.Arrays;

public class InsertionSort {

    // TODO 2: Implementar Insertion Sort sobre una copia de "original".
    // Toma clave = datos[i] y mientras j >= 0 compara si datos[j] > clave para desplazar a la derecha.
    // Cuenta comparaciones y desplazamientos y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length); // Copia el arreglo original para no modificarlo

        int comparaciones = 0; // Contador de comparaciones realizadas
        int desplazamientos = 0; // Contador de desplazamientos hacia la derecha

        for (int i = 1; i < copia.length; i++) { // Recorre desde el segundo elemento hasta el final
            int clave = copia[i]; // Guarda el valor actual que se va a insertar
            int j = i - 1; // Índice del elemento anterior a la clave

            while (j >= 0) { // Recorre hacia la izquierda mientras haya elementos
                comparaciones++; // Cuenta la comparación entre copia[j] y clave
                if (copia[j] > clave) { // Si el elemento izquierdo es mayor que la clave
                    copia[j + 1] = copia[j]; // Desplaza el elemento una posición a la derecha
                    desplazamientos++; // Cuenta el desplazamiento realizado
                    j--; // Avanza una posición hacia la izquierda
                } else { // Si ya no es mayor, encontró la posición correcta
                    break; // Sale del ciclo interno
                }
            }

            copia[j + 1] = clave; // Inserta la clave en su posición ordenada
        }

        return new MetricasOrdenamiento(copia, comparaciones, desplazamientos); // Devuelve el arreglo ordenado y sus métricas
    }
}
