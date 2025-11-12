package Cadastros;

public class PessoaJuridica extends Cliente {
    private String cnpj;

    public PessoaJuridica(String nome, String endereco, String email, String cnpj, String placa) {
        super(nome, endereco, email,cnpj, placa);
        this.cnpj = cnpj;
    }

    public void exibirInfo() {
        System.out.println("=== Pessoa Jurídica ===");
        System.out.println("Nome: " + nome);
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Endereço: " + endereco);
        System.out.println("Email: " + email);
    }
}
