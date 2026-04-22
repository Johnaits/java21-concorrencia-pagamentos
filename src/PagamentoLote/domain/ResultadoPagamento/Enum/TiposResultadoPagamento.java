package PagamentoLote.domain.ResultadoPagamento.Enum;

public sealed interface TiposResultadoPagamento permits TipoResultadoPagamentoEnum {
    String getDescricao();
    int getCodigo();
}
