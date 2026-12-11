package modelo;
public class Cliente {
    private int id;
    private String numero_doc;
    private String nombresYapellidos;
    private String telefono;
    private String email;
    private String contrasena;
    private int rol_id;

    public Cliente() {
    }
    
    public Cliente(String numero_doc, String nombresYapellidos, String telefono, String email, String contrasena, int rol_id) {
        this.numero_doc = numero_doc;
        this.nombresYapellidos = nombresYapellidos;
        this.telefono = telefono;
        this.email = email;
        this.contrasena = contrasena;
        this.rol_id = rol_id;
    }

    public Cliente(int id, String numero_doc, String nombresYapellidos, String telefono, String email, String contrasena, int rol_id) {
        this.id = id;
        this.numero_doc = numero_doc;
        this.nombresYapellidos = nombresYapellidos;
        this.telefono = telefono;
        this.email = email;
        this.contrasena = contrasena;
        this.rol_id = rol_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero_doc() {
        return numero_doc;
    }

    public void setNumero_doc(String numero_doc) {
        this.numero_doc = numero_doc;
    }

    public String getNombresYapellidos() {
        return nombresYapellidos;
    }

    public void setNombresYapellidos(String nombresYapellidos) {
        this.nombresYapellidos = nombresYapellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public int getRol_id() {
        return rol_id;
    }

    public void setRol_id(int rol_id) {
        this.rol_id = rol_id;
    }

    @Override
    public String toString() {
        return "Cliente{" + "id=" + id + ", numero_doc=" + numero_doc + ", nombresYapellidos=" + nombresYapellidos + ", telefono=" + telefono + ", email=" + email + ", contrasena=" + contrasena + ", rol_id=" + rol_id + '}';
    }
}