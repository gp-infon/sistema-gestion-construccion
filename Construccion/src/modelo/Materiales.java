package modelo;

public class Materiales {
    private int id;
    private String codigo_material;
    private String nombre_material;
    private String unidad_medida;
    private String tipo_material;
    private int porcentaje_iva;
    private int precioUnitarioBase;

    public Materiales() {
    }
    
    public Materiales(int id, String codigo_material, String nombre_material, String unidad_medida, String tipo_material, int porcentaje_iva, int precioUnitarioBase) {
        this.id = id;
        this.codigo_material = codigo_material;
        this.nombre_material = nombre_material;
        this.unidad_medida = unidad_medida;
        this.tipo_material = tipo_material;
        this.porcentaje_iva = porcentaje_iva;
        this.precioUnitarioBase = precioUnitarioBase;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo_material() {
        return codigo_material;
    }

    public void setCodigo_material(String codigo_material) {
        this.codigo_material = codigo_material;
    }

    public String getNombre_material() {
        return nombre_material;
    }

    public void setNombre_material(String nombre_material) {
        this.nombre_material = nombre_material;
    }

    public String getUnidad_medida() {
        return unidad_medida;
    }

    public void setUnidad_medida(String unidad_medida) {
        this.unidad_medida = unidad_medida;
    }

    public String getTipo_material() {
        return tipo_material;
    }

    public void setTipo_material(String tipo_material) {
        this.tipo_material = tipo_material;
    }

    public int getPorcentaje_iva() {
        return porcentaje_iva;
    }

    public void setPorcentaje_iva(int porcentaje_iva) {
        this.porcentaje_iva = porcentaje_iva;
    }

    public int getPrecioUnitarioBase() {
        return precioUnitarioBase;
    }

    public void setPrecioUnitarioBase(int precioUnitarioBase) {
        this.precioUnitarioBase = precioUnitarioBase;
    }

    @Override
    public String toString() {
        return "Materiales{" + "id=" + id + ", codigo_material=" + codigo_material + ", nombre_material=" + nombre_material + ", unidad_medida=" + unidad_medida + ", tipo_material=" + tipo_material + ", porcentaje_iva=" + porcentaje_iva + ", precioUnitarioBase=" + precioUnitarioBase + '}';
    }
    
    
    
}