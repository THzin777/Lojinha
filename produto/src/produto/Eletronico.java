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
public class Eletronico extends Produto {

    private int garantia;

    public Eletronico(String nome, double preco, int estoque, int garantia) {
        super(nome, preco, estoque);
        this.garantia = garantia;
    }

    public void calcularGarantiaRestante(int meses) {

        int restante = garantia - meses;

        if (restante > 0) {
            System.out.println("Garantia restante: " + restante + " meses.");
        } else {
            System.out.println("Produto fora da garantia.");
        }

    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Garantia: " + garantia + " meses");
    }

}