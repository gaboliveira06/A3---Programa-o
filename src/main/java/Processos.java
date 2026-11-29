
import java.util.Scanner;

public class Processos extends Catalogo {

    Scanner lei = new Scanner(System.in);
    Catalogo catalogo = new Catalogo();
    int Roupa = 0;

    // função responsável por receber os produtos digitados e cadastra-los no ArrayList
public void adicionarProduto() {

    System.out.println("Deseja adicionar ");
    System.out.println("1) uma parte de cima ");
    System.out.println("2) uma parte de baixo \n");

    int escolha = lei.nextInt();
    lei.nextLine(); // consome a quebra de linha

    if (escolha == 1) {

        System.out.println("Digite o produto que deseja cadastrar\n");
        String tipo = lei.nextLine();

        System.out.println("Digite a cor produto");
        String cor = lei.nextLine();

        System.out.println("Digite o preco do produto");
        String preco = lei.nextLine();

        System.out.println("Digite o tamanho do produto");
        String tamanho = lei.nextLine();

        System.out.println("Digite o material do produto");
        String material = lei.nextLine();

        System.out.println("Digite o tipo de cintura");
        String cintura = lei.nextLine();

        System.out.println("Digite o tipo de ziper");
        String ziper = lei.nextLine();

        partesCimas.add(new ParteCima(tipo, cor, preco, tamanho, material, cintura, ziper));

    } else if (escolha == 2) {

        System.out.println("Digite o produto que deseja cadastrar\n");
        String tipo = lei.nextLine();

        System.out.println("Digite a cor produto");
        String cor = lei.nextLine();

        System.out.println("Digite o preco do produto");
        String preco = lei.nextLine();

        System.out.println("Digite o tamanho do produto");
        String tamanho = lei.nextLine();

        System.out.println("Digite o material do produto");
        String material = lei.nextLine();

        System.out.println("Digite o tipo de cintura");
        String cintura = lei.nextLine();

        System.out.println("Digite o tipo de ziper");
        String ziper = lei.nextLine();

        partesBaixos.add(new ParteBaixo(tipo, cor, preco, tamanho, material, cintura, ziper));

    } else {

        System.out.println("nao valido, retornando ao menu");
    }
}

    // função responsável por excluir os produtos cadastrados no ArrayList
    public void excluirProduto(int realIndex, int excluir) {
        if (excluir == 1) {
            if (realIndex >= 0 && realIndex < partesCimas.size()) {
                ParteCima b = partesCimas.get(realIndex);

                System.out.println("\nO item escolhido foi: " + b.mostra());
                System.out.println("\nTem certeza que deseja excluir esse produto?");
                System.out.println("Digite 1 para confirmar:");
                int confirmacao = lei.nextInt();
                if (confirmacao == 1) {
                    partesCimas.remove(b); // Remove o objeto diretamente
                    System.out.println("Produto excluído com sucesso!");
                } else {
                    System.out.println("Exclusão cancelada. Retornando ao menu.");
                }
            }
        } else if (excluir == 2) {
            if (realIndex >= 0 && realIndex < partesBaixos.size()) {
                ParteBaixo b = partesBaixos.get(realIndex);

                System.out.println("\nO item escolhido foi: " + b.mostra());
                System.out.println("\nTem certeza que deseja excluir esse produto?");
                System.out.println("Digite 1 para confirmar:");
                int confirmacao = lei.nextInt();

                if (confirmacao == 1) {
                    partesBaixos.remove(b); // Remove o objeto diretamente
                    System.out.println("Produto excluído com sucesso!");
                } else {
                    System.out.println("Exclusão cancelada. Retornando ao menu.");
                }
            }
        } else {
            System.out.println("Escolha inválida! Retornando ao menu principal.");
        }
    }
    // função responsável por listar os produtos cadastrados no sistema, separando em partes de cima e de baixo

    public void listarProduto() {
        System.out.println("Tipo | Cor | Preço");
        int i = 1;
        int d = 1;
        System.out.println("Partes de cima");
        for (ParteCima produto : partesCimas) {
            System.out.println(i + ") " + produto.contagem());
            i++;
        }
        System.out.println("\nPartes de baixo");
        for (ParteBaixo produto : partesBaixos) {
            System.out.println(d + ") " + produto.contagem());
            d++;
        }
        proximaEscolha();
    }

        // função que busca dentro do ArrayList o objeto desejado pelo usuário através do forEach
    public void procurarProduto(String nome) {

    int quantidade = 0;

    for (ParteBaixo produto : partesBaixos) {

        if (produto.getCodigo().equalsIgnoreCase(nome)
                || produto.getCor().equalsIgnoreCase(nome)
                || produto.getpreco().equalsIgnoreCase(nome)
                || produto.getTamanho().equalsIgnoreCase(nome)
                || produto.getMaterial().equalsIgnoreCase(nome)) {

            quantidade++;
            System.out.println(produto.mostra());
        }
    }

    for (ParteCima produto : partesCimas) {

        if (produto.getCodigo().equalsIgnoreCase(nome)
                || produto.getCor().equalsIgnoreCase(nome)
                || produto.getpreco().equalsIgnoreCase(nome)
                || produto.getTamanho().equalsIgnoreCase(nome)
                || produto.getMaterial().equalsIgnoreCase(nome)) {

            quantidade++;
            System.out.println(produto.mostra());
        }
    }

    if (quantidade == 0) {

        System.out.println("Produto não encontrado!");
        System.out.println("Deseja retornar ao menu ou procurar outro item?");
        System.out.println("1) Para procurar");
        System.out.println("2) Para retornar ao menu");

        int nome2 = lei.nextInt();

        if (nome2 == 1) {
            System.out.println("Digite o item que deseja procurar:");
            String nome3 = lei.next();

            procurarProduto(nome3);
        }

    } else {

        // só chama o menu de alteração depois de terminar as buscas
        proximaEscolha();
    }
}

