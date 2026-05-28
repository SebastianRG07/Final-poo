package exceptions;

public class recursoNoEncontrado
        extends RuntimeException {

    public recursoNoEncontrado(String mensaje) {

        super(mensaje);
    }
}