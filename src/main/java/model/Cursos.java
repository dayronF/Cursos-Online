package model;

public class Cursos {
    private int id;
    private int id_categoria;
    private String titulo;
    private String descripcion;

    public Cursos(){

    }

    public Cursos(int id_categoria, String titulo, String descipcion) {

        this.id_categoria = id_categoria;
        this.titulo = titulo;
        this.descripcion = descipcion;

    }

    public Cursos(int id, int id_categoria, String titulo, String descipcion) {
        this.id = id;
        this.id_categoria = id_categoria;
        this.titulo = titulo;
        this.descripcion = descipcion;

    }

    public int getId() {
        return id;
    }

    public int getId_categoria() {
        return id_categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setId_categoria(int id_categoria) {
        this.id_categoria = id_categoria;
    }

}
