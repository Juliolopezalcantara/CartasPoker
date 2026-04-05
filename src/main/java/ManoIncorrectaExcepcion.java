/**
 * Excepción personalizada que se lanza cuando una mano
 * no contiene exactamente 5 cartas.
 * Hereda de Exception (checked) para obligar a manejarla.
 */
public class ManoIncorrectaExcepcion extends Exception {
    public ManoIncorrectaExcepcion(String mensaje) {
        super(mensaje);
    }
}
