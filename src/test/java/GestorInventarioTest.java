import documento_antes.GestorInventario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestorInventarioTest {

    private static final double DELTA = 0.0001;

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // ---------- calcularPrecioFinal ----------

    @Test
    void calcularPrecioFinal_conDescuentoYClienteFrecuente_aplicaAmbosDescuentos() {
        // Arrange
        double precioBase = 100;
        double descuento = 10;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, true);

        // Assert
        assertEquals(85.5, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_descuentoCero_devuelvePrecioBase() {
        // Arrange
        double precioBase = 100;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 0, false);

        // Assert
        assertEquals(100.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_descuentoCien_devuelveCero() {
        // Arrange
        double precioBase = 250;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 100, true);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_precioNegativo_lanzaExcepcion() {
        // Arrange
        double precioInvalido = -1;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioInvalido, 0, false));
    }

    @Test
    void calcularPrecioFinal_descuentoNegativo_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = -5;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, descuentoInvalido, false));
    }

    @Test
    void calcularPrecioFinal_descuentoMayorACien_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = 101;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, descuentoInvalido, false));
    }

    // ---------- hayStockSuficiente ----------

    @Test
    void hayStockSuficiente_stockIgualALaCantidad_devuelveTrue() {
        // Arrange
        int stock = 5;
        int solicitado = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockMayorALaCantidad_devuelveTrue() {
        // Arrange
        int stock = 10;
        int solicitado = 3;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockMenorALaCantidad_devuelveFalse() {
        // Arrange
        int stock = 4;
        int solicitado = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficiente_stockNegativo_devuelveFalse() {
        // Arrange
        int stockInvalido = -1;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockInvalido, 1);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficiente_cantidadCero_devuelveFalse() {
        // Arrange
        int cantidadInvalida = 0;

        // Act
        boolean resultado = gestor.hayStockSuficiente(5, cantidadInvalida);

        // Assert
        assertFalse(resultado);
    }

    // ---------- generarCodigoLote ----------

    @Test
    void generarCodigoLote_categoriaConEspacios_generaCodigoNormalizado() {
        // Arrange
        String categoria = " herramientas ";
        int numero = 12;

        // Act
        String codigo = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("HERRAMIENTAS-12", codigo);
    }

    @Test
    void generarCodigoLote_categoriaNula_devuelveNull() {
        // Arrange
        String categoria = null;

        // Act
        String codigo = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(codigo);
    }

    @Test
    void generarCodigoLote_categoriaVacia_devuelveNull() {
        // Arrange
        String categoria = "   ";

        // Act
        String codigo = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(codigo);
    }

    @Test
    void generarCodigoLote_numeroCero_lanzaExcepcion() {
        // Arrange
        int numeroInvalido = 0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ropa", numeroInvalido));
    }

    @Test
    void generarCodigoLote_numeroNegativo_lanzaExcepcion() {
        // Arrange
        int numeroInvalido = -3;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ropa", numeroInvalido));
    }
}
