/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package produto;

/**
 *
 * @author aluno.saolucas
 */
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        System.out.println("Escolha o produto:");
        System.out.println("1 - Alimento");
        System.out.println("2 - Eletrônico");
        int tipo = ler.nextInt();
        ler.nextLine();

        Produto produto;

        if (tipo == 1) {

            System.out.print("Nome: ");
            String nome = ler.nextLine();

            System.out.print("Preço: ");
            double preco = ler.nextDouble();

            System.out.print("Estoque: ");
            int estoque = ler.nextInt();
            ler.nextLine();

            System.out.print("Validade: ");
            String validade = ler.nextLine();

            produto = new Alimento(nome, preco, estoque, validade);

        } else {

            System.out.print("Nome: ");
            String nome = ler.nextLine();

            System.out.print("Preço: ");
            double preco = ler.nextDouble();

            System.out.print("Estoque: ");
            int estoque = ler.nextInt();

            System.out.print("Garantia (meses): ");
            int garantia = ler.nextInt();

            produto = new Eletronico(nome, preco, estoque, garantia);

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

                    System.out.print("Quantidade: ");
                    int quantidade = ler.nextInt();

                    produto.vender(quantidade);
                    break;

                case 3:

                    System.out.print("Quantidade para repor: ");
                    int repor = ler.nextInt();

                    produto.reporEstoque(repor);
                    break;

                case 4:

                    if (produto instanceof Alimento) {
                        ((Alimento) produto).verificarValidade();
                    } else {
                        System.out.println("Esta opção é apenas para alimentos.");
                    }

                    break;

                case 5:

                    if (produto instanceof Eletronico) {

                        System.out.print("Meses desde a compra: ");
                        int meses = ler.nextInt();

                        ((Eletronico) produto).calcularGarantiaRestante(meses);

                    } else {

                        System.out.println("Esta opção é apenas para eletrônicos.");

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