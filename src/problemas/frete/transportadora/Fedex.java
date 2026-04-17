package problemas.frete.transportadora;

public class Fedex implements Frete{

    @Override
    public double frete(double peso) {
        return (peso * 2.0) + 50.0;
    }
}