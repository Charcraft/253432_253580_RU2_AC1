# 253432_253580_RU2_AC1

Práctica guiada #1 de la recuperación de la Unidad 2 de Estructura de Datos:
**ordenamiento y búsqueda de datos** en Java.

**Integrantes**

- Carlos de Jesús Martínez Pineda — 253432
- Carlos Adrián Alarcón Valencia — 253580

**Materia:** Estructura de Datos, grupo 4C · **Docente:** Diana Beatriz Vázquez Cruz

## Qué hace

Un almacén guarda sus productos (nombre y precio) en una `LinkedList`. Desde un menú de consola se puede:

1. Agregar productos. No acepta nombres vacíos, repetidos ni precios negativos.
2. Ordenar por precio con el orden natural de `Producto` (`Comparable` y `compareTo`).
3. Ordenar por nombre con un `Comparator` externo a la clase.
4. Ver la lista.
5. Buscar un precio con **búsqueda binaria recursiva**.
6. Buscar un nombre con la misma búsqueda binaria, usando el `Comparator` alfabético.
7. Cargar ocho productos de ejemplo.

La búsqueda binaria sólo funciona si los datos están ordenados por la misma clave que se busca. Por eso,
antes de buscar, el almacén ordena la lista por esa clave y la copia a un arreglo: en una `LinkedList`
llegar a la posición del medio cuesta recorrer la lista, en un arreglo es inmediato.

## Estructura

```
src/almacen/Producto.java   modelo, orden natural por precio
src/almacen/Almacen.java    lista, ordenamientos, búsqueda binaria y menú
src/almacen/Main.java       punto de entrada
test/almacen/PruebasAlmacen.java   12 pruebas sin dependencias
diagramas/clases.puml       diagrama de clases (PlantUML)
```

## Cómo ejecutarlo

Requiere JDK 17 o superior.

```bat
ejecutar.bat    :: compila y abre el menú
probar.bat      :: compila y corre las pruebas
```

A mano:

```bash
javac -encoding UTF-8 -d out src/almacen/*.java
java -cp out almacen.Main
```
