
package gestorexpedientes;

import java.util.ArrayList;
import java.util.List;

/**
 * Contiene metodos que permiten la gestión y administración de los expedientes, permite agregar, obtener y filtrar expedientes según el nivel de secreto.
 */

public class ArchivoSecreto {
    private String nombreArchivo;
    private List<Expediente> expedientes;
    
    public ArchivoSecreto (String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
        this.expedientes = new ArrayList<>();
    }
    
    public void agregarExpediente(Expediente expediente) throws ExpedienteDuplicadoException {
        if (expedientes.contains(expediente)) {
            throw new ExpedienteDuplicadoException("Ya existe un expediente con codigo " + expediente.getCodigo() + " y agente " + expediente.getAgenteResponsable() + ".");
        }
        expedientes.add(expediente);
    }
    
    public List<Expediente> obtenerExpedientes() {
        return expedientes;
    }
    
    public List<Expediente> filtrarPorNivel(NivelSecreto nivel) {
        List<Expediente> filtrados = new ArrayList<>();
        
        for (Expediente e : expedientes) {
            if (e.getNivelSecreto() == nivel) {
                filtrados.add(e);
            }
        }
        return filtrados;
    }
}
