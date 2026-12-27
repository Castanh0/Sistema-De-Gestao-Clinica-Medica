package dominio;

import java.time.LocalDate;
import java.time.Period;

public class Pessoa {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private Endereco endereco;

    public Pessoa(String nome, String cpf, LocalDate dataNascimento, Endereco endereco) {
        setNome(nome);
        setCpf(cpf);
        setDataNascimento(dataNascimento);
        setEndereco(endereco);
    }

    public int calcularIdade(){
        LocalDate agora = LocalDate.now();
        Period calculandoIdade = Period.between(this.dataNascimento, agora);
        int idade = calculandoIdade.getYears();
        return idade;
    }

    public void validarCampos(String valor, String mensagemErro){
        // isEmpty(): verifica se o tamanho da String é zero
        // isBlank(): retorna true se o String está vazio ou tem espaço em branco
        if (valor == null
                || valor.isBlank()){
            throw new IllegalArgumentException(mensagemErro);
        }
    }

    public String validarCPF(String valor, String mensagemErro){

        if ((valor == null)
                || valor.isBlank()){
            throw new IllegalArgumentException(mensagemErro);
        }

        String cpfLimp = valor.replaceAll("\\D", "");

        if (cpfLimp.length() != 11){
            throw new IllegalArgumentException(mensagemErro);
        }

        if(!isCpfMatematicamenteValido(cpfLimp)){
            throw new IllegalArgumentException("O CPF informado é invalido.");
        }

        return cpfLimp.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }

    private boolean isCpfMatematicamenteValido(String cpf){
        if (cpf.matches("(\\d)\\1{10}")){
            return false;
        }

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++){
                int num = cpf.charAt(i) - '0';
                soma += num * (10 - i);
            }
            int resto = 11 - (soma % 11);
            int primeiroDigito = (resto >= 10) ? 0 : resto;

            soma = 0;
            for (int i = 0; i < 10; i++) {
                int num = cpf.charAt(i) - '0';
                soma += num * (11 - i);
            }
            resto = 11 - (soma % 11);
            int digito2 = (resto >= 10) ? 0 : resto;

            int primeiroDigitoInformado = cpf.charAt(9) - '0';
            int segundoDigitoInformado = cpf.charAt(10) - '0';

            return (primeiroDigito == primeiroDigitoInformado) && (digito2 == segundoDigitoInformado);

        } catch (Exception e) {
            return false;
        }
    }

    public void validarEndereco(Endereco valor, String mensagemErro){
        if (valor == null){
            throw new IllegalArgumentException(mensagemErro);
        }
    }

    public void verificaDataNascimento(LocalDate data, String mensagemErro){
        if (data == null
                || !data.isBefore(LocalDate.now())){
            throw new IllegalArgumentException(mensagemErro);
        }
    }

    @Override
    public String toString() {
        return "=== INFORMAÇÕES DA PESSOA ===" + "\n" +
                "Nome: " + getNome() + "\n" +
                "Cpf: " + getCpf() + "\n" +
                "Data Nascimento: " + getDataNascimento() + "\n" +
                "Idade: " + calcularIdade() + "\n" +
                "Endereço: " + getEndereco();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarCampos(nome, "O nome não pode ser nulo ou vazio.");
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = validarCPF(cpf, "O cpf não pode ser nulo, vazio e tem que ter 11 digitos.");
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        verificaDataNascimento(dataNascimento, "A data de nascimento não pode ser igual " +
                "a data atual ou posterior a data futura.");
        this.dataNascimento = dataNascimento;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        validarEndereco(endereco, "O endereço não pode ser nulo.");
        this.endereco = endereco;
    }
}
