package problemas.pagamento;

public class CartaoCredito implements FormasDePagamento{
    @Override
    public void formasPamento(double valor) {
        System.out.println("CARTÃO: Pagamento Realizado com sucesso! Valor " + valor);
    }
}
