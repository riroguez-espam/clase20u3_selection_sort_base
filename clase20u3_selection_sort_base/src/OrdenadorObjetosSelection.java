import java.util.Arrays;

public class OrdenadorObjetosSelection {

    // TODO 2: Ordenar una copia del arreglo de ProductoTienda por su atributo precio (menor a mayor)
    // aplicando el algoritmo Selection Sort:
    // - Usar getPrecio() en la comparacion datos[j].getPrecio() < datos[indiceMin].getPrecio().
    // - Intercambiar solo cuando indiceMin != i al cierre de la pasada.
    // - Retornar el nuevo arreglo ordenado.
    public ProductoTienda[] ordenarPorPrecio(ProductoTienda[] original) {
        ProductoTienda[] datos = Arrays.copyOf(original, original.length); // Copia el arreglo original de productos
        int n = datos.length; // Guarda la cantidad de productos

        for (int i = 0; i < n - 1; i++) { // Recorre cada posición donde irá el producto más barato
            int indiceMin = i; // Asume que el producto en i tiene el menor precio
            for (int j = i + 1; j < n; j++) { // Busca un precio menor en el resto del arreglo
                if (datos[j].getPrecio() < datos[indiceMin].getPrecio()) { // Compara los precios de ambos productos
                    indiceMin = j; // Actualiza el índice del producto con menor precio
                }
            }
            if (indiceMin != i) { // Intercambia solo si encontró un producto más barato
                ProductoTienda temp = datos[i]; // Respalda el producto en la posición i
                datos[i] = datos[indiceMin]; // Coloca el producto más barato en la posición i
                datos[indiceMin] = temp; // Mueve el producto respaldado a indiceMin
            }
        }

        return datos; // Retorna el nuevo arreglo ordenado por precio ascendente
    }
}
