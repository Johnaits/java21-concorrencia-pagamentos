package PagamentoLote.domain.ResultadoPagamento;

import PagamentoLote.domain.ResultadoPagamento.Enum.TipoResultadoPagamentoEnum;
import PagamentoLote.domain.ResultadoPagamento.Enum.TiposResultadoPagamento;


public record FraudeDetectado(String grauDeRisco) implements ResultadoPagamento {

    @Override
   public TiposResultadoPagamento obterEnum(){
       return TipoResultadoPagamentoEnum.FRAUDEDETECTADO;
   }

}
