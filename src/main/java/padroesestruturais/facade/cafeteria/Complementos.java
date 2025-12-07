package padroesestruturais.facade.cafeteria;

public class Complementos extends Etapa {

    private static Complementos complementos = new Complementos();

    private Complementos() {
    }

    public static Complementos getInstancia() {
        return complementos;
    }
}
