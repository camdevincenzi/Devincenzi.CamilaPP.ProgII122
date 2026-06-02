
package gestorexpedientes;

/**
 * Representa un avistamiento aereo.
 * Contiene el la ubicacion donde se vio.
 */

public class AvistamientoAereo extends Expediente implements Analizable {
    private String ubicacion;

    public AvistamientoAereo(String codigo, String agenteResponsable, NivelSecreto nivelSecreto, String ubicacion) {
        super(codigo, agenteResponsable, nivelSecreto);
        this.ubicacion = ubicacion;
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + super.toString() + ", ubicacion=" + ubicacion + "]";
    }

    @Override
    public void analizar() {
        System.out.println("Se analizo el avistamiento aereo: " + getCodigo());
    }
}
