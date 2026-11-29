/*importação do tratamento de exceção para caso o valor digitado
não corresponda com o esperado*/
import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    // declaração da classe usada em Principal
    static Processos processos = new Processos();

    static Scanner lei = new Scanner(System.in);
    static String tipo, subtipo, cor, preco, local;
    static int index, opc = 0;
    static int escolha = 0;

    public static void main(String[] args) {

        System.out.println("Seja bem-vindo!");

        while (opc != 4) {
            System.out.println("\n");
            System.out.println("Escolha uma das opções abaixo:");
            System.out.println("1) Para cadastrar um produto");
            System.out.println("2) Para listar os produtos cadastrados");
            System.out.println("3) Para buscar um produto cadastrado");
            System.out.println("4) Para encerrar o programa");
            System.out.println("Digite o número da opção desejada: ");
            opc = lei.nextInt();
            try {

                System.out.println("\n");
                opcoes(opc);

            } catch (InputMismatchException err) {
                System.out.println("Erro! Digite um valor válido.");
            }

        }

    }

    public static Integer opcoes(int opc) {

        switch (opc) {

            case 1:
                processos.adicionarProduto();
                return 1;

            case 2:
                processos.listarProduto();
                return escolha;

            case 3:
                System.out.println("digite o nome que deseja procurar ");
                String nome = lei.next();
                System.out.println("\n");
                processos.procurarProduto(nome);
                return opc = 4;

            case 4:
                System.out.println("programa encerrando!");
                break;

            default:
                System.out.println("retorne valor valido");
                break;
        }
        return escolha;
    }
}