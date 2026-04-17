package problemas.pagamento;

import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        var processos = new ProcessadorPagamento();
        System.out.println("Tipo de pagamento, pix, boleto, cartao");
        String tipo = SC.nextLine();
        System.out.println("Valor do pagamento");
        double valor = corretorDouble();
        switch (tipo){
            case "pix" -> processos.realizarPagamento(new Pix(), valor);
            case "boleto" -> processos.realizarPagamento(new Boleto(), valor);
            case "cartao" -> processos.realizarPagamento(new CartaoCredito(), valor);
            default -> System.out.println("Erro no pagamento " + tipo + " Esse forma não existe ainda");
        }
    }

    public static double corretorDouble(){
        try{
            return SC.nextDouble();
        } catch (Exception e){
            System.out.println("Peso invalido!");
            SC.nextLine();
            return corretorDouble();
        }
    }
}
