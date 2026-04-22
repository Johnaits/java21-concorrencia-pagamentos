package PagamentoLote.domain.ResultadoPagamento.Enum;

public enum TipoResultadoPagamentoEnum implements TiposResultadoPagamento{
   APROVADO(1,"Aprovado"),
   FRAUDEDETECTADO(2,"Fraude detectado"),
   RECUSADO(3,"Recusado");

   private final int codigo;
   private final String descricao;

   TipoResultadoPagamentoEnum(int codigo, String descricao){
      this.codigo = codigo;
      this.descricao = descricao;
   }

   @Override
   public int getCodigo(){
      return this.codigo;
   }

   @Override
   public String getDescricao(){
      return this.descricao;
   }

}
