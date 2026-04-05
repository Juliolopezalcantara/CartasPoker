import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class JuegoPokerImpl implements JuegoPoker {

    private static final int CARTAS_EN_MANO = 5;


    private void validarMano(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion {
        if (mano == null || mano.size() != CARTAS_EN_MANO) {
            throw new ManoIncorrectaExcepcion(
                "La mano debe contener exactamente " + CARTAS_EN_MANO + " cartas."
            );
        }
    }


    private Map<CartaPoker.Valor, Integer> contarFrecuencias(ArrayList<CartaPoker> mano) {
        Map<CartaPoker.Valor, Integer> frecuencias = new HashMap<>();
        for (CartaPoker carta : mano) {
            frecuencias.merge(carta.getValor(), 1, Integer::sum);
        }
        return frecuencias;
    }


    @Override
    public boolean isFull(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion {
        validarMano(mano);
        Map<CartaPoker.Valor, Integer> freq = contarFrecuencias(mano);
        return freq.containsValue(3) && freq.containsValue(2);
    }


    @Override
    public boolean isPoker(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion {
        validarMano(mano);
        return contarFrecuencias(mano).containsValue(4);
    }


    @Override
    public boolean isDoblePareja(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion {
        validarMano(mano);
        long parejas = contarFrecuencias(mano).values().stream()
                           .filter(v -> v == 2)
                           .count();
        return parejas == 2;
    }
}
