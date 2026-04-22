package PagamentoLote.domain.ResultadoPagamento;

import PagamentoLote.domain.ResultadoPagamento.Enum.TipoResultadoPagamentoEnum;
import PagamentoLote.domain.ResultadoPagamento.Enum.TiposResultadoPagamento;

public record Aprovado(String codigoAutorizacao) implements ResultadoPagamento  {

    @Override
    public TiposResultadoPagamento obterEnum(){
        return TipoResultadoPagamentoEnum.APROVADO;
    }

}
