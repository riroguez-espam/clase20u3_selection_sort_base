import java.util.Arrays;

public class VerificadorEstabilidad {

    // TODO 4: Ordenar copia de "original" por nota ascendente usando Insertion Sort ESTABLE.
    // Usa condicion estricta (datos[j].getNota() > clave.getNota()) para conservar orden en empates.
    public RegistroNota[] ordenarPorNotaEstable(RegistroNota[] original) {
        RegistroNota[] datos = Arrays.copyOf(original, original.length); // Copia el arreglo original para no modificarlo

        for (int i = 1; i < datos.length; i++) { // Recorre desde el segundo registro hasta el final
            RegistroNota clave = datos[i]; // Guarda el registro actual a insertar
            int j = i - 1; // Índice del registro anterior

            while (j >= 0 && datos[j].getNota() > clave.getNota()) { // Compara estrictamente (>) para mantener el orden en empates
                datos[j + 1] = datos[j]; // Desplaza el registro mayor una posición a la derecha
                j--; // Retrocede una posición hacia la izquierda
            }

            datos[j + 1] = clave; // Inserta la clave en su posición ordenada estable
        }

        return datos; // Devuelve el arreglo ordenado por nota de forma estable
    }
}
