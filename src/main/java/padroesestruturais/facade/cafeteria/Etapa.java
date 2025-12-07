package padroesestruturais.facade.cafeteria;

import java.util.ArrayList;
import java.util.List;

public abstract class Etapa {

    private List<Bebida> bebidasComErro = new ArrayList<>();

    public void addBebidaComErro(Bebida bebida) {
        this.bebidasComErro.add(bebida);
    }

    public boolean verificarBebidaComErro(Bebida bebida) {
        return this.bebidasComErro.contains(bebida);
    }
}
