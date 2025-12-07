package padroesestruturais.facade.cafeteria;

public class Moagem extends Etapa {

    private static Moagem moagem = new Moagem();

    private Moagem() {
    }

    public static Moagem getInstancia() {
        return moagem;
    }
}
