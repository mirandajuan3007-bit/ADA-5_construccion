import documento_antes.GestorInventario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    @Test
    void calcularPrecioFinal_conDescuentoYClienteFrecuente_aplicaAmbosDescuentos() {
        // Arrange
        double precioBase = 100;
        double descuento = 10;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, true);

        // Assert
        assertEquals(85.5, resultado, 0.0001);
    }

    @Test
    void calcularPrecioFinal_descuentoMayorACien_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = 101;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, descuentoInvalido, false));
    }

    @Test
    void hayStockSuficiente_enElLimiteExacto_soloAlcanzaSiNoFalta() {
        // Arrange
        int solicitado = 5;

        // Act
        boolean conStockExacto = gestor.hayStockSuficiente(5, solicitado);
        boolean conUnoMenos = gestor.hayStockSuficiente(4, solicitado);

        // Assert
        assertTrue(conStockExacto);
        assertFalse(conUnoMenos);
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
    void generarCodigoLote_numeroCero_lanzaExcepcion() {
        // Arrange
        int numeroInvalido = 0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ropa", numeroInvalido));
    }
}
