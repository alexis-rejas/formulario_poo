package vallegrande.edu.pe.model;

public class Usuario {
    private String nombre;
    private String correo;
    private boolean aceptaTerminos;

    public Usuario(String nombre, String correo, boolean aceptaTerminos) {
        this.nombre = nombre;
        this.correo = correo;
        this.aceptaTerminos = aceptaTerminos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isAceptaTerminos() {
        return aceptaTerminos;
    }
}