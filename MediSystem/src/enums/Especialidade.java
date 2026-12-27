package enums;

import com.sun.security.auth.UnixNumericUserPrincipal;

public enum Especialidade {
    CARDIOLOGIA("Cardiologista"),
    DERMATOLOGIA("Dermatologista"),
    ORTOPEDIA("Ortopedista"),
    PEDIATRIA("Pediatra"),
    NEUROLOGIA("Neurologista"),
    CLINICO_GERAL("Clínico Geral");

    // atributo
    // todos os enums são private final
    private final String descricao;
    // construtor
    Especialidade(String descricao){
        this.descricao = descricao;
    }

    public static Especialidade buscarPorDescricao(String descricao){
        if (descricao == null
                || descricao.isBlank()){
            throw new IllegalArgumentException("A descrição da especialidade não pode ser nula ou vazia.");
        }
        for (Especialidade especialidade : Especialidade.values()){
            if (especialidade.getDescricao().equalsIgnoreCase(descricao.trim())){
                return especialidade;
            }
        }
        throw new IllegalArgumentException("Especialidade não encontrada para a descrição: " + descricao);
    }

    public String getDescricao() {
        return descricao;
    }
}
