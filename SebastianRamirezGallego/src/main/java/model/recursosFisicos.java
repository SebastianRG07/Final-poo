import exceptions.recursoNoPrestable;
import exceptions.recursoPrestable;

public abstract class recursoFisico extends Recurso {

    protected Usuario usuarioPrestado;

    public recursoFisico(String codigo, String titulo, int añoPublicacion) {
        super(codigo, titulo, anioPublicacion);

        if (anioPublicacion < 1923) {
            throw new recursoNoPrestable(
                    "Los recursos anteriores a 1923 no son prestables");
        }
    }

    public void prestar(Usuario usuario) {

        if (!disponible) {
            throw new recursoPrestable(
                    "el recurso ya esta prestado");
        }

        disponible = false;
        usuarioPrestado = usuario;
    }

    public void devolver() {
        disponible = true;
        usuarioPrestado = null;

    }

    public Usuario getUsuarioPrestado() {
        return usuarioPrestado;
    }
}