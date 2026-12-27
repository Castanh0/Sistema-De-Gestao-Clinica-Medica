package dominio;

import enums.StatusConsulta;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public class Consulta {
    private String codigo;
    private Paciente paciente;
    private Medico medico;
    private LocalDate dataConsulta;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    private StatusConsulta status;
    private double valor;

    public Consulta(String codigo,
                    Paciente paciente,
                    Medico medico,
                    LocalDate dataConsulta,
                    LocalTime horarioInicio,
                    LocalTime horarioFim,
                    StatusConsulta status,
                    double valor) {

        setCodigo(codigo);
        setPaciente(paciente);
        setMedico(medico);
        setDataConsulta(dataConsulta);
        setHorarioInicio(horarioInicio);
        setHorarioFim(horarioFim);
        setStatus(status);
        setValor(valor);

        // Registra a consulta nas listas do médico e do paciente
        // Somente após toda a consulta ser validada e montada
        this.medico.adicionarConsulta(this);
        this.paciente.adicionarConsultaAoHistorico(this);
    }

    public void cancelar() {
        if (this.status == StatusConsulta.REALIZADA) {
            throw new IllegalStateException("Não é possível cancelar uma consulta já concluída.");
        }
        if (this.status == StatusConsulta.CANCELADA) {
            throw new IllegalStateException("A consulta já está cancelada.");
        }
        this.status = StatusConsulta.CANCELADA;
    }

    public void finalizar() {
        if (this.status == StatusConsulta.CANCELADA) {
            throw new IllegalStateException("Não é possível finalizar uma consulta cancelada.");
        }
        if (this.status == StatusConsulta.REALIZADA) {
            throw new IllegalStateException("A consulta já foi finalizada.");
        }
        this.status = StatusConsulta.REALIZADA;
    }

    public long calcularDuracao() {
        Duration duracaoConsulta = Duration.between(this.horarioInicio, this.horarioFim);
        return duracaoConsulta.toMinutes();
    }

    public boolean verificarSeJaComecou() {
        LocalDateTime inicioConsulta = LocalDateTime.of(this.dataConsulta, this.horarioInicio);
        return !LocalDateTime.now().isBefore(inicioConsulta);
    }

    public boolean verificarSeEstaAtrasada() {
        if (this.status == StatusConsulta.REALIZADA || this.status == StatusConsulta.CANCELADA) {
            return false;
        }
        LocalDateTime inicioConsulta = LocalDateTime.of(this.dataConsulta, this.horarioInicio);
        return ChronoUnit.MINUTES.between(inicioConsulta, LocalDateTime.now()) > 0;
    }

    public long calcularDiasAteConsulta() {
        LocalDate hoje = LocalDate.now();
        if (this.dataConsulta.isBefore(hoje)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(hoje, this.dataConsulta);
    }

    public LocalDate proximaSegundaFeira() {
        return this.dataConsulta.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
    }

    public LocalDate calcularDataRetorno(int diasParaRetorno) {
        if (diasParaRetorno <= 0) {
            throw new IllegalArgumentException("A quantidade de dias para retorno deve ser maior que zero.");
        }
        return this.dataConsulta.plus(Period.ofDays(diasParaRetorno));
    }



    private void validacaoNumerosInfinitos(double valor, String mensagemErro) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(mensagemErro);
        }
    }

    private void validarDataEHorarioNoFuturo(LocalDate data, LocalTime inicio) {
        if (data != null && inicio != null) {
            LocalDateTime dataHoraInicio = LocalDateTime.of(data, inicio);
            if (dataHoraInicio.isBefore(LocalDateTime.now())) {
                throw new IllegalArgumentException("Não é possível agendar uma consulta no passado.");
            }
        }
    }



    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("O código da consulta é obrigatório.");
        }
        this.codigo = codigo;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("A consulta precisa ter um paciente.");
        }
        if (this.paciente != null && !this.paciente.equals(paciente)) {
            throw new IllegalStateException("Não é permitido alterar o paciente de uma consulta já associada.");
        }
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        if (medico == null) {
            throw new IllegalArgumentException("A consulta precisa ter um médico para atender.");
        }
        if (this.medico != null && !this.medico.equals(medico)) {
            throw new IllegalStateException("Não é permitido alterar o médico de uma consulta já associada.");
        }
        this.medico = medico;
    }

    public LocalDate getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDate dataConsulta) {
        if (dataConsulta == null || dataConsulta.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data da consulta não pode ser anterior à data atual.");
        }
        validarDataEHorarioNoFuturo(dataConsulta, this.horarioInicio);
        this.dataConsulta = dataConsulta;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        if (horarioInicio == null) {
            throw new IllegalArgumentException("O horário de início não foi definido ainda.");
        }
        if (this.horarioFim != null && !this.horarioFim.isAfter(horarioInicio)) {
            throw new IllegalArgumentException("O horário inicial precisa ser anterior ao horário final.");
        }
        validarDataEHorarioNoFuturo(this.dataConsulta, horarioInicio);
        this.horarioInicio = horarioInicio;
    }

    public LocalTime getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(LocalTime horarioFim) {
        if (horarioFim == null) {
            throw new IllegalArgumentException("O horário final não foi definido ainda.");
        }
        if (this.horarioInicio != null && !horarioFim.isAfter(this.horarioInicio)) {
            throw new IllegalArgumentException("O horário final precisa ser posterior ao horário inicial.");
        }
        this.horarioFim = horarioFim;
    }

    public StatusConsulta getStatus() {
        return status;
    }

    public void setStatus(StatusConsulta status) {
        if (status == null) {
            throw new IllegalArgumentException("O status da consulta é obrigatório.");
        }
        if (this.status == StatusConsulta.CANCELADA || this.status == StatusConsulta.REALIZADA) {
            if (this.status != status) {
                throw new IllegalStateException(
                        "Não é possível alterar o status de uma consulta já " + this.status + "."
                );
            }
        }
        this.status = status;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        validacaoNumerosInfinitos(valor, "O valor da consulta deve ser um número finito e não negativo.");
        this.valor = valor;
    }
}
