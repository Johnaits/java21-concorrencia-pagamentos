package PagamentoLote.domain.ResultadoPagamento;

import PagamentoLote.domain.ResultadoPagamento.Enum.TipoResultadoPagamentoEnum;
import PagamentoLote.domain.ResultadoPagamento.Enum.TiposResultadoPagamento;

public record Recusado(String motivo) implements ResultadoPagamento  {

    @Override
    public TiposResultadoPagamento obterEnum(){
        return TipoResultadoPagamentoEnum.RECUSADO;
    }
}
