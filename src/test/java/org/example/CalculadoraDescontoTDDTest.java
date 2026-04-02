package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraDescontoTDDTest {
    private CalculadoraDesconto calc;

    @BeforeEach
    void setUp() {
        calc = new CalculadoraDesconto();
    }

    @ParameterizedTest(name = "Compra de R$ {0} deve ter R$ {1} de desconto")
    @CsvSource({
            "50.0, 0.0",     // Faixa 1: Sem desconto
            "100.0, 0.0",    // Faixa 1: Limite exato
            "150.0, 7.5",    // Faixa 2: 5% de 150
            "500.0, 25.0",   // Faixa 2: Limite exato
            "1000.0, 100.0"  // Faixa 3: 10% de 1000
    })
    void deveCalcularDescontoCorretamente(double valorCompra, double descontoEsperado) {
        double descontoReal = calc.calcularDesconto(valorCompra);
        assertEquals(descontoEsperado, descontoReal, 0.001);
    }
}
