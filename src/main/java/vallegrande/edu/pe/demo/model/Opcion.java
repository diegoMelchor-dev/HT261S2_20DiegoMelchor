package vallegrande.edu.pe.demo.model;

/**
 * Elemento (id + nombre) para los ComboBox de tipo de dispositivo y técnico.
 */
public record Opcion(int id, String nombre) {

    @Override
    public String toString() {
        return nombre;
    }
}