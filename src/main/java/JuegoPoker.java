import java.util.ArrayList;

public interface JuegoPoker {
    boolean isFull(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion;
    boolean isPoker(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion;
    boolean isDoblePareja(ArrayList<CartaPoker> mano) throws ManoIncorrectaExcepcion;
}
