package ordenacionbusqueda;

import java.util.function.Consumer;

/** Búsquedas que devuelven un índice base cero o -1 si no hay coincidencia. */
public final class AlgoritmosBusqueda {
    private AlgoritmosBusqueda() {}

    public static int secuencial(int[] datos, int objetivo, Consumer<String> paso) {
        for (int i = 0; i < datos.length; i++) {
            paso.accept("Compara el índice " + i + ": " + datos[i]);
            if (datos[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }

    /** Requiere un arreglo ordenado de forma ascendente. */
    public static int secuencialOrdenada(int[] datos, int objetivo, Consumer<String> paso) {
        for (int i = 0; i < datos.length; i++) {
            paso.accept("Compara el índice " + i + ": " + datos[i]);
            if (datos[i] == objetivo) {
                return i;
            }
            if (datos[i] > objetivo) {
                break;
            }
        }
        return -1;
    }

    /** Requiere un arreglo ordenado de forma ascendente. */
    public static int binaria(int[] datos, int objetivo, Consumer<String> paso) {
        int izquierda = 0;
        int derecha = datos.length - 1;
        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            paso.accept("Rango [" + izquierda + ", " + derecha + "], medio "
                    + medio + ": " + datos[medio]);
            if (datos[medio] == objetivo) {
                return medio;
            }
            if (datos[medio] < objetivo) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return -1;
    }
}
