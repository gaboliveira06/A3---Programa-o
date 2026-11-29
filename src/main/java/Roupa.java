public class Roupa {

    // atributos
    private String codigo;
    private String cor;
    private String preco;
    private String tamanho;
    private String material;

    // construtor
    public Roupa(String codigo, String cor, String preco, String tamanho, String material) {
        this.codigo = codigo;
        this.cor = cor;
        this.preco = preco;
        this.tamanho = tamanho;
        this.material = material;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getpreco() {
        return preco;
    }

    public void setpreco(String preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String contagem() {
        return this.codigo + " | " + this.cor + " | " + this.preco;
    }

    public String mostra() {
        return this.codigo + " | " + this.cor + " | " + this.preco + " | " + this.tamanho + " | " + this.material;
    }
}