package auth;

public class Admin {
    private String id;
    private String usuario;
    private String contrasena;

    public Admin(String id, String usuario, String contrasena) {
        this.id = id;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasena() {
        return contrasena;
    }
}

