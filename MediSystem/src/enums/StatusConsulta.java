package enums;

public enum StatusConsulta {
    AGENDADA("Agendada"),
    REALIZADA("Realizada"),
    CANCELADA("Cancelada"),
    NAO_COMPARECEU("Não Compareceu");
    // atributo
    private final String descricaoStatus;
    StatusConsulta(String descricaoStatus){
        this.descricaoStatus = descricaoStatus;
    }

    public String getDescricaoStatus() {
        return descricaoStatus;
    }
}
