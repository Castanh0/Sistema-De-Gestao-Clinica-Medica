package dominio;

import enums.FormaPagamento;

import java.time.Duration;
import java.time.Instant;

public class Pagamento {
    private String codigo;
    private Consulta consulta;
    private double valor;
    private FormaPagamento formaPagamento;
    private Instant dataPagamento;
    private boolean pago;

    public Pagamento(String codigo,
                     Consulta consulta,
                     double valor,
                     FormaPagamento formaPagamento) {

        if (consulta == null){
            throw new IllegalArgumentException("Um pagamento precisa estar associado a uma consulta válida.");
        }
        if (valor < 0){
            throw new IllegalArgumentException("O valor não pode ser menor que zero.");
        }
        if (formaPagamento == null){
            throw new IllegalArgumentException("A forma de pagamento não pode ser nula.");
        }

        this.codigo = codigo;
        this.consulta = consulta;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.dataPagamento = null;
        this.pago = false;

    }

    public void realizarPagamento(){
        if (this.pago){
            throw new IllegalArgumentException("Pagamento já foi realizado.");
        }
        this.dataPagamento = Instant.now();
        this.pago = true;
    }

    public String tempoDesdePagamento(){
        if (!this.pago){
            throw new IllegalArgumentException("Pagamento ainda não foi realizado.");
        }
        Duration calculandoDiferenca = Duration.between(this.dataPagamento, Instant.now());
        long dia = calculandoDiferenca.toDays();
        long horas = calculandoDiferenca.toHours() % 24;
        long minutos = calculandoDiferenca.toMinutes() % 60;

        return String.format("Pagamento realizado há %d dia(s), %d hora(s) e %d minuto(s).", dia, horas, minutos);
    }

    public double valorTaxaPagamento(){
        return this.valor + (this.valor * this.formaPagamento.getTaxa());
    }

    public boolean isPagamentoAntigo(){
        if (!this.pago) {
            return false;
        }
        Duration calculandoData = Duration.between(this.dataPagamento, Instant.now());
        return calculandoData.toDays() > 30;
    }

    // ------- GETTERS E SETTERS -------

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Instant getDataPagamento() {
        return dataPagamento;
    }

    public boolean isPago() {
        return pago;
    }
}
