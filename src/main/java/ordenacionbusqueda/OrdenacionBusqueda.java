package ordenacionbusqueda;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.util.Arrays;
import java.util.function.Consumer;

/** Aplicación educativa de ordenación y búsqueda mediante diálogos de Swing. */
public final class OrdenacionBusqueda {
    private static final String TITULO = "Ordenación y búsqueda";
    private static final String[] ORDENACIONES = {
        "Burbuja menor", "Burbuja mayor", "Inserción", "Selección", "MergeSort", "QuickSort"
    };
    private static final String[] BUSQUEDAS = {
        "Secuencial (desordenado)", "Secuencial (ordenado)", "Binaria"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(OrdenacionBusqueda::iniciar);
    }

    private static void iniciar() {
        int[] arreglo = leerArreglo();
        if (arreglo == null) {
            return;
        }

        while (true) {
            Integer opcion = leerOpcion("MENÚ PRINCIPAL\nArreglo: " + Arrays.toString(arreglo),
                    new String[]{"Ordenación", "Búsqueda", "Nuevo arreglo", "Salir"});
            if (opcion == null || opcion == 4) {
                return;
            }
            switch (opcion) {
                case 1 -> menuOrdenacion(arreglo);
                case 2 -> menuBusqueda(arreglo);
                case 3 -> {
                    int[] nuevo = leerArreglo();
                    if (nuevo != null) {
                        arreglo = nuevo;
                    }
                }
            }
        }
    }

    private static int[] leerArreglo() {
        Integer cantidad;
        do {
            cantidad = leerEntero("¿Cuántos elementos desea ingresar?");
            if (cantidad == null) {
                return null;
            }
            if (cantidad < 1 || cantidad > 500) {
                JOptionPane.showMessageDialog(null, "Ingrese una cantidad entre 1 y 500.");
            }
        } while (cantidad < 1 || cantidad > 500);

        int[] arreglo = new int[cantidad];
        for (int i = 0; i < arreglo.length; i++) {
            Integer valor = leerEntero("Ingrese el elemento " + (i + 1) + " de " + cantidad + ":");
            if (valor == null) {
                return null;
            }
            arreglo[i] = valor;
        }
        JOptionPane.showMessageDialog(null, "Arreglo ingresado: " + Arrays.toString(arreglo));
        return arreglo;
    }

    private static Integer leerEntero(String mensaje) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, mensaje, TITULO, JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return null;
            }
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Dato inválido. Ingrese un número entero.");
            }
        }
    }

    private static Integer leerOpcion(String titulo, String[] opciones) {
        StringBuilder menu = new StringBuilder(titulo).append("\n\n");
        for (int i = 0; i < opciones.length; i++) {
            menu.append(i + 1).append(". ").append(opciones[i]).append('\n');
        }
        while (true) {
            Integer opcion = leerEntero(menu.toString());
            if (opcion == null || (opcion >= 1 && opcion <= opciones.length)) {
                return opcion;
            }
            JOptionPane.showMessageDialog(null, "Seleccione una opción válida.");
        }
    }

    private static void menuOrdenacion(int[] original) {
        String[] opciones = Arrays.copyOf(ORDENACIONES, ORDENACIONES.length + 1);
        opciones[ORDENACIONES.length] = "Volver";
        while (true) {
            Integer opcion = leerOpcion("MENÚ DE ORDENACIÓN", opciones);
            if (opcion == null || opcion == opciones.length) {
                return;
            }
            int[] datos = original.clone();
            Registro registro = new Registro();
            switch (opcion) {
                case 1 -> AlgoritmosOrdenacion.burbujaMenor(datos, registro);
                case 2 -> AlgoritmosOrdenacion.burbujaMayor(datos, registro);
                case 3 -> AlgoritmosOrdenacion.insercion(datos, registro);
                case 4 -> AlgoritmosOrdenacion.seleccion(datos, registro);
                case 5 -> AlgoritmosOrdenacion.mergeSort(datos, registro);
                case 6 -> AlgoritmosOrdenacion.quickSort(datos, registro);
            }
            mostrarResultado(ORDENACIONES[opcion - 1],
                    "Arreglo original: " + Arrays.toString(original)
                            + "\nArreglo ordenado: " + Arrays.toString(datos), registro);
        }
    }

    private static void menuBusqueda(int[] original) {
        String[] opciones = Arrays.copyOf(BUSQUEDAS, BUSQUEDAS.length + 1);
        opciones[BUSQUEDAS.length] = "Volver";
        while (true) {
            Integer opcion = leerOpcion("MENÚ DE BÚSQUEDA", opciones);
            if (opcion == null || opcion == opciones.length) {
                return;
            }
            Integer objetivo = leerEntero("Ingrese el número que desea buscar:");
            if (objetivo == null) {
                continue;
            }

            int[] datos = original.clone();
            boolean requiereOrden = opcion != 1;
            if (requiereOrden) {
                Arrays.sort(datos);
            }
            Registro registro = new Registro();
            int indice = switch (opcion) {
                case 1 -> AlgoritmosBusqueda.secuencial(datos, objetivo, registro);
                case 2 -> AlgoritmosBusqueda.secuencialOrdenada(datos, objetivo, registro);
                case 3 -> AlgoritmosBusqueda.binaria(datos, objetivo, registro);
                default -> -1;
            };
            String origen = requiereOrden ? "Copia ordenada" : "Arreglo original";
            String resultado = indice < 0 ? "Dato no encontrado."
                    : "Dato encontrado en el índice " + indice + " (base cero).";
            mostrarResultado(BUSQUEDAS[opcion - 1], origen + ": " + Arrays.toString(datos)
                    + "\nDato buscado: " + objetivo + "\n" + resultado, registro);
        }
    }

    private static void mostrarResultado(String titulo, String resultado, Registro registro) {
        JTextArea area = new JTextArea(resultado + "\n\nPasos del algoritmo:\n" + registro.texto());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setCaretPosition(0);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(540, 310));
        JOptionPane.showMessageDialog(null, scroll, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    private static final class Registro implements Consumer<String> {
        private static final int MAX_PASOS_VISIBLES = 500;
        private final StringBuilder texto = new StringBuilder();
        private int total;

        @Override
        public void accept(String paso) {
            if (total++ < MAX_PASOS_VISIBLES) {
                texto.append(paso).append('\n');
            }
        }

        String texto() {
            if (total == 0) {
                return "No se necesitan pasos adicionales.";
            }
            return texto.toString() + (total > MAX_PASOS_VISIBLES
                    ? "\nSe omitieron " + (total - MAX_PASOS_VISIBLES) + " pasos adicionales."
                    : "");
        }
    }
}
