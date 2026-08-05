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
public class Alimento extends Produto {

    private String validade;

    public Alimento(String nome, double preco, int estoque, String validade) {
        super(nome, preco, estoque);
        this.validade = validade;
    }

    public void verificarValidade() {
        System.out.println("Validade: " + validade);
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Validade: " + validade);
    }

}