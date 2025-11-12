package Cadastros;

public class PessoaFisica extends Cliente {
    private String cpf;

    public PessoaFisica(String nome, String endereco, String email, String cpf, String placa) {
        super(nome, endereco, email,cpf, placa);
        this.cpf = cpf;
    }

    public void exibirInfo() {
        System.out.println("=== Pessoa Física ===");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Endereço: " + endereco);
        System.out.println("Email: " + email);
    }
}