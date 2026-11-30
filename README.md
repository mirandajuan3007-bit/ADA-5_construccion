# ADA-5_construccion

Actividad de Aprendizaje 5 de Construcción de Software: refactorización del
módulo heredado `GestorInventario` aplicando control de versiones con Git,
pruebas unitarias con JUnit 5 y documentación con Javadoc.

## Estructura

```
src/main/java/documento_antes/GestorInventario.java   código de producción
src/test/java/GestorInventarioTest.java               pruebas unitarias (JUnit 5)
docs/                                                 documentación HTML generada con Javadoc
pom.xml                                               configuración de Maven
```

## Cambios de la versión 1.1

### Defectos corregidos
1. **`calcularPrecioFinal`**: no validaba el porcentaje de descuento. Ahora lanza
   `IllegalArgumentException` si está fuera del rango [0, 100].
2. **`hayStockSuficiente`**: usaba `>` en lugar de `>=`, por lo que un stock igual
   a la cantidad solicitada se rechazaba. Ahora sí se considera suficiente.
3. **`generarCodigoLote`**: aceptaba números de lote cero o negativos. Ahora lanza
   `IllegalArgumentException` si el número es menor o igual a 0.

### Pruebas agregadas
`GestorInventarioTest` contiene 16 pruebas independientes con estructura AAA
(Arrange, Act, Assert), sin `if` ni ciclos, que cubren casos normales y límite:
descuento de 0 %, 100 %, negativo y mayor a 100; stock exacto, mayor, menor y
valores inválidos; categoría nula o vacía; número de lote cero y negativo.
Usan `assertEquals`, `assertTrue`, `assertFalse`, `assertNull` y `assertThrows`.

### Documentación
La clase y todos sus métodos públicos tienen comentarios Javadoc con las reglas
de negocio y las etiquetas `@author`, `@version`, `@param`, `@return` y `@throws`.
El HTML generado está en [`docs/`](docs/index.html).

## Cómo ejecutar

```bash
mvn test                       # ejecutar las pruebas
javadoc -d docs -encoding UTF-8 -charset UTF-8 -author -version \
        -sourcepath src/main/java documento_antes   # regenerar la documentación
```
