package dominio; // Remova ou ajuste se a sua Main ficar em outro pacote (ex: package app;)

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LocalDate dataValida = LocalDate.of(1995, 8, 20);
        Endereco enderecoValido = new Endereco(
                "Av. Assis Brasil",
                "1500",
                "Apto 302",
                "Sarandi",
                "Porto Alegre",
                "RS",
                "91120000"
        );

        System.out.println("=== 1. TESTE DE CASO VÁLIDO ===");
        try {
            Pessoa pessoa = new Pessoa("Carlos Eduardo", "12345678901", dataValida, enderecoValido);
            System.out.println(pessoa);
        } catch (IllegalArgumentException e) {
            System.out.println("FALHA INESPERADA: " + e.getMessage());
        }

        System.out.println("\n=== 2. TESTES DE CASOS INVÁLIDOS - ENDEREÇO ===");

        testar("Logradouro nulo", () ->
                new Endereco(null, "100", "", "Centro", "Porto Alegre", "RS", "90010000"));

        testar("Logradouro em branco", () ->
                new Endereco("   ", "100", "", "Centro", "Porto Alegre", "RS", "90010000"));

        testar("Bairro nulo", () ->
                new Endereco("Rua da Praia", "100", "", null, "Porto Alegre", "RS", "90010000"));

        testar("Cidade vazia", () ->
                new Endereco("Rua da Praia", "100", "", "Centro", "", "RS", "90010000"));

        testar("Estado nulo", () ->
                new Endereco("Rua da Praia", "100", "", "Centro", "Porto Alegre", null, "90010000"));

        testar("CEP nulo", () ->
                new Endereco("Rua da Praia", "100", "", "Centro", "Porto Alegre", "RS", null));

        testar("CEP com menos de 8 dígitos", () ->
                new Endereco("Rua da Praia", "100", "", "Centro", "Porto Alegre", "RS", "90010-00"));

        testar("CEP com mais de 8 dígitos", () ->
                new Endereco("Rua da Praia", "100", "", "Centro", "Porto Alegre", "RS", "900100001"));

        System.out.println("\n=== 3. TESTES DE CASOS INVÁLIDOS - PESSOA ===");

        testar("Nome nulo", () ->
                new Pessoa(null, "12345678901", dataValida, enderecoValido));

        testar("Nome em branco", () ->
                new Pessoa("   ", "12345678901", dataValida, enderecoValido));

        testar("CPF nulo", () ->
                new Pessoa("Carlos Eduardo", null, dataValida, enderecoValido));

        testar("CPF com menos de 11 dígitos", () ->
                new Pessoa("Carlos Eduardo", "123.456.789-0", dataValida, enderecoValido));

        testar("CPF com mais de 11 dígitos", () ->
                new Pessoa("Carlos Eduardo", "123456789012", dataValida, enderecoValido));

        testar("CPF com letras", () ->
                new Pessoa("Carlos Eduardo", "1234567890A", dataValida, enderecoValido));

        testar("Data de nascimento igual a hoje", () ->
                new Pessoa("Carlos Eduardo", "12345678901", LocalDate.now(), enderecoValido));

        testar("Data de nascimento futura", () ->
                new Pessoa("Carlos Eduardo", "12345678901", LocalDate.now().plusDays(1), enderecoValido));

        testar("Data de nascimento nula", () ->
                new Pessoa("Carlos Eduardo", "12345678901", null, enderecoValido));

        testar("Endereço nulo", () ->
                new Pessoa("Carlos Eduardo", "12345678901", dataValida, null));

        System.out.println("\n=== 4. TESTE DE SETTERS APÓS CRIAÇÃO ===");
        Pessoa pessoaParaEditar = new Pessoa("Ana Paula", "98765432100", dataValida, enderecoValido);

        testar("Alterar CPF para inválido via setter", () ->
                pessoaParaEditar.setCpf("111"));

        testar("Alterar CEP para inválido via setter", () ->
                pessoaParaEditar.getEndereco().setCep("123"));
    }

    // Método auxiliar para evitar repetir try-catch 20 vezes
    private static void testar(String cenario, Runnable acao) {
        try {
            acao.run();
            System.out.println("[FALHA] " + cenario + " -> Não lançou exceção!");
        } catch (IllegalArgumentException e) {
            System.out.println("[OK]    " + cenario + " -> " + e.getMessage());
        }
    }
}
