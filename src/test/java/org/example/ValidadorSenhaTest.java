package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teste do Validador de Senha")
public class ValidadorSenhaTest {

    private ValidadorSenha validador;

    @BeforeEach
     void setUp(){
        //ARRANGE global: inicializa o objeto antes de cada teste, não precisando inicializar
        //a cada teste
        validador = new ValidadorSenha();
    }

    @Test
    @DisplayName("O teste deve retornar true para senha com mais de 8 caracteres")
    void deveRetornarTrueParaSenhaValida(){
        // ARRANGE
        String senhaForte = "SenhaSegura123";

        //ACT
        boolean resultado = validador.isValida(senhaForte);

        //ASSERT
        assertTrue(resultado,"A senha deveria ser considerada válida");
    }

    @Test
    @DisplayName("Deve retornar false para senha com menos de 8 caracteres")
    void deveRetornarFalseParaSenhaCurta(){

        //ACT
        boolean resultado = validador.isValida("1234567");

        //ASSERT
        assertFalse(resultado,"A senha curta deveria ser inválida");
    }

    @Test
    @DisplayName("Deve retornar false para senha nula")
    void deveRetornarFalseParaSenhaNula(){

        //ACT
        boolean resultado = validador.isValida(null);

        //ASSERT
        assertFalse(resultado,"Senha nula deveria ser inválida");
    }

}