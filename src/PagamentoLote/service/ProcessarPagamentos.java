package PagamentoLote.service;

import PagamentoLote.domain.MetodoPagamento.*;
import PagamentoLote.domain.Pagamento;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.IntFunction;
import java.util.stream.IntStream;

import PagamentoLote.domain.ResultadoPagamento.Aprovado;
import PagamentoLote.domain.ResultadoPagamento.ResultadoPagamento;
import PagamentoLote.utils.Log;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProcessarPagamentos {

    private boolean debug;

    private final AtomicReference<BigDecimal> valorAprovado = new AtomicReference<>(BigDecimal.ZERO);

    public ProcessarPagamentos(boolean _debug) {
        this.setDebug(_debug);
    }

    public ProcessarPagamentos(){
        this(false);
    }

    public void exec(){
        List<Pagamento> pagamentos = obterListaPagamento();
        log(pagamentos);

        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        Instant inicio = Instant.now();
        try(executor){
            for(Pagamento pag : pagamentos){
                executor.submit(() -> {
                    try{
                        MetodoPagamento metodo = obterMetodoPagamento(pag.id());
                        ResultadoPagamento resultado = TratarResultadoPagamento.processarMetodo(metodo);
                        somarSeAprovado(resultado, pag);
                        log("O pagamento %s foi %s".formatted(pag.id(), resultado.obterDescricao()));

                    }catch (Exception e){
                        log("Erro ao processar pagamento: " + pag.id() + ": " + e.getMessage());
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
        Instant fim = Instant.now();
        log("Tempo total : %s ms | Valor total: %s ".formatted(Duration.between(inicio, fim).toMillis(), this.valorAprovado.get()));
    }

    private List<Pagamento> obterListaPagamento(){
        IntFunction<BigDecimal> obterValor = valor ->
                switch (valor % 5){
                    case 0 -> new BigDecimal("100.00");
                    case 1 -> new BigDecimal("200.00");
                    case 2 -> new BigDecimal("300.00");
                    case 3 -> new BigDecimal("400.00");
                    case 4 -> new BigDecimal("500.00");
                    default -> BigDecimal.ZERO;
                };

        List<Pagamento> pagamentos = IntStream.range(0, 5_000)
                .mapToObj(i -> new Pagamento(String.valueOf(i), obterValor.apply(i) ))
                .toList();
        return pagamentos;
    }

    public MetodoPagamento obterMetodoPagamento(String idPagamento){
        int idInt = Integer.parseInt(idPagamento);
        return switch(idInt % 3) {
            case 0 -> new Pix("12345");
            case 1 -> {
                Integer divisivelPor10 = Integer.parseInt(String.valueOf(idInt % 10));
                if(divisivelPor10.equals(0)){
                    yield new Boleto("00012");
                }
                yield new Boleto("12345");
            }
            case 2 -> new CartaoCredito("12345");
            default -> throw new MetodoPagamentoInexistenteException("Método de Pagamento Inexistente");
        };
    }

    public void somarSeAprovado(ResultadoPagamento resultado, Pagamento pagamento){
        if(resultado instanceof Aprovado){
            this.valorAprovado.updateAndGet(valorAtual -> valorAtual.add(pagamento.valor()));
        }

    }


    private void log(Object ...objetos){
        if(this.isDebug()){
            Log.info(objetos);
        }
    }



}
