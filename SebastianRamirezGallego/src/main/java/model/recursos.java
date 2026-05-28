package model;

public abstract class Recurso {

    protected String codigo;
    protected String titulo;
    protected int añoPublicacion;
    protected boolean disponible;

    public Recurso(String codigo,
                   String titulo,
                   int añoPublicacion) {

        this.codigo = codigo;
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
        this.disponible = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    @Override
    public String toString() {
        return titulo;
    }
}