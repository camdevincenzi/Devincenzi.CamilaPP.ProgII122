
package gestorexpedientes;

/**
 * Excepción que se lanza si un expediente ya existe.
 */

public class ExpedienteDuplicadoException extends Exception {
    public ExpedienteDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
