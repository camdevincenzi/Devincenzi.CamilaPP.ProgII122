
package gestorexpedientes;

/**
 * Representa un registro de radar.
 * Contiene la altitud en que fue detectado.
 */
public class RegistroRadar extends Expediente implements Analizable, GeneradorReporte {
    public int altitud;

    public RegistroRadar(String codigo, String agenteResponsable, NivelSecreto nivelSecreto, int altitud) {
        super(codigo, agenteResponsable, nivelSecreto);
        this.altitud = altitud;
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + super.toString() + ", altitud=" + altitud + "]";
    }
    
    @Override
    public void analizar() {
        System.out.println("Se analizo el registro de radar: " + getCodigo());
    }
    
    @Override
    public void generarReporte() {
        System.out.println("Reporte de radar: " + getCodigo() + ". Altitud detectada: " + altitud + " metros.");
    }
}
