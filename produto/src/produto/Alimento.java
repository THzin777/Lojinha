package produto;

public class Alimento extends Produto {

    private String validade;

    public Alimento(String nome,
            double preco,
            int estoque,
            String validade,
            Fornecedor fornecedor) {

        super(nome, preco, estoque, fornecedor);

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