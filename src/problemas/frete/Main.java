package problemas.frete;

import problemas.frete.transportadora.Fedex;
import problemas.frete.transportadora.Jadlog;
import problemas.frete.transportadora.Sedex;

import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        var calculadoraFrete = new CalculadoraFrete();

        //Interação
        System.out.println("Digite o nome da trasportadora");
        String transportadora = SC.nextLine();

        System.out.println("Digite o peso da encomenda");
        double peso = corretorDouble();

        switch (transportadora){
            case "sedex" -> calculadoraFrete.calcular(new Sedex(), peso);
            case "fedex" -> calculadoraFrete.calcular(new Fedex(), peso);
            case "Jadlog" -> calculadoraFrete.calcular(new Jadlog(), peso);
            default -> System.out.println("Erro: Trasnportadora invalida");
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
