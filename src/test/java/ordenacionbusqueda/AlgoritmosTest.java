package ordenacionbusqueda;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AlgoritmosTest {
    private static final Consumer<String> SIN_REGISTRO = paso -> {};
    private static final List<BiConsumer<int[], Consumer<String>>> ORDENACIONES = List.of(
            AlgoritmosOrdenacion::burbujaMenor, AlgoritmosOrdenacion::burbujaMayor,
            AlgoritmosOrdenacion::insercion, AlgoritmosOrdenacion::seleccion,
            AlgoritmosOrdenacion::mergeSort, AlgoritmosOrdenacion::quickSort);

    @Test
    void ordenaArregloVacioYUnitario() {
        verificar(new int[]{});
        verificar(new int[]{8});
    }

    @Test
    void ordenaArregloAscendenteYDescendente() {
        verificar(new int[]{1, 2, 3, 4});
        verificar(new int[]{4, 3, 2, 1});
    }

    @Test
    void ordenaDuplicadosNegativosYExtremos() {
        verificar(new int[]{5, -2, 5, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, -2});
    }

    @Test
    void ordenaDatosAleatorios() {
        verificar(new Random(24).ints(100, -20, 21).toArray());
    }

    @Test
    void buscaEnArregloDesordenado() {
        int[] datos = {9, 1, 5, 1};
        assertEquals(1, AlgoritmosBusqueda.secuencial(datos, 1, SIN_REGISTRO));
        assertEquals(2, AlgoritmosBusqueda.secuencial(datos, 5, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.secuencial(datos, 8, SIN_REGISTRO));
    }

    @Test
    void buscaSecuencialmenteEnArregloOrdenado() {
        int[] datos = {-3, 0, 4, 9};
        assertEquals(0, AlgoritmosBusqueda.secuencialOrdenada(datos, -3, SIN_REGISTRO));
        assertEquals(3, AlgoritmosBusqueda.secuencialOrdenada(datos, 9, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.secuencialOrdenada(datos, 7, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.secuencialOrdenada(datos, 10, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.secuencialOrdenada(datos, -4, SIN_REGISTRO));
    }

    @Test
    void buscaBinariamenteConDuplicados() {
        int[] datos = {-4, 2, 2, 2, 6};
        int indice = AlgoritmosBusqueda.binaria(datos, 2, SIN_REGISTRO);
        assertTrue(indice >= 0 && indice < datos.length);
        assertEquals(2, datos[indice]);
        assertEquals(0, AlgoritmosBusqueda.binaria(datos, -4, SIN_REGISTRO));
        assertEquals(4, AlgoritmosBusqueda.binaria(datos, 6, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.binaria(datos, 3, SIN_REGISTRO));
    }

    @Test
    void lasTresBusquedasAceptanArregloVacio() {
        assertEquals(-1, AlgoritmosBusqueda.secuencial(new int[0], 1, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.secuencialOrdenada(new int[0], 1, SIN_REGISTRO));
        assertEquals(-1, AlgoritmosBusqueda.binaria(new int[0], 1, SIN_REGISTRO));
    }

    private void verificar(int[] entrada) {
        int[] esperado = entrada.clone();
        Arrays.sort(esperado);
        for (var ordenar : ORDENACIONES) {
            int[] copia = entrada.clone();
            ordenar.accept(copia, SIN_REGISTRO);
            assertArrayEquals(esperado, copia);
        }
    }
}
