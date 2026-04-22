package PagamentoLote.utils;

public record LogStackTrace(
        String classe,
        String arquivo,
        String metodo,
        Integer linha
) {
}
