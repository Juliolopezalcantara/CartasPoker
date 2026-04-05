import java.io.Serializable;
import java.util.ArrayList;


public class Mano implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nick;
    private final ArrayList<CartaPoker> cartas;

    public Mano(String nick, ArrayList<CartaPoker> cartas) {
        this.nick = nick;
        this.cartas = cartas;
    }

    public String getNick() {
        return nick;
    }

    public ArrayList<CartaPoker> getCartas() {
        return cartas;
    }

    @Override
    public String toString() {
        return nick + ": " + cartas;
    }
}
