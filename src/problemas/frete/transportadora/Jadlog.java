package problemas.frete.transportadora;

public class Jadlog implements Frete{

    @Override
    public double frete(double peso) {
        if (peso > 10) {
            return peso * 1.2;
        }
        return 15.0;
    }
}
