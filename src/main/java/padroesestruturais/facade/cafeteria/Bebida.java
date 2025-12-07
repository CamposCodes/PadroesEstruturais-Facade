package padroesestruturais.facade.cafeteria;

public class Bebida {

    public boolean preparar() {
        return BebidaFacade.verificarPreparacaoBebida(this);
    }
}
