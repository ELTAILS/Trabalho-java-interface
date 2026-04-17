package problemas.frete;

import problemas.frete.transportadora.Frete;

public class CalculadoraFrete {
    public void calcular(Frete frete, double peso){
        System.out.println("O valor do trasporte ficou no total R$" + frete.frete(peso) + " reais");
    }
}