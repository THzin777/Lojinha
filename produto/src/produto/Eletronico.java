package produto;

public class Eletronico extends Produto {

    protected int garantia;

    public Eletronico(String nome, double preco, int estoque, int garantia, Fornecedor fornecedor) {

        super(nome, preco, estoque, fornecedor);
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