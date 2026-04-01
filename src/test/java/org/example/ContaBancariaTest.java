package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da Conta Bancária")
class ContaBancariaTest {
    private ContaBancaria conta;

    @BeforeEach
    public void setUp() {
        //INICIALIZA A CONTA CON UM SALDO DE r$ 100.0
        conta = new ContaBancaria(100.0);
    }

    @Test
    @DisplayName("Deve permir saque quando o saldo é suficiente")
    void devePermitirSaqueValido() {

        //ACT
        conta.sacar(40.0);

        //ASSERT
        assertEquals(60.0, conta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar sacar valor maior que o saldo")
    void deveLancarExcecaoParaSaqueMaiorQueSaldo(){
        //ARRANGE
        double valorSaqueInvalido = 150.0;

        // ACT & ASSERT
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> conta.sacar(valorSaqueInvalido));

        assertEquals("Saldo insuficiente para o saque", exception.getMessage());
    }

    @ParameterizedTest(name = "Tentativa de depositar R$ {0} deve falhar")
    @ValueSource(doubles = {0.0, -10.0, -0.01})
    @DisplayName("Deve lançar exceção para depósitos inválidos (zero ou negativo)")
    void deveLancarExcecaoParaDepositosInvalidos(double valorInvalido){

        //ACT & ASSERT
        assertThrows(IllegalArgumentException.class,
                () -> conta.depositar(valorInvalido));
    }
}