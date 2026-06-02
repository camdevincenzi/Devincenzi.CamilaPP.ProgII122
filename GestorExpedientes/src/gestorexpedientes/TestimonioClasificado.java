
package gestorexpedientes;

/**
 * Representa un testimonio clasificado dado por un testigo.
 * Contiene el nombre del testigo.
 */
public class TestimonioClasificado extends Expediente implements GeneradorReporte {
    public String nombreTestigo;

    public TestimonioClasificado(String codigo, String agenteResponsable, NivelSecreto nivelSecreto, String nombreTestigo) {
        super(codigo, agenteResponsable, nivelSecreto);
        this.nombreTestigo = nombreTestigo;
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + super.toString() + ", nombreTestigo=" + nombreTestigo + "]";
    }
    
    @Override
    public void generarReporte() {
        System.out.println("Reporte de testimonio clasificado: " + getCodigo() + ". Nombre clave del testigo: " + nombreTestigo + ".");
    }
}
