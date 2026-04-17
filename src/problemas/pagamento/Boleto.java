package problemas.pagamento;

public class Boleto implements FormasDePagamento{
    @Override
    public void formasPamento(double valor) {
        System.out.println("BOLETO: Pagamento Realizado com sucesso! Valor " + valor);
    }
}
