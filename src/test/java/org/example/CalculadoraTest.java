package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    public void deveSomarDoisNumeros() {
        //ARRANGE - CRIACAO DOS ELEMENTOS A SEREM TESTADOS
        Calculadora calculadora = new Calculadora();
        int a = 10;
        int b = 5;
        int esperado = 15;
        //ACT - CHAMAR O METODO A SER TESTADO PARA VALIDACAO
        int resultado = calculadora.somarDoisNumeros(a, b);
        //ASSERT - VERIFICA SE O RETORNO DO TESTE ESTÁ DE ACORDO COM O ESPERADO
        assertEquals(esperado, resultado);
    }

    @Test
    public void deveDividirDoisNumeros() {
        Calculadora calculadora = new Calculadora();
        int a = 10;
        int b = 5;
        int esperado = 2;

        int resultado = calculadora.dividirDoisNumeros(a, b);

        assertEquals(esperado, resultado);
    }
}