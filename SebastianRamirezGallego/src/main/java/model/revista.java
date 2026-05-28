package model;

import exceptions.recursoNoPrestable;
import exceptions.recursoPrestado;

public class revista extends Recurso {

    private int numeroEdicion;
    private String editorial;
    private Usuario usuarioPrestado;

    public revista(String codigo,
                   String titulo,
                   int añoPublicacion,
                   int numeroEdicion,
                   String editorial) {

        super(codigo, titulo, añoPublicacion);

        if (añoPublicacion < 1923) {

            throw new recursoNoPrestable(
                    "No se puede prestar");
        }

        this.numeroEdicion = numeroEdicion;
        this.editorial = editorial;
    }

    public void prestar(Usuario usuario) {

        if (!disponible) {

            throw new recursoPrestado(
                    "La revista ya está prestada");
        }

        disponible = false;
        usuarioPrestado = usuario;
    }

    public void devolver() {

        disponible = true;
        usuarioPrestado = null;
    }
}