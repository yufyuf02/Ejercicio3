public class Entrenador {
    private String nombre;
    private String sexo;
    private int edad;
    private Entrenador alumnos;
//    private String estado; // Activo, retirado, etc.

    public Entrenador (String nombre, String sexo, int edad, Entrenador alumnos) {
        this.nombre = nombre;
        this.sexo = sexo;
        this.edad = edad;
        this.alumnos = alumnos;
    }

    public Entrenador () {
        this.nombre = null;
        this.sexo = null;
        this.edad = 0;
        this.alumnos = null;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }
    public String getSexo() {
        return sexo;
    }
    public int getEdad() {
        return edad;
    }
    public Entrenador getAlumnos() {
        return alumnos;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
