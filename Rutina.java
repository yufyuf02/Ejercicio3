import java.util.ArrayList;

public class Rutina {
    private String nombre;
    private ArrayList<String> ejercicios = new  ArrayList<>();
    private ArrayList<String> practicantes = new  ArrayList<>();
    private int numero; // Número de veces que se ha completado
    private String estado;

    public Rutina (String nombre, ArrayList ejercicios, ArrayList practicantes, int numero, String estado) {
        this.nombre = nombre;
        this.ejercicios = ejercicios;
        this.practicantes = practicantes;
        this.estado = estado;
    }

    public Rutina () {
        this.nombre = "Sin asignar";
        this.ejercicios = null;
        this.practicantes = null;
        this.estado = null;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }
    public ArrayList getEjercicios() {
        return ejercicios;
    }
    public ArrayList getPracticantes() {
        return practicantes;
    }
    public String estado() {
        return estado;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
