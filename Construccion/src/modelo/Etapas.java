package modelo;

    public class Etapas {
        private int id;
        private String codigo_proyecto;
        private String nombre_etapa;
        private String fecha_inicio;
        private String fecha_fin;
        private int costoManoDeObra;
        private int materiales_etapa;

    public Etapas() {
    }
    
    public Etapas(int id, String codigo_proyecto, String nombre_etapa, String fecha_inicio, String fecha_fin, int costoManoDeObra, int materiales_etapa) {
        this.id = id;
        this.codigo_proyecto = codigo_proyecto;
        this.nombre_etapa = nombre_etapa;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.costoManoDeObra = costoManoDeObra;
        this.materiales_etapa = materiales_etapa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo_proyecto() {
        return codigo_proyecto;
    }

    public void setCodigo_proyecto(String codigo_proyecto) {
        this.codigo_proyecto = codigo_proyecto;
    }

    public String getNombre_etapa() {
        return nombre_etapa;
    }

    public void setNombre_etapa(String nombre_etapa) {
        this.nombre_etapa = nombre_etapa;
    }

    public String getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(String fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public String getFecha_fin() {
        return fecha_fin;
    }

    public void setFecha_fin(String fecha_fin) {
        this.fecha_fin = fecha_fin;
    }

    public int getCostoManoDeObra() {
        return costoManoDeObra;
    }

    public void setCostoManoDeObra(int costoManoDeObra) {
        this.costoManoDeObra = costoManoDeObra;
    }

    public int getMateriales_etapa() {
        return materiales_etapa;
    }

    public void setMateriales_etapa(int materiales_etapa) {
        this.materiales_etapa = materiales_etapa;
    }

    @Override
    public String toString() {
        return "Etapas{" + "id=" + id + ", codigo_proyecto=" + codigo_proyecto + ", nombre_etapa=" + nombre_etapa + ", fecha_inicio=" + fecha_inicio + ", fecha_fin=" + fecha_fin + ", costoManoDeObra=" + costoManoDeObra + ", materiales_etapa=" + materiales_etapa + '}';
    }
    
    
    
}