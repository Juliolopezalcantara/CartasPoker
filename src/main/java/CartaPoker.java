import java.io.Serializable;


public class CartaPoker implements Serializable {
    private static final long serialVersionUID = 1L;


    public enum Palo {
        CORAZONES, DIAMANTES, TREBOLES, PICAS
    }


    public enum Valor {
        DOS, TRES, CUATRO, CINCO, SEIS, SIETE,
        OCHO, NUEVE, DIEZ, JOTA, REINA, REY, AS
    }

    private final Palo palo;
    private final Valor valor;

    public CartaPoker(Valor valor, Palo palo) {
        this.valor = valor;
        this.palo = palo;
    }

    public Valor getValor() {
        return valor;
    }

    public Palo getPalo() {
        return palo;
    }

    @Override
    public String toString() {
        return valor + " de " + palo;
    }
}
