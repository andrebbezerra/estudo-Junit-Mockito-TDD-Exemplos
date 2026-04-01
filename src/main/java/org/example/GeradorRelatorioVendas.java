package org.example;

import java.util.List;

public class GeradorRelatorioVendas {

    private final VendaRepository repository;

    public GeradorRelatorioVendas(VendaRepository repository) {
        this.repository = repository;
    }

    public String gerarResumoDiario(){
        List<Double> vendas = repository.buscarVendasDoDia();

        if(vendas == null || vendas.isEmpty()){
            return "Nenhuma venda registrada hoje.";
        }

        double total = 0.0;
        for(Double valor : vendas){
            total += valor;
        }

        return String.format("Total de vendas hoje: R$ %.2f", total);
    }
}
