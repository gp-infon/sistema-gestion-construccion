package modelo;

public class ItemComboBox {
    private int id;
    private String codigo;
    private String item;
    
    public ItemComboBox() {
        this.item = "";
        this.codigo = "";
    }
    
    public ItemComboBox(int id, String item) {
        this.id = id;
        this.item = item;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // ¡NUEVOS MÉTODOS PARA TEXTOS!
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }

    @Override
    public String toString() {
        return item;
    }
}