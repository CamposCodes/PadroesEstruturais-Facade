package padroesestruturais.facade.cafeteria;

public class Xarope extends Etapa {

    private static Xarope xarope = new Xarope();

    private Xarope() {
    }

    public static Xarope getInstancia() {
        return xarope;
    }
}
