package com.unifor.br.pagamento_api.strategies;

import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;

public class BoletoPagamento implements PagamentoStrategy {
    private String dataCriacao;
    private String dataPagamento;
    private String nomePagador;
    private String cpfPagador;
    private String codigoBarras;

    public BoletoPagamento(String dataCriacao, String dataPagamento, String nomePagador, String cpfPagador, String codigoBarras) {
        this.dataCriacao = dataCriacao;
        this.dataPagamento = dataPagamento;
        this.nomePagador = nomePagador;
        this.cpfPagador = cpfPagador;
        this.codigoBarras = codigoBarras;
    }
    @Override
    public void pay(double montante) throws PagamentoException {
        if(codigoBarras == null || codigoBarras.length() != 44 || !codigoBarras.matches("\\d+")) {
            throw new PagamentoException("Numero do código de barras invalido! ");
        }

        if(nomePagador == null || nomePagador.isBlank()) {
            throw new PagamentoException("Nome do pagador invalido! ");
        }

        System.out.println("pagamento de R$"+montante+" realizado via Boleto de " + codigoBarras + " em nome de "+ nomePagador);
    }
@Override
    public String getPagamentoDatalhes() {
        return "Via Boleto :" + codigoBarras + " Nome :"+ nomePagador;
    }
}


