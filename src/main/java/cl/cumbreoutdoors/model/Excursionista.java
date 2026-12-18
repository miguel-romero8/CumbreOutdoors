package cl.cumbreoutdoors.model;

public class Excursionista {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String nivelExperiencia; // "Principiante", "Intermedio", "Avanzado"

    public Excursionista(String rut, String nombreCompleto, String telefono, String nivelExperiencia) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setNivelExperiencia(nivelExperiencia);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }
        this.rut = rut.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos.");
        }
        this.telefono = telefono.trim();
    }

    public String getNivelExperiencia() {
        return nivelExperiencia;
    }

    public void setNivelExperiencia(String nivelExperiencia) {
        if (nivelExperiencia == null || nivelExperiencia.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar un nivel de experiencia.");
        }
        this.nivelExperiencia = nivelExperiencia.trim();
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}