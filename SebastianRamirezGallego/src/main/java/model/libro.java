package model;

import exceptions.recursoNoPrestable;
import exceptions.recursoprestable;

public class Libro extends Recurso {

    private String autor;
    private String isbn;
    private Usuario usuarioPrestado;

    public Libro(String codigo,
                 String titulo,
                 int añoPublicacion,
                 String autor,
                 String isbn) {

        super(codigo, titulo, añoPublicacion);

        if (añoPublicacion < 1923) {

            throw new recursoNoPrestable(
                    "No se puede prestar");
        }

        this.autor = autor;
        this.isbn = isbn;
    }

    public void prestar(Usuario usuario) {

        if (!disponible) {

            throw new recursoPrestable(
                    "El libro ya está prestado");
        }

        disponible = false;
        usuarioPrestado = usuario;
    }

    public void devolver() {

        disponible = true;
        usuarioPrestado = null;
    }
}
