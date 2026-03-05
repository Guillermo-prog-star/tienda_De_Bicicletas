package co.sena.tiendabicicletas;

public class Cliente {
    private String documento; // único
    private String nombre;
    private String telefono;

    public Cliente(String documento, String nombre, String telefono) {
        this.documento = documento;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return String.format("Documento=%s | Nombre=%s | Tel=%s", documento, nombre, telefono);
    }
}
