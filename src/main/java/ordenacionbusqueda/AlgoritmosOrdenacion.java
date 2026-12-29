package ordenacionbusqueda;

import java.util.function.Consumer;

/** Algoritmos de ordenación ascendente con un registro opcional de pasos. */
public final class AlgoritmosOrdenacion {
    private AlgoritmosOrdenacion() {}

    public static void burbujaMenor(int[] datos, Consumer<String> paso) {
        for (int i = 1; i < datos.length; i++) {
            paso.accept("Pasada " + i);
            for (int j = datos.length - 1; j >= i; j--) {
                compararEIntercambiar(datos, j - 1, j, paso);
            }
        }
    }

    public static void burbujaMayor(int[] datos, Consumer<String> paso) {
        for (int i = datos.length - 1; i > 0; i--) {
            paso.accept("Pasada " + (datos.length - i));
            for (int j = 0; j < i; j++) {
                compararEIntercambiar(datos, j, j + 1, paso);
            }
        }
    }

    private static void compararEIntercambiar(int[] datos, int i, int j, Consumer<String> paso) {
        boolean intercambia = datos[i] > datos[j];
        paso.accept("Compara [" + i + "] = " + datos[i] + " con [" + j + "] = "
                + datos[j] + (intercambia ? ": intercambia." : ": no intercambia."));
        if (intercambia) {
            intercambiar(datos, i, j);
        }
    }

    public static void insercion(int[] datos, Consumer<String> paso) {
        for (int i = 1; i < datos.length; i++) {
            int actual = datos[i];
            int j = i - 1;
            paso.accept("Inserta " + actual + " desde el índice " + i);
            while (j >= 0 && datos[j] > actual) {
                datos[j + 1] = datos[j];
                paso.accept("Desplaza " + datos[j] + " al índice " + (j + 1));
                j--;
            }
            datos[j + 1] = actual;
            paso.accept("Ubica el elemento en el índice " + (j + 1));
        }
    }

    public static void seleccion(int[] datos, Consumer<String> paso) {
        for (int i = 0; i < datos.length - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < datos.length; j++) {
                if (datos[j] < datos[menor]) {
                    menor = j;
                }
            }
            paso.accept("Pasada " + (i + 1) + ": mínimo " + datos[menor]
                    + " en el índice " + menor);
            if (menor != i) {
                intercambiar(datos, i, menor);
            }
        }
    }

    public static void mergeSort(int[] datos, Consumer<String> paso) {
        mergeSort(datos, 0, datos.length - 1, paso);
    }

    private static void mergeSort(int[] datos, int izquierda, int derecha, Consumer<String> paso) {
        if (izquierda >= derecha) {
            return;
        }
        int medio = izquierda + (derecha - izquierda) / 2;
        paso.accept("Divide el rango [" + izquierda + ", " + derecha + "] en " + medio);
        mergeSort(datos, izquierda, medio, paso);
        mergeSort(datos, medio + 1, derecha, paso);
        int[] temporal = new int[derecha - izquierda + 1];
        int i = izquierda;
        int j = medio + 1;
        int k = 0;
        while (i <= medio && j <= derecha) {
            temporal[k++] = datos[i] <= datos[j] ? datos[i++] : datos[j++];
        }
        while (i <= medio) {
            temporal[k++] = datos[i++];
        }
        while (j <= derecha) {
            temporal[k++] = datos[j++];
        }
        System.arraycopy(temporal, 0, datos, izquierda, temporal.length);
        paso.accept("Fusiona el rango [" + izquierda + ", " + derecha + "]");
    }

    public static void quickSort(int[] datos, Consumer<String> paso) {
        quickSort(datos, 0, datos.length - 1, paso);
    }

    private static void quickSort(int[] datos, int izquierda, int derecha, Consumer<String> paso) {
        // Recurre sobre la mitad menor para limitar la profundidad de la pila.
        while (izquierda < derecha) {
            int pivote = datos[derecha];
            int i = izquierda;
            for (int j = izquierda; j < derecha; j++) {
                if (datos[j] <= pivote) {
                    intercambiar(datos, i++, j);
                }
            }
            intercambiar(datos, i, derecha);
            paso.accept("Pivote " + pivote + " ubicado en el índice " + i);
            if (i - izquierda < derecha - i) {
                quickSort(datos, izquierda, i - 1, paso);
                izquierda = i + 1;
            } else {
                quickSort(datos, i + 1, derecha, paso);
                derecha = i - 1;
            }
        }
    }

    private static void intercambiar(int[] datos, int i, int j) {
        int temporal = datos[i];
        datos[i] = datos[j];
        datos[j] = temporal;
    }
}
