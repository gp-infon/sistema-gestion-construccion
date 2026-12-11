package modelo;

public class Edificio {
    private int cliente_id;
    private String codigo_proyecto;
    private String direccion_terreno;
    private String fecha_inicio;
    private String fecha_final;
    private int numeroPisos;
    private String tipo_edificio;

    public Edificio() {
    }
    
    public Edificio(int cliente_id, String codigo_proyecto, String direccion_terreno, String fecha_inicio, String fecha_final, int numeroPisos, String tipo_edificio) {
        this.cliente_id = cliente_id;
        this.codigo_proyecto = codigo_proyecto;
        this.direccion_terreno = direccion_terreno;
        this.fecha_inicio = fecha_inicio;
        this.fecha_final = fecha_final;
        this.numeroPisos = numeroPisos;
        this.tipo_edificio = tipo_edificio;
    }

    public int getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(int cliente_id) {
        this.cliente_id = cliente_id;
    }

    public String getCodigo_proyecto() {
        return codigo_proyecto;
    }

    public void setCodigo_proyecto(String codigo_proyecto) {
        this.codigo_proyecto = codigo_proyecto;
    }

    public String getDireccion_terreno() {
        return direccion_terreno;
    }

    public void setDireccion_terreno(String direccion_terreno) {
        this.direccion_terreno = direccion_terreno;
    }

    public String getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(String fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public String getFecha_final() {
        return fecha_final;
    }

    public void setFecha_final(String fecha_final) {
        this.fecha_final = fecha_final;
    }

    public int getNumeroPisos() {
        return numeroPisos;
    }

    public void setNumeroPisos(int numeroPisos) {
        this.numeroPisos = numeroPisos;
    }

    public String getTipo_edificio() {
        return tipo_edificio;
    }

    public void setTipo_edificio(String tipo_edificio) {
        this.tipo_edificio = tipo_edificio;
    }

    @Override
    public String toString() {
        return "Edificio{" + "id=" + cliente_id + ", codigo_proyecto=" + codigo_proyecto + ", direccion_terreno=" + direccion_terreno + ", fecha_inicio=" + fecha_inicio + ", fecha_final=" + fecha_final + ", numeroPisos=" + numeroPisos + ", tipo_edificio=" + tipo_edificio + '}';
    }
    
    
    
}