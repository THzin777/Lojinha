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
public class Produto {

    protected String nome;
    protected double preco;
    protected int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void vender(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
            System.out.println("Venda realizada com sucesso.");
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    public void reporEstoque(int quantidade) {
        estoque += quantidade;
        System.out.println("Estoque atualizado.");
    }

    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque);
    }

}