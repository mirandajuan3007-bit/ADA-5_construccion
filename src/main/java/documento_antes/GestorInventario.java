package documento_antes;

/**
 * Reglas de negocio básicas para la gestión de un inventario: cálculo del
 * precio de venta, verificación de disponibilidad y generación de códigos
 * de lote.
 *
 * <p>La clase no guarda estado, así que una misma instancia puede
 * reutilizarse en varias operaciones sin efectos secundarios.</p>
 *
 * @author Juan Hernández Miranda
 * @version 1.1
 */
public class GestorInventario {

    /** Porcentaje adicional (5 %) que se descuenta a los clientes frecuentes. */
    private static final double DESCUENTO_CLIENTE_FRECUENTE = 0.05;

    /**
     * Crea un gestor de inventario. No requiere configuración previa.
     */
    public GestorInventario() {
        // Sin estado que inicializar.
    }

    /**
     * Calcula el precio que pagará el cliente después de aplicar los descuentos.
     *
     * <p>Primero se aplica el descuento promocional sobre el precio base y,
     * si el cliente es frecuente, se descuenta un 5 % adicional sobre el
     * monto ya rebajado (los descuentos son acumulativos, no se suman).
     * Por ejemplo, 100 con 10 % y cliente frecuente da 85.5, no 85.</p>
     *
     * <p>El descuento se limita a [0, 100] porque un valor negativo
     * encarecería el producto y uno mayor a 100 produciría precios negativos.</p>
     *
     * @param precioBase          precio de lista del producto; debe ser mayor o igual a 0
     * @param porcentajeDescuento descuento promocional expresado en porcentaje, de 0 a 100
     * @param esClienteFrecuente  {@code true} si el cliente tiene derecho al 5 % adicional
     * @return el precio final a cobrar, nunca negativo
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} está fuera del rango [0, 100]
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * DESCUENTO_CLIENTE_FRECUENTE);
        }
        return total;
    }

    /**
     * Indica si hay existencias suficientes para surtir un pedido.
     *
     * <p>Un pedido puede surtirse cuando el stock alcanza exactamente la
     * cantidad solicitada, ya que se vende todo lo disponible. Los datos
     * inválidos (stock negativo o un pedido de cero o menos unidades) no
     * lanzan excepción: se tratan como pedidos que no pueden surtirse.</p>
     *
     * @param stockActual        unidades disponibles en almacén
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor a 0
     * @return {@code true} si el pedido es válido y {@code stockActual} es mayor o
     *         igual a {@code cantidadSolicitada}; {@code false} en cualquier otro caso
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el identificador de un lote con el formato {@code CATEGORIA-NUMERO}.
     *
     * <p>La categoría se normaliza (sin espacios en los extremos y en
     * mayúsculas) para que una misma categoría escrita de formas distintas
     * produzca siempre el mismo código, por ejemplo
     * {@code " herramientas "} y {@code 12} producen {@code "HERRAMIENTAS-12"}.</p>
     *
     * <p>Si no hay categoría, se devuelve {@code null} para indicar que no
     * se pudo generar un código. Si el número de lote no es positivo, se lanza
     * una excepción, porque los lotes se numeran desde 1.</p>
     *
     * @param categoria nombre de la categoría del producto; puede ser {@code null}
     * @param numero    número consecutivo del lote; debe ser mayor a 0
     * @return el código del lote normalizado, o {@code null} si la categoría
     *         es {@code null}, está vacía o solo contiene espacios
     * @throws IllegalArgumentException si la categoría es válida y {@code numero} es menor o igual a 0
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero de lote debe ser positivo");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
