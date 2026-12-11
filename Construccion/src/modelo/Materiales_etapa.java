package modelo;

public class Materiales_etapa {
    private int id;
    private int cantidad;
    private int precio_unitario;
    private int porcentaje_iva;
    private long subtotal_sin_iva;
    private long monto_iva;
    private long total_con_iva;
    private int materiales_id;
    private int etapa_id;

    public Materiales_etapa() {
    }

    public Materiales_etapa(int id, int cantidad, int precio_unitario, int porcentaje_iva, long subtotal_sin_iva, long monto_iva, long total_con_iva, int materiales_id) {
        this.id = id;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
        this.porcentaje_iva = porcentaje_iva;
        this.subtotal_sin_iva = subtotal_sin_iva;
        this.monto_iva = monto_iva;
        this.total_con_iva = total_con_iva;
        this.materiales_id = materiales_id;
    }

    public Materiales_etapa(int id, int cantidad, int precio_unitario, int porcentaje_iva, long subtotal_sin_iva, long monto_iva, long total_con_iva, int materiales_id, int etapa_id) {
        this.id = id;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
        this.porcentaje_iva = porcentaje_iva;
        this.subtotal_sin_iva = subtotal_sin_iva;
        this.monto_iva = monto_iva;
        this.total_con_iva = total_con_iva;
        this.materiales_id = materiales_id;
        this.etapa_id = etapa_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(int precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public int getPorcentaje_iva() {
        return porcentaje_iva;
    }

    public void setPorcentaje_iva(int porcentaje_iva) {
        this.porcentaje_iva = porcentaje_iva;
    }

    public long getSubtotal_sin_iva() {
        return subtotal_sin_iva;
    }

    public void setSubtotal_sin_iva(long subtotal_sin_iva) {
        this.subtotal_sin_iva = subtotal_sin_iva;
    }

    public long getMonto_iva() {
        return monto_iva;
    }

    public void setMonto_iva(long monto_iva) {
        this.monto_iva = monto_iva;
    }

    public long getTotal_con_iva() {
        return total_con_iva;
    }

    public void setTotal_con_iva(long total_con_iva) {
        this.total_con_iva = total_con_iva;
    }

    public int getMateriales_id() {
        return materiales_id;
    }

    public void setMateriales_id(int materiales_id) {
        this.materiales_id = materiales_id;
    }

    public int getEtapa_id() {
        return etapa_id;
    }

    public void setEtapa_id(int etapa_id) {
        this.etapa_id = etapa_id;
    }

    @Override
    public String toString() {
        return "Materiales_etapa{" + "id=" + id + ", cantidad=" + cantidad + ", precio_unitario=" + precio_unitario + ", subtotal_sin_iva=" + subtotal_sin_iva + ", monto_iva=" + monto_iva + ", materiales_id=" + materiales_id + ", etapa_id=" + etapa_id + ", total_con_iva=" + total_con_iva + '}';
    }
}