package problemas.frete.transportadora;

public class Sedex implements Frete{

    @Override
    public double frete(double peso) {
        return (peso * 1.5) + 10.0;
    }
}
