public class Inscrito {
    private String nombre;
    private String sexo;
    private int edad;
    private Rutina rutina;

    public Inscrito (String nombre, String sexo, int edad, Rutina rutina) {
        this.nombre = nombre;
        this.sexo = sexo;
        this.edad = edad;
        this.rutina = rutina;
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
    public Rutina getRutina() {
        return rutina;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
