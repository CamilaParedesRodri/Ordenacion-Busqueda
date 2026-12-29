# Ordenación y búsqueda de arreglos

Aplicación educativa de escritorio desarrollada en Java para explorar algoritmos clásicos de estructuras de datos. Permite ingresar un arreglo de enteros, aplicar un algoritmo de ordenación o búsqueda y revisar sus resultados y pasos.

## Funcionalidades

- Ingreso de hasta 500 enteros mediante diálogos, con validación y opción de cancelar.
- Selección de seis implementaciones de ordenación ascendente.
- Tres métodos de búsqueda.
- Menús numéricos sencillos mediante Swing y resultados con registro desplazable de pasos.
- Posibilidad de cambiar el arreglo y volver al menú sin reiniciar el programa.
- Conservación del arreglo original durante cada operación.

## Algoritmos

| Ordenación | Caso promedio | Peor caso |
| --- | --- | --- |
| Burbuja menor (recorrido hacia atrás) | O(n²) | O(n²) |
| Burbuja mayor (recorrido hacia adelante) | O(n²) | O(n²) |
| Inserción | O(n²) | O(n²) |
| Selección | O(n²) | O(n²) |
| MergeSort | O(n log n) | O(n log n) |
| QuickSort | O(n log n) | O(n²) |

| Búsqueda | Peor caso | Requisito |
| --- | --- | --- |
| Secuencial | O(n) | Ninguno |
| Secuencial ordenada | O(n) | Arreglo ordenado |
| Binaria | O(log n) | Arreglo ordenado |

Las búsquedas ordenadas trabajan sobre una copia ascendente preparada previamente con `Arrays.sort()`; el índice mostrado corresponde a esa copia y empieza en cero. Las complejidades de búsqueda indicadas no incluyen la preparación de la copia. Los resultados de ordenación también se calculan sobre copias del arreglo original. El registro visual muestra hasta 500 pasos y avisa si se omitieron pasos adicionales.

## Tecnologías

- Java (JDK 24)
- Swing (interfaz gráfica)
- Maven
- JUnit 5

## Ejecución

Desde la carpeta raíz del proyecto:

```bash
mvn clean package
java -jar target/ordenacion-busqueda-1.0.0.jar
```

La aplicación abrirá una interfaz gráfica. Introduce la cantidad y los valores mediante los cuadros de diálogo. Selecciona la operación y el algoritmo con las opciones numéricas. Si eliges búsqueda, indica el número que deseas buscar.

## Pruebas

```bash
mvn test
```

Se verifican los seis métodos de ordenación frente a `Arrays.sort()` y las tres búsquedas con casos de datos vacíos, negativos, repetidos, ordenados, descendentes, aleatorios, objetivos ausentes y valores extremos.

## Estructura

```text
src/
├── main/java/ordenacionbusqueda/
│   ├── OrdenacionBusqueda.java
│   ├── AlgoritmosOrdenacion.java
│   └── AlgoritmosBusqueda.java
└── test/java/ordenacionbusqueda/
    └── AlgoritmosTest.java
pom.xml
README.md
.gitignore
```

## Autora

Camila Paredes — Estudiante de Ingeniería en Software, Escuela Politécnica Nacional (EPN).
