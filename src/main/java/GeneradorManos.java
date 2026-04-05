import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;


public class GeneradorManos {

    public static void main(String[] args) {
        LinkedList<Mano> manos = new LinkedList<>();


        ArrayList<CartaPoker> cartasAna = new ArrayList<>();
        cartasAna.add(new CartaPoker(CartaPoker.Valor.TRES,   CartaPoker.Palo.CORAZONES));
        cartasAna.add(new CartaPoker(CartaPoker.Valor.TRES,   CartaPoker.Palo.DIAMANTES));
        cartasAna.add(new CartaPoker(CartaPoker.Valor.TRES,   CartaPoker.Palo.PICAS));
        cartasAna.add(new CartaPoker(CartaPoker.Valor.SIETE,  CartaPoker.Palo.TREBOLES));
        cartasAna.add(new CartaPoker(CartaPoker.Valor.SIETE,  CartaPoker.Palo.CORAZONES));
        manos.add(new Mano("Ana", cartasAna));


        ArrayList<CartaPoker> cartasPepe = new ArrayList<>();
        cartasPepe.add(new CartaPoker(CartaPoker.Valor.CINCO, CartaPoker.Palo.CORAZONES));
        cartasPepe.add(new CartaPoker(CartaPoker.Valor.CINCO, CartaPoker.Palo.DIAMANTES));
        cartasPepe.add(new CartaPoker(CartaPoker.Valor.CINCO, CartaPoker.Palo.PICAS));
        cartasPepe.add(new CartaPoker(CartaPoker.Valor.CINCO, CartaPoker.Palo.TREBOLES));
        cartasPepe.add(new CartaPoker(CartaPoker.Valor.NUEVE, CartaPoker.Palo.CORAZONES));
        manos.add(new Mano("Pepe", cartasPepe));


        ArrayList<CartaPoker> cartasLuis = new ArrayList<>();
        cartasLuis.add(new CartaPoker(CartaPoker.Valor.CUATRO, CartaPoker.Palo.CORAZONES));
        cartasLuis.add(new CartaPoker(CartaPoker.Valor.CUATRO, CartaPoker.Palo.DIAMANTES));
        cartasLuis.add(new CartaPoker(CartaPoker.Valor.NUEVE,  CartaPoker.Palo.PICAS));
        cartasLuis.add(new CartaPoker(CartaPoker.Valor.NUEVE,  CartaPoker.Palo.TREBOLES));
        cartasLuis.add(new CartaPoker(CartaPoker.Valor.DOS,    CartaPoker.Palo.CORAZONES));
        manos.add(new Mano("Luis", cartasLuis));


        ArrayList<CartaPoker> cartasMaría = new ArrayList<>();
        cartasMaría.add(new CartaPoker(CartaPoker.Valor.AS,    CartaPoker.Palo.CORAZONES));
        cartasMaría.add(new CartaPoker(CartaPoker.Valor.REY,   CartaPoker.Palo.DIAMANTES));
        cartasMaría.add(new CartaPoker(CartaPoker.Valor.JOTA,  CartaPoker.Palo.PICAS));
        cartasMaría.add(new CartaPoker(CartaPoker.Valor.OCHO,  CartaPoker.Palo.TREBOLES));
        cartasMaría.add(new CartaPoker(CartaPoker.Valor.TRES,  CartaPoker.Palo.CORAZONES));
        manos.add(new Mano("Maria", cartasMaría));


        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("manos.ser"))) {
            oos.writeObject(manos);
            System.out.println("Archivo manos.ser creado con " + manos.size() + " jugadores:");
            for (Mano m : manos) {
                System.out.println("  - " + m);
            }
        } catch (IOException e) {
            System.err.println("Error al crear manos.ser: " + e.getMessage());
        }
    }
}
