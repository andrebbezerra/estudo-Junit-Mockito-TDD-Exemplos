package org.example;

public class CalculadoraDesconto {
    private static final double LIMITE_FAIXA_1 = 100.0;
    private static final double LIMITE_FAIXA_2 = 500.0;

    private static final double PERCENTUAL_FAIXA_2 = 0.05;
    private static final double PERCENTUAL_FAIXA_3 = 0.10;

    public double calcularDesconto(double valorCompra) {
        if (valorCompra <= LIMITE_FAIXA_1) {
            return 0.0;
        }

        if (valorCompra <= LIMITE_FAIXA_2) {
            return valorCompra * PERCENTUAL_FAIXA_2;
        }

        return valorCompra * PERCENTUAL_FAIXA_3;
    }
}
