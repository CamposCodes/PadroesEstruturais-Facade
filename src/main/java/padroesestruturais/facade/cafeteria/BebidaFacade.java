package padroesestruturais.facade.cafeteria;

public class BebidaFacade {

    public static boolean verificarPreparacaoBebida(Bebida bebida) {
        if (Moagem.getInstancia().verificarBebidaComErro(bebida)) {
            return false;
        }
        if (Xarope.getInstancia().verificarBebidaComErro(bebida)) {
            return false;
        }
        if (Complementos.getInstancia().verificarBebidaComErro(bebida)) {
            return false;
        }
        return true;
    }
}
