import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProdutoDAO dao = new ProdutoDAO();
        int opcao;

        do {
            System.out.println("\n=======================================");
            System.out.println("      SISTEMA DE CONTROLE DE PRODUTOS ");
            System.out.println("=======================================");
            System.out.println("1  - Inserir produto");
            System.out.println("2  - Listar produtos");
            System.out.println("3  - Buscar produto por ID");
            System.out.println("4  - Excluir produto");
            System.out.println("5  - Sair");
            System.out.println("=======================================");
            System.out.print(" Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.println("\n Inserindo novo produto:");
                    System.out.print("Digite o ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Digite o nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Digite a quantidade: ");
                    int quantidade = sc.nextInt();

                    System.out.print("Digite o preço: ");
                    double preco = sc.nextDouble();

                    dao.inserir(new Produto(id, nome, quantidade, preco));
                    break;

                case 2:
                    System.out.println("\n Lista de Produtos:");
                    if (dao.listar().isEmpty()) {
                        System.out.println(" Nenhum produto cadastrado.");
                    } else {
                        for (Produto p : dao.listar()) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    System.out.print("\n Digite o ID do produto a buscar: ");
                    int idBusca = sc.nextInt();
                    Produto encontrado = dao.buscarPorId(idBusca);
                    if (encontrado != null) {
                        System.out.println(" Produto encontrado: " + encontrado);
                    } else {
                        System.out.println(" Produto não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("\n🗑 Digite o ID do produto a excluir: ");
                    int idExclusao = sc.nextInt();
                    if (dao.excluir(idExclusao)) {
                        System.out.println(" Produto excluído com sucesso.");
                    } else {
                        System.out.println(" Produto não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("\n Encerrando o sistema... Até logo!");
                    break;

                default:
                    System.out.println("\n⚠ Opção inválida, tente novamente!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
