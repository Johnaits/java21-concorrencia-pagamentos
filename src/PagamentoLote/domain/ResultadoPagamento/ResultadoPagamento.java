package PagamentoLote.domain.ResultadoPagamento;

import PagamentoLote.domain.ResultadoPagamento.Enum.TiposResultadoPagamento;

public sealed interface ResultadoPagamento permits Aprovado, Recusado, FraudeDetectado {
    TiposResultadoPagamento obterEnum();

    default int obterCodigo(){
        return obterEnum().getCodigo();
    }

    default String obterDescricao(){
        return obterEnum().getDescricao();
    }

}
