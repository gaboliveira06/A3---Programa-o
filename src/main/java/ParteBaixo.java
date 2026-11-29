import java.util.Scanner;

public class ParteBaixo extends Roupa {
    Scanner sc = new Scanner(System.in);

    // atributos
    private String cintura;
    private String ziper;

    // Construtor
    public ParteBaixo(String codigo, String cor, String preco, String tamanho, String material, String cintura,
            String ziper) {
        super(codigo, cor, preco, tamanho, material);
        this.cintura = cintura;
        this.ziper = ziper;
    }

    public String getCintura() {
        return cintura;
    }

    public void setCintura(String cintura) {
        this.cintura = cintura;
    }

    public String getZiper() {
        return ziper;
    }

    public void setZiper(String ziper) {
        this.ziper = ziper;
    }

    public String contagem() {
        return getCodigo() + " | " + getCor() + " | " + getpreco();
    }

    public String mostra() {
        return getCodigo() + " | " + getCor() + " | " + getpreco() + " | " + getTamanho() + " | " + getMaterial()
                + " | " + getCintura() + " | " + getZiper();
    }
}