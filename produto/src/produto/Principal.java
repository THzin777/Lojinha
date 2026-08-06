package produto;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        System.out.println("===== LOJINHA =====");
        System.out.println("1 - Alimento");
        System.out.println("2 - Eletrônico");
        System.out.println("3 - Smartphone");

        int tipo = ler.nextInt();
        ler.nextLine();

        System.out.print("Nome do fornecedor: ");
        String nomeFornecedor = ler.nextLine();

        System.out.print("Telefone: ");
        String telefone = ler.nextLine();

        System.out.print("CNPJ: ");
        String cnpj = ler.nextLine();

        Fornecedor fornecedor = new Fornecedor(nomeFornecedor, telefone, cnpj);

        Produto produto;

        System.out.print("Nome do produto: ");
        String nome = ler.nextLine();

        System.out.print("Preço: ");
        double preco = ler.nextDouble();

        System.out.print("Estoque: ");
        int estoque = ler.nextInt();
        ler.nextLine();

        if (tipo == 1) {

            System.out.print("Validade: ");
            String validade = ler.nextLine();

            produto = new Alimento(nome, preco, estoque, validade, fornecedor);

        } else if (tipo == 2) {

            System.out.print("Garantia (meses): ");
            int garantia = ler.nextInt();

            produto = new Eletronico(nome, preco, estoque, garantia, fornecedor);

        } else {

            System.out.print("Garantia (meses): ");
            int garantia = ler.nextInt();
            ler.nextLine();

            System.out.print("Marca: ");
            String marca = ler.nextLine();

            System.out.print("Tamanho da tela: ");
            double tela = ler.nextDouble();

            produto = new Smartphone(nome, preco, estoque, garantia, fornecedor, marca, tela);

        }

        int opcao;

        do {

            System.out.println();
            System.out.println("1 - Apresentar produto");
            System.out.println("2 - Vender produto");
            System.out.println("3 - Repor estoque");
            System.out.println("4 - Verificar validade");
            System.out.println("5 - Calcular garantia");
            System.out.println("6 - Encerrar");

            opcao = ler.nextInt();

            switch (opcao) {

                case 1:

                    produto.apresentar();

                    break;

                case 2:

                    System.out.println("1 - Venda normal");
                    System.out.println("2 - Venda com desconto");

                    int escolha = ler.nextInt();

                    if (escolha == 1) {

                        System.out.print("Valor pago: ");
                        double pagamento = ler.nextDouble();

                        produto.vender(pagamento);

                    } else {

                        System.out.print("Valor pago: ");
                        double pagamento = ler.nextDouble();

                        System.out.print("Desconto: ");
                        double desconto = ler.nextDouble();

                        produto.vender(pagamento, desconto);

                    }

                    break;

                case 3:

                    System.out.print("Quantidade: ");
                    int quantidade = ler.nextInt();

                    produto.reporEstoque(quantidade);

                    break;

                case 4:

                    if (produto instanceof Alimento) {

                        ((Alimento) produto).verificarValidade();

                    } else {

                        System.out.println("Opção válida apenas para alimentos.");

                    }

                    break;

                case 5:

                    if (produto instanceof Eletronico) {

                        System.out.print("Meses desde a compra: ");
                        int meses = ler.nextInt();

                        ((Eletronico) produto).calcularGarantiaRestante(meses);

                    } else {

                        System.out.println("Opção válida apenas para eletrônicos.");

                    }

                    break;

                case 6:

                    System.out.println("Programa encerrado.");

                    break;

                default:

                    System.out.println("Opção inválida.");

            }

        } while (opcao != 6);

    }

}