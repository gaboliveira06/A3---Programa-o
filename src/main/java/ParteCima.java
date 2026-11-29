import java.util.Scanner;

public class ParteCima extends Roupa {
    Scanner sc = new Scanner(System.in);

    // atributos
    private String gola;
    private String manga;

    // construtor da classe
    public ParteCima(String codigo, String cor, String preco, String tamanho, String material, String gola,
            String manga) {
        super(codigo, cor, preco, tamanho, material);
        this.gola = gola;
        this.manga = manga;
    }

    public String getGola() {
        return gola;
    }

    public void setGola(String gola) {
        this.gola = gola;
    }

    public String getManga() {
        return manga;
    }

    public void setManga(String manga) {
        this.manga = manga;
    }

    public String contagem() {
        return getCodigo() + " | " + getCor() + " | " + getpreco();
    }

    public String mostra() {
        return getCodigo() + " | " + getCor() + " | " + getpreco() + " | " + getTamanho() + " | " + getMaterial()
                + " | " + getGola() + " | " + getManga();
    }

}