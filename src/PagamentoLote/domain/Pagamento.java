package PagamentoLote.domain;

import java.math.BigDecimal;

public record Pagamento(String id, BigDecimal valor) {
    public Pagamento{
        if(valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("O valor do pagamento não pode ser negativo");
        }
    }
}
