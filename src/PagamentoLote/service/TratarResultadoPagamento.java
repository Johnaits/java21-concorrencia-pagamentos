package PagamentoLote.service;

import PagamentoLote.domain.MetodoPagamento.Boleto;
import PagamentoLote.domain.MetodoPagamento.CartaoCredito;
import PagamentoLote.domain.MetodoPagamento.MetodoPagamento;
import PagamentoLote.domain.MetodoPagamento.Pix;
import PagamentoLote.domain.ResultadoPagamento.Aprovado;
import PagamentoLote.domain.ResultadoPagamento.FraudeDetectado;
import PagamentoLote.domain.ResultadoPagamento.Recusado;
import PagamentoLote.domain.ResultadoPagamento.ResultadoPagamento;
import PagamentoLote.utils.Log;

public class TratarResultadoPagamento {

    public static ResultadoPagamento processarMetodo(MetodoPagamento metodo){

        ResultadoPagamento resultado = switch (metodo) {
            case Pix p -> new Aprovado("123");

            case Boleto b -> {
                if(processamentoDeBoletoInvalido(b)){
                    yield new FraudeDetectado("2");
                }
                if(b.codigoBarras().startsWith("000")){
                    yield new FraudeDetectado("1");
                }
                yield new Aprovado("123");
            }

            case CartaoCredito cc -> {
                if(cc.token().equals("INVALIDO")){
                    yield new Recusado("Cartão inválido");
                }
                yield new Aprovado("123");
            }
        };

        return resultado;
    }

    private static boolean processamentoDeBoletoInvalido(Boleto b){
        try{
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Log.info("Falha ao aguardar processamento");
            return true;
        }
        return false;
    }

}
