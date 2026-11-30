package documento_antes;

/**
 * se puede hacer rl calculo del
 * precio de venta, verificacion de disponibilidad y generacion de codigos
 * de lote
 *
 * <p>La clase no guarda estado</p>
 *
 * @author Juan Hernandez
 * @version 1.1
 */
public class GestorInventario {

    /** Porcentaje adicional 5 % que se descuenta a los clientes frecuentes*/
    private static final double DESCUENTO_CLIENTE_FRECUENTE = 0.05;

    /**
     * creaa un gestor de invertario nio necesitasconfiguracion previa.
     */
    public GestorInventario() {
        // Sin estado que inicializar.
    }

    /**
     *calcula el prcio despues de agregar el descuento.
     *
     * <p>Primero se aplica el descuento promocional sobre el precio base y,
     * si el cliente es frecuente, se descuenta un 5 % adicional sobre el
     * monto ya rebajado (los descuentos son acumulativos, no se suman).
     * Por ejemplo, 100 con 10 % y cliente frecuente da 85.5, no 85.</p>
     *
     * <p>El descuento se limita a [0, 100] porque un valor negativo
     * encareceria el producto y uno mayor a 100 produciria precios negativos.</p>
     *
     * @param precioBase         
     * @param porcentajeDescuento 
     * @param esClienteFrecuente  
     * @return 
     * @throws IllegalArgumentException 
     *                                  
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
     * <p>un pedido puede surtirse cuando el stock alcanza exactamente la
     * cantidad solicitada, ya que se vende todo lo disponibl. Los datos
     * invalidos (stoc negativo o un pedido de cero o menos unidades) no
     * lanzan excepcion: se tratan como pedidos que no pueden surtirse.</p>
     *
     * @param stockActual        unidades disponibles en almacen
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor a 0
     * @return {@code true} si el pedido es valido y {@code stockActual} es mayor o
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
     * <p>La categoria se normaliza (sin espacios en los extremos y en
     * mayusculas) para que una misma categoria escrita de formas distintas
     * produzca siempre el mismo codigo, por ejemplo
     * {@code " herramientas "} y {@code 12} producen {@code "HERRAMIENTAS-12"}.</p>
     *
     * <p>Si no hay categoria, se devuelve {@code null} para indicar que no
     * se pudo generar un codigo
     * </p>
     *
     * @param categoria 
     * @param numero    numero consecutivo del lote; debe ser mayor a 0
     * @return el codigo del lote normalizado, o {@code null} si la categoria
     *         es {@code null}, esta vacia o solo contiene espacios
     * @throws IllegalArgumentException si la categoria es valida y {@code numero} es menor o igual a 0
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
