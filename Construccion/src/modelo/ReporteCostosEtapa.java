package modelo;
public class ReporteCostosEtapa {
    private String nombreEtapa;
    private double materialesNacionales; // IVA 19%
    private double materialesImportados; // IVA 20%
    private double manoDeObra;
    private double subtotal;
public ReporteCostosEtapa() {
    }

    public String getNombreEtapa() {
        return nombreEtapa;
    }

    public void setNombreEtapa(String nombreEtapa) {
        this.nombreEtapa = nombreEtapa;
    }

    public double getMaterialesNacionales() {
        return materialesNacionales;
    }

    public void setMaterialesNacionales(double materialesNacionales) {
        this.materialesNacionales = materialesNacionales;
    }

    public double getMaterialesImportados() {
        return materialesImportados;
    }

    public void setMaterialesImportados(double materialesImportados) {
        this.materialesImportados = materialesImportados;
    }

    public double getManoDeObra() {
        return manoDeObra;
    }

    public void setManoDeObra(double manoDeObra) {
        this.manoDeObra = manoDeObra;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}