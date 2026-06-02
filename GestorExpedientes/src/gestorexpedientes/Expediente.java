
package gestorexpedientes;

import java.util.Objects;

/**
 * Representa un expediente de la organizacion.
 * Contiene el codigo, el agente responsable y el nivel de secreto del expediente.
 */

public class Expediente {
    private String codigo;
    private String agenteResponsable;
    private NivelSecreto nivelSecreto;

    public Expediente(String codigo, String agenteResponsable, NivelSecreto nivelSecreto) {
        this.codigo = codigo;
        this.agenteResponsable = agenteResponsable;
        this.nivelSecreto = nivelSecreto;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public String getAgenteResponsable() {
        return agenteResponsable;
    }
    
    public NivelSecreto getNivelSecreto() {
        return nivelSecreto;
    }
    
    @Override
    public String toString() {
        return "[codigo=" + codigo + ", agente=" + agenteResponsable + ", nivelSecreto=" + nivelSecreto;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Expediente otroExpediente = (Expediente) obj;
        return codigo.equals(otroExpediente.codigo) && agenteResponsable.equals(otroExpediente.agenteResponsable);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(codigo, agenteResponsable);
    }
}
