package dominio;

public class Endereco {
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    public Endereco(String logradouro,
                    String numero,
                    String complemento,
                    String bairro,
                    String cidade,
                    String estado,
                    String cep) {

        setLogradouro(logradouro);
        this.numero = numero;
        this.complemento = complemento;
        setBairro(bairro);
        setCidade(cidade);
        setEstado(estado);
        setCep(cep);
    }

    @Override
    public String toString() {
        return "=== ENDEREÇO ===" + "\n" +
                "Logradouro: " + getLogradouro() + "\n" +
                "Número: " + getNumero() + "\n" +
                "Complemento: " + getComplemento() + "\n" +
                "Bairro: " + getBairro() + "\n" +
                "Cidade: " + getCidade() + "\n" +
                "Estado: " + getEstado() + "\n" +
                "CEP: " + getCep();
    }

    public void validarCamposObrigatorios(String descricao, String mensagemErro) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException(mensagemErro);
        }
    }

    public String validarCEP(String valor, String mensagemErro) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensagemErro);
        }

        // Aceita 8 dígitos seguidos OU 5 dígitos + traço + 3 dígitos
        if (!valor.matches("\\d{8}|\\d{5}-\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido. Use o formato 00000000 ou 00000-000.");
        }

        String cepLimpo = valor.replace("-", "");
        return cepLimpo.replaceAll("(\\d{5})(\\d{3})", "$1-$2");
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        validarCamposObrigatorios(logradouro, "O logradouro não pode ser nulo ou estar vazio.");
        this.logradouro = logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        validarCamposObrigatorios(bairro, "O bairro não pode ser nulo ou estar vazio.");
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        validarCamposObrigatorios(cidade, "A cidade não pode ser nula ou estar vazia");
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        validarCamposObrigatorios(estado, "O estado não pode ser nulo ou estar vazio.");
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = validarCEP(cep, "O cep não pode ser nulo ou estar vazio.");
    }
}
