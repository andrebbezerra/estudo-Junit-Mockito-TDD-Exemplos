package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)// Habilita o Mockito no JUnit 5
class GeradorRelatorioVendasTest {

    @Mock
    private VendaRepository repositoryMock;// CRIA O OBJETO FALSO NÃO PRECISANDO USAR DADOS REAIS

    @InjectMocks
    private GeradorRelatorioVendas gerador;//INJETA O MOCK NA CLASSE DE PRODUCAO

    @Test
    @DisplayName("Deve gerar relatório com a soma total das vendas")
    void deveGerarRelatorioComSucesso(){
        //ARRANGE
        //ENSINAMOS O MOCK A RETORNAR UMA LISTA ESPECIFICA QUANDO CHAMADO
        when(repositoryMock.buscarVendasDoDia()).thenReturn(Arrays.asList(100.0,50.0,200.0));

        //ACT
        String resultado = gerador.gerarResumoDiario();

        //ASSERT
        assertEquals("Total de vendas hoje: R$ 350,00", resultado);

        //VERIFICA SE O MÉTODO DO REPOSITORIO FOI REALMENTE INVOCADO 1 VEZ
        verify(repositoryMock, times(1)).buscarVendasDoDia();
    }


    @Test
    @DisplayName("Deve gerar mensagem padrão quando não houver vendas")
    void deveGerarMensagemQuandoSemVendas() {
        // ARRANGE
        // Ensinamos o Mock a retornar uma lista vazia
        when(repositoryMock.buscarVendasDoDia()).thenReturn(Collections.emptyList());

        // ACT
        String resultado = gerador.gerarResumoDiario();

        // ASSERT
        assertEquals("Nenhuma venda registrada hoje.", resultado);
    }

}