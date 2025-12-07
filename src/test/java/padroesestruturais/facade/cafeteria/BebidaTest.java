package padroesestruturais.facade.cafeteria;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BebidaTest {

    @Test
    void deveRetornarErroMoagemPreparacao() {
        Bebida bebida = new Bebida();
        Moagem.getInstancia().addBebidaComErro(bebida);

        assertEquals(false, bebida.preparar());
    }

    @Test
    void deveRetornarErroXaroePreparacao() {
        Bebida bebida = new Bebida();
        Xarope.getInstancia().addBebidaComErro(bebida);

        assertEquals(false, bebida.preparar());
    }

    @Test
    void deveRetornarErroComplementosPreparacao() {
        Bebida bebida = new Bebida();
        Complementos.getInstancia().addBebidaComErro(bebida);

        assertEquals(false, bebida.preparar());
    }

    @Test
    void deveRetornarBebidaSemErroPreparacao() {
        Bebida bebida = new Bebida();

        assertEquals(true, bebida.preparar());
    }
}
