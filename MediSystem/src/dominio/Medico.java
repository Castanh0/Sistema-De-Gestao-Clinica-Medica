
package dominio;

import enums.Especialidade;
import enums.StatusConsulta;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Medico extends Pessoa {

    private String crm;
    private Especialidade especialidade;
    private double valorConsulta;
    private List<Consulta> consultas;

    public Medico(String nome,
                  String cpf,
                  LocalDate dataNascimento,
                  Endereco endereco,
                  String crm,
                  Especialidade especialidade,
                  double valorConsulta) {

        super(nome, cpf, dataNascimento, endereco);

        setCrm(crm);
        setEspecialidade(especialidade);
        setValorConsulta(valorConsulta);

        this.consultas = new ArrayList<>();
    }

    public void adicionarConsulta(Consulta consulta) {
        if (consulta == null) {
            throw new IllegalArgumentException(
                    "A consulta não pode ser nula."
            );
        }

        if (!this.equals(consulta.getMedico())){
            throw new IllegalArgumentException("A consulta não pertence a este médico.");
        }

        if (!verificarDisponibilidade(
                consulta.getDataConsulta(),
                consulta.getHorarioInicio(),
                consulta.getHorarioFim())) {

            throw new IllegalArgumentException(
                    "O médico já possui uma consulta nesse horário."
            );
        }

        this.consultas.add(consulta);
    }

    public boolean verificarDisponibilidade(
            LocalDate data,
            LocalTime horarioInicio,
            LocalTime horarioFim) {

        if (data == null || horarioInicio == null || horarioFim == null) {
            throw new IllegalArgumentException(
                    "A data e os horários são obrigatórios."
            );
        }

        if (!horarioFim.isAfter(horarioInicio)) {
            throw new IllegalArgumentException(
                    "O horário final deve ser posterior ao inicial."
            );
        }

        for (Consulta consulta : this.consultas) {

            if (consulta.getStatus() == null) {
                continue;
            }

            if (consulta.getStatus() == StatusConsulta.CANCELADA) {
                continue;
            }

            boolean mesmaData = consulta.getDataConsulta().equals(data);

            boolean horarioSobreposto =
                    horarioInicio.isBefore(consulta.getHorarioFim()) &&
                            horarioFim.isAfter(consulta.getHorarioInicio());

            if (mesmaData && horarioSobreposto) {
                return false;
            }
        }

        return true;
    }

    public void setCrm(String crm) {

        if (crm == null || crm.isBlank()) {
            throw new IllegalArgumentException(
                    "O CRM não pode ser nulo ou vazio."
            );
        }

        this.crm = crm;
    }

    public void setEspecialidade(Especialidade especialidade) {

        if (especialidade == null) {
            throw new IllegalArgumentException(
                    "A especialidade não pode ser nula."
            );
        }

        this.especialidade = especialidade;
    }

    public void setValorConsulta(double valorConsulta) {

        if (valorConsulta < 0 || !Double.isFinite(valorConsulta)) {
            throw new IllegalArgumentException(
                    "O valor da consulta deve ser válido e não negativo."
            );
        }

        this.valorConsulta = valorConsulta;
    }
    public String getCrm() {
        return crm;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public double getValorConsulta() {
        return valorConsulta;
    }

    public List<Consulta> getConsultas() {
        return List.copyOf(consultas);
    }

    @Override
    public String toString() {
        return "=== INFORMAÇÕES DO MÉDICO ===\n" +
                "Nome: " + getNome() + "\n" +
                "CRM: " + crm + "\n" +
                "Especialidade: " + especialidade + "\n" +
                "Valor da consulta: R$ " + valorConsulta;
    }
}
