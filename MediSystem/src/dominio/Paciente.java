package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente extends Pessoa{
    private String numeroProntuario;
    private List<Consulta_OBS_PRECISA_TERMINAR> historicoConsulta;

    public Paciente(String nome,
                    String cpf,
                    LocalDate dataNascimento,
                    Endereco endereco,
                    String numeroProntuario,
                    List<Consulta_OBS_PRECISA_TERMINAR> historicoConsulta) {

        super(nome, cpf, dataNascimento, endereco);
        this.numeroProntuario = validarNaoNulo(numeroProntuario, "O número do prontuário não pode ser nulo.");
        this.historicoConsulta = new ArrayList<>();
    }

    public void adicionarConsultaAoHistorico(Consulta_OBS_PRECISA_TERMINAR consulta){
        this.historicoConsulta.add(consulta);
    }

    public void exibindoHistorio(){
        for (Consulta_OBS_PRECISA_TERMINAR consulta : this.historicoConsulta){
            System.out.println(consulta);
        }
    }

    private <T> T validarNaoNulo(T valor, String mensagemErro) {
        if (valor == null) {
            throw new IllegalArgumentException(mensagemErro);
        }
        return valor;
    }


    public String getNumeroProntuario() {
        return numeroProntuario;
    }

    public void setNumeroProntuario(String numeroProntuario) {
        this.numeroProntuario = numeroProntuario;
    }

    public List<Consulta_OBS_PRECISA_TERMINAR> getHistoricoConsulta() {
        return List.copyOf(this.historicoConsulta);
    }
}
