package com.unifor.br.pagamento_api.factories;

import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;
import com.unifor.br.pagamento_api.strategies.BoletoPagamento;
import com.unifor.br.pagamento_api.strategies.CardPagamento;
import com.unifor.br.pagamento_api.strategies.PixPagamento;

public class PagamentoFactorie {

    public static PagamentoStrategy criarPagamento(String tipo, String... parametros) throws PagamentoException {
        switch (tipo.toLowerCase()){
            case "credito":
                if (parametros.length != 4){
                    throw  new PagamentoException("Dados do cartão incompleto!");
                }
                return new CardPagamento(parametros[0],parametros[1],parametros[2],parametros[3]);

            case "pix":
                if (parametros.length != 2){
                    throw new PagamentoException("Dados do pix incompleto");
                }
                return  new PixPagamento(parametros[0],parametros[1]);

            case "boleto":
                if (parametros.length != 5){
                    throw new PagamentoException("Dados do boleto incompleto");
                }
                return new BoletoPagamento(parametros[0],parametros[1],parametros[2],parametros[3],parametros[4]);

            default:
                throw new PagamentoException(" Nenhum metodo de pagamento é valido!");
        }
    }
}
