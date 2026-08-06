package produto;

public class Produto {

    protected String nome;
    protected double preco;
    protected int estoque;
    protected Fornecedor fornecedor;

    public Produto(String nome, double preco, int estoque, Fornecedor fornecedor) {

        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.fornecedor = fornecedor;

    }

    public void vender(double pagamento) {

        if (estoque <= 0) {

            System.out.println("Estoque insuficiente.");
            return;

        }

        if (pagamento >= preco) {

            estoque--;
            System.out.println("Venda realizada com sucesso.");

        } else {

            System.out.println("Pagamento insuficiente.");

        }

    }

    public void vender(double pagamento, double desconto) {

        if (estoque <= 0) {

            System.out.println("Estoque insuficiente.");
            return;

        }

        double valorFinal = preco - desconto;

        if (pagamento >= valorFinal) {

            estoque--;
            System.out.println("Venda realizada com desconto.");

        } else {

            System.out.println("Pagamento insuficiente.");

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

        fornecedor.apresentar();

    }

}