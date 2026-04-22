package PagamentoLote.domain.MetodoPagamento;

public class MetodoPagamentoInexistenteException extends RuntimeException {
    public MetodoPagamentoInexistenteException(String message) {
        super(message);
    }
}
