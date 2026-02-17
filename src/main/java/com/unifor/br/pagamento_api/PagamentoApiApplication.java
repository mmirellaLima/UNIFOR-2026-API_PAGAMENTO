package com.unifor.br.pagamento_api;

import com.unifor.br.pagamento_api.Contex.PagamentoContexto;
import com.unifor.br.pagamento_api.factories.PagamentoFactorie;
import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;
import com.unifor.br.pagamento_api.strategies.CardPagamento;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PagamentoApiApplication {

	public static void main(String[] args) {

		SpringApplication.run(PagamentoApiApplication.class, args);

		//Pagamento com cartão de credito
		try {
			PagamentoStrategy cardPagamento = PagamentoFactorie.criarPagamento(
					"credito",
					"1234567891234567",
					"123",
					"Antonia",
					"12/31"
					);

			PagamentoContexto contexto1 = new PagamentoContexto(cardPagamento);
			contexto1.executarpagamento(55.20);

			//pagamento via pix
			PagamentoStrategy pixPagamento = PagamentoFactorie.criarPagamento(
					"pix",
					"1253698547hsgstgtst-52336544",
					"Jainson dias"
			);

			PagamentoContexto contexto2 = new PagamentoContexto(pixPagamento);
			contexto2.executarpagamento(2455.56);

            //Pagamento via Boleto
            PagamentoStrategy BoletoPagamento =  PagamentoFactorie.criarPagamento(
                    "boleto",
                    "17/02",
                    "10/03",
                    "Maria",
                    "000.000.000-00",
                    "12345678901234567890123456789012345678901234"
            );

            PagamentoContexto contexto3 = new PagamentoContexto(BoletoPagamento);
            contexto3.executarpagamento(130.00);

		} catch (PagamentoException e) {
			System.out.println(" Erro "+e.getMessage());;
		}
	}

}
