

public class PosicionIlegalException extends Exception {
    public PosicionIlegalException(String mensaje) {
        super("Posicion ilegal en la lista");
    }
}