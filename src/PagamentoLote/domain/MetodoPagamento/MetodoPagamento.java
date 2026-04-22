package PagamentoLote.domain.MetodoPagamento;

public sealed interface MetodoPagamento permits Pix, CartaoCredito, Boleto {

}


