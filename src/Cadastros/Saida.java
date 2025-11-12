package Cadastros;

public class Saida {
    public static void main(String[] args) {
        // Criando clientes
        PessoaFisica pf = new PessoaFisica("Breno", "Rua A, 123", "breno@gmail.com", "123.456.789-11","ABCD154");
        PessoaJuridica pj = new PessoaJuridica("Kanjiko", "Rua B, 145", "kdb@gmail.com", "234.567.891-11","ASGD1582");

        // Criando funcionários
        Funcionario f1 = new Funcionario("Breno", "123.456.789-11", "Rua A, 123", 3500.0);
        Funcionario f2 = new Funcionario("Breno", "111.222.333-44", "Av. D, 101", 4200.0);


        // Exibindo dados
        pf.exibirInfo();
        System.out.println();
        pj.exibirInfo();
        System.out.println();
        f1.exibirInfo();
        System.out.println();
        f2.exibirInfo();

        //Saida do Validador de Placa
        System.out.println(ValidadorPlaca.isValid("ABC1234"));

    }
}
