package enums;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum FormaPagamento {
    PIX("PIX", BigDecimal.ZERO),
    DINHEIRO("DINHEIRO", BigDecimal.ZERO),
    CARTAO_CREDITO("CARTÃO DE CRÉDITO", new BigDecimal("0.015")),
    CARTAO_DEBITO("CARTÃO DE DÉBITO", new BigDecimal(("0.035")));

    private final String descricao;
    private final BigDecimal taxa;

    FormaPagamento(String descricao, BigDecimal taxa){
        this.descricao = descricao;
        this.taxa = taxa;
    }

    public BigDecimal calcularValorFinal(BigDecimal valorBase){
        if (valorBase == null
                || valorBase.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("O valor base deve ser maior ou igual a zero.");
        }

        BigDecimal valorTaxa = valorBase.multiply(this.taxa);

        // setScale: define quantas casas decimais o numero vai ter
        return valorBase.add(valorTaxa).setScale(2, RoundingMode.HALF_UP);
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getTaxa() {
        return taxa;
    }
}
