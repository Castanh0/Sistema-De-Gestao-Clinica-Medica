package enums;

public enum Especialidade {
    CARDIOLOGIA("Cardiologista"),
    DERMATOLOGIA("Dermatologista"),
    ORTOPEDISTA("Ortopedista"),
    PEDIATRA("Pediatra"),
    NEUROLOGIA("Neurologista"),
    CLINICO_GERAL("Clínico Geral");

    // atributo
    // todos os enums são private final
    private final String descricao;
    // construtor
    Especialidade(String descricao){
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