    // função que exibe todos os atributos dentro do vetor do ArrayList, seprando as partes de cima e de baixo
    public void vizualizarProduto(int index) {
        int realIndex = index - 1; // ajusta o índice
        if (Roupa == 1) {
            System.out.println("Tipo | Cor | Preço | Tamanho | Material | Gola | Manga");
            if (realIndex >= 0 && realIndex < partesCimas.size()) {
                ParteCima produto = partesCimas.get(realIndex);
                System.out.println(produto.mostra());
            } else {
                System.out.println("Índice inválido!");
            }
        }
        if (Roupa == 2) {
            System.out.println("Tipo | Cor | Preço | Tamanho | Material | Cintura | Ziper");
            if (realIndex >= 0 && realIndex < partesBaixos.size()) {
                ParteBaixo produto = partesBaixos.get(realIndex);
                System.out.println(produto.mostra());
            } else {
                System.out.println("Índice inválido!");
            }
        }

    }

    // função que edita um produto dentro do Array
    public void editarProduto(int index) {
        int realIndex = index - 1;

        System.out.println("\nO item escolhido foi:");
        vizualizarProduto(index);
        System.out.println("\nO que deseja alterar do item?");
        System.out.println("1) para tipo");
        System.out.println("2) para cor");
        System.out.println("3) para preco");
        System.out.println("4) para tamanho ");
        System.out.println("5) para material ");
        if (Roupa == 1) {
            System.out.println("6) para gola ");
            System.out.println("7) para manga ");
        }
        if (Roupa == 2) {
            System.out.println("6) para cintura ");
            System.out.println("7) para ziper ");
        }
        int escolha2 = lei.nextInt();
        if (Roupa == 1) {
            if (escolha2 == 1) {
                System.out.println("Digite o novo tipo:");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setCodigo(alteraçao);
            }
            if (escolha2 == 2) {
                System.out.println("Digite a nova cor");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setCor(alteraçao);
            }
            if (escolha2 == 3) {
                System.out.println("Digite o novo preço ");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setpreco(alteraçao);
            }
            if (escolha2 == 4) {
                System.out.println("Digite o novo tamanho ");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setTamanho(alteraçao);
            }
            if (escolha2 == 5) {
                System.out.println("Digite o novo tipo de material ");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setMaterial(alteraçao);
            }
            if (escolha2 == 6) {
                System.out.println("Digite o novo tipo de gola ");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setGola(alteraçao);

            }
            if (escolha2 == 7) {
                System.out.println("Digite o novo tipo de manga ");
                String alteraçao = lei.next();
                ParteCima p = partesCimas.get(realIndex);
                p.setManga(alteraçao);
            }
        }
        if (Roupa == 2) {
            if (escolha2 == 1) {
                System.out.println("Digite o novo tipo:");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setCodigo(alteraçao);
            }
            if (escolha2 == 2) {
                System.out.println("Digite a nova cor");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setCor(alteraçao);
            }
            if (escolha2 == 3) {
                System.out.println("Digite o novo preço ");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setpreco(alteraçao);
            }
            if (escolha2 == 4) {
                System.out.println("Digite o novo tamanho ");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setTamanho(alteraçao);
            }
            if (escolha2 == 5) {
                System.out.println("Digite o novo tipo de material ");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setMaterial(alteraçao);
            }
            if (escolha2 == 6) {
                System.out.println("Digite o novo tipo de cintura ");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setCintura(alteraçao);
            }
            if (escolha2 == 7) {
                System.out.println("Digite o novo tipo de ziper ");
                String alteraçao = lei.next();
                ParteBaixo p = partesBaixos.get(realIndex);
                p.setZiper(alteraçao);
            }
        }
    }

    // função que mostra ao usuário outras opções que podem ser realizadas após a listagem
    public void proximaEscolha() {
        System.out.println("\nDeseja fazer alguma alteração?\n");
        System.out.println("1) Para excluir um produto");
        System.out.println("2) Para vizualizar os atributos de um produto");
        System.out.println("3) Para editar um produto");
        System.out.println("4) Para retornar ao menu ");
        int escolha = lei.nextInt();

        if (escolha == 1) {
            int excluir = TipoDeroupa();

            System.out.println("Digite o número do produto que deseja excluir:");
            int index = lei.nextInt();
            int realIndex = index - 1; // ajusta o índice

            // chama o método passando o tipo e o índice
            excluirProduto(realIndex, excluir);
        }
        if (escolha == 2) {
            TipoDeroupa();
            System.out.println("Digite o numero do produto que deseja vizualizar:");
            int vizualizar = lei.nextInt();
            vizualizarProduto(vizualizar);
            System.out.println("RETORNANDO AO MENU PRINCIPAL");
        }
        if (escolha == 3) {
            TipoDeroupa();
            System.out.println("Digite o numero do item que deseja editar:");
            int itemParaEditar = lei.nextInt();

            // passa o número escolhido como parâmetro!
            editarProduto(itemParaEditar);
        }
    }

    // função para especificar o tipo de roupa que o usuário deseja
    public int TipoDeroupa() {
        System.out.println("Deseja selecionar ");
        System.out.println("1) uma parte de cima");
        System.out.println("2) uma parte de baixo ");
        Roupa = lei.nextInt();
        return Roupa;
    }

}