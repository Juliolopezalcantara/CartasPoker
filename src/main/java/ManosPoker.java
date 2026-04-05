import java.io.*;
import java.util.LinkedList;

public class ManosPoker {

    private static final String ARCHIVO_MANOS       = "manos.ser";
    private static final String ARCHIVO_FULL         = "full.txt";
    private static final String ARCHIVO_POKER        = "poker.txt";
    private static final String ARCHIVO_DOBLEPAREJA  = "doblepareja.txt";

    public static void main(String[] args) {

        LinkedList<Mano> manos = leerManos(ARCHIVO_MANOS);
        if (manos == null) {
            System.err.println("Error: no se pudo leer el archivo " + ARCHIVO_MANOS);
            return;
        }

        JuegoPoker juego = new JuegoPokerImpl();


        for (Mano mano : manos) {
            try {
                evaluarMano(juego, mano);
            } catch (ManoIncorrectaExcepcion e) {
                System.err.println("Mano inválida para " + mano.getNick() + ": " + e.getMessage());
            }
        }
    }

    private static void evaluarMano(JuegoPoker juego, Mano mano) throws ManoIncorrectaExcepcion {
        String nick = mano.getNick();

        if (juego.isFull(mano.getCartas())) {
            guardarNick(ARCHIVO_FULL, nick);
            System.out.println(nick + " → FULL");
        }
        if (juego.isPoker(mano.getCartas())) {
            guardarNick(ARCHIVO_POKER, nick);
            System.out.println(nick + " → PÓKER");
        }
        if (juego.isDoblePareja(mano.getCartas())) {
            guardarNick(ARCHIVO_DOBLEPAREJA, nick);
            System.out.println(nick + " → DOBLE PAREJA");
        }
    }


    private static LinkedList<Mano> leerManos(String ruta) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (LinkedList<Mano>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al leer manos: " + e.getMessage());
            return null;
        }
    }

    private static void guardarNick(String ruta, String nick) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, true))) {
            pw.println(nick);
        } catch (IOException e) {
            System.err.println("Error al guardar en " + ruta + ": " + e.getMessage());
        }
    }
}
