package model;

public class Categorias {

    private int id;
    private String nombre;

    public Categorias(){
        
    }

    public Categorias(String nombre) {

        this.nombre = nombre;

    }

    public Categorias(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;

    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
