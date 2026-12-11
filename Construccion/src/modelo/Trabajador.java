package modelo;

public class Trabajador {
    private int id;
    private String numero_doc;
    private String nombreYapellidos;
    private String telefono;
    private int contratista_id;

    public Trabajador() {
    }
    
    public Trabajador(int id, String numero_doc, String nombreYapellidos, String telefono, int contratista_id) {
        this.id = id;
        this.numero_doc = numero_doc;
        this.nombreYapellidos = nombreYapellidos;
        this.telefono = telefono;
        this.contratista_id = contratista_id;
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

    public String getNombreYapellidos() {
        return nombreYapellidos;
    }

    public void setNombreYapellidos(String nombreYapellidos) {
        this.nombreYapellidos = nombreYapellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public int getContratista_id() {
        return contratista_id;
    }

    public void setContratista_id(int contratista_id) {
        this.contratista_id = contratista_id;
    }

    @Override
    public String toString() {
        return "trabajador{" + "id=" + id + ", numero_doc=" + numero_doc + ", nombre y apellidos=" + nombreYapellidos + ", telefono=" + telefono + ", contratista_id=" + contratista_id + '}';
    }
    
    
    
}