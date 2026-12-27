package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente extends Pessoa{
    private String numeroProntuario;
    private List<Consulta> historicoConsulta;

    public Paciente(String nome,
                    String cpf,
                    LocalDate dataNascimento,
                    Endereco endereco,
                    String numeroProntuario,
                    List<Consulta> historicoConsulta) {

        super(nome, cpf, dataNascimento, endereco);
        setNumeroProntuario(numeroProntuario);
        this.historicoConsulta = new ArrayList<>();
    }

    public void adicionarConsultaAoHistorico(Consulta consulta){
        if (consulta == null){
            throw new IllegalArgumentException("Não é possivel adicionar nenhuma consulta, pois, ela está nula");
        }
        this.historicoConsulta.add(consulta);
    }

    public void exibindoHistorio(){
        for (Consulta consulta : this.historicoConsulta){
            System.out.println(consulta);
        }
    }

    private <T> T validarNaoNulo(T valor, String mensagemErro) {
        if (valor == null) {
            throw new IllegalArgumentException(mensagemErro);
        }
        return valor;
    }

    @Override
    public String toString() {
        return "=== DADOS DO PACIENTE ===" + "\n" +
                "Nome: " + getNome() + "\n" +
                "Cpf: " + getCpf() + "\n" +
                "Data Nascimento: " + getDataNascimento() + "\n" +
                "Endereço: " + getEndereco().toString() + "\n" +
                "Número Prontuário: " + getNumeroProntuario() + "\n" +
                "Historico de Consulta: " + getHistoricoConsulta();
    }

    public String getNumeroProntuario() {
        return numeroProntuario;
    }

    public void setNumeroProntuario(String numeroProntuario) {
        this.numeroProntuario = validarNaoNulo(numeroProntuario, "O número do prontuário não pode ser nulo.");
    }

    public List<Consulta> getHistoricoConsulta() {
        return List.copyOf(this.historicoConsulta);
    }
}
