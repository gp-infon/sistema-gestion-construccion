package modelo;

public class Contratista {
    private int id;
    private String numero_doc;
    private String nombresYapellidos;
    private String telefono;
    private String direccion;
    private String email;
    private String edificio_proyecto_Codigo_proyecto;

    public Contratista() {
    }
    
    public Contratista(int id, String numero_doc, String nombresYapellidos, String telefono, String direccion, String email, String edificio_proyecto_Codigo_proyecto) {
        this.id = id;
        this.numero_doc = numero_doc;
        this.nombresYapellidos = nombresYapellidos;
        this.telefono = telefono;
        this.direccion = direccion;
        this.email = email;
        this.edificio_proyecto_Codigo_proyecto = edificio_proyecto_Codigo_proyecto;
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
    
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getEdificio_proyecto_Codigo_proyecto() {
        return edificio_proyecto_Codigo_proyecto;
    }

    public void setEdificio_proyecto_Codigo_proyecto(String edificio_proyecto_Codigo_proyecto) {
        this.edificio_proyecto_Codigo_proyecto = edificio_proyecto_Codigo_proyecto;
    }

    @Override
    public String toString() {
        return "Contratista{" + "id=" + id + ", numero_doc=" + numero_doc + ", nombresYapellidos=" + nombresYapellidos + ", telefono=" + telefono + ", direccion=" + direccion + ", email=" + email + ", edificio_proyecto_Codigo_proyecto=" + edificio_proyecto_Codigo_proyecto + '}';
    }
}