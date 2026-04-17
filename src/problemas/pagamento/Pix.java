package problemas.pagamento;

public class Pix implements FormasDePagamento{
    @Override
    public void formasPamento(double valor) {
        System.out.println("PIX: Pagamento Realizado com sucesso! Valor " + valor);
    }
}
