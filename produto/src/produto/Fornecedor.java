package produto;

public class Fornecedor {

    private String nome;
    private String telefone;
    private String cnpj;

    public Fornecedor(String nome, String telefone, String cnpj) {

        this.nome = nome;
        this.telefone = telefone;
        this.cnpj = cnpj;

    }

    public void apresentar() {

        System.out.println("Fornecedor: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("CNPJ: " + cnpj);

    }

}