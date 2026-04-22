import PagamentoLote.service.ProcessarPagamentos;

public class Main {
    public static void main(String[] args) {
        var processar = new ProcessarPagamentos(true);
        processar.exec();
    }
}