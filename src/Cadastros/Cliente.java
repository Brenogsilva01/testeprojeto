package Cadastros;

public abstract class Cliente {
    protected String nome;
    protected String endereco;
    protected String email;
    protected String placa;

    public Cliente(String nome, String endereco, String email, String placa) {
        this.nome = nome;
        this.endereco = endereco;
        this.email = email;
        this.placa = placa;
    }

    public abstract void exibirInfo();
}
