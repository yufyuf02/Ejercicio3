import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    
    public static void main(String [] args) {
    Scanner teclado = new Scanner(System.in);
    ArrayList<Inscrito> incritos = new ArrayList<>();
    ArrayList<Rutina> rutinas = new ArrayList<>();
    ArrayList<Entrenador> entrenadores = new ArrayList<>();
    int seleccion = 0;
    
    // ArrayList<> ejercicios1 = 
    Rutina rutina1 = new Rutina ("Saitama", null, null, 0, "");

    while (seleccion >= 6 || seleccion <= 0) {
        System.out.print(
            "\nBienvenido al * gimnasio *\n" +
            "   (1) Gestionar personas inscritas\n" +
            "   (2) Gestionar entrenadores del gimnasio\n" +
            "   (3) Rutinas de ejercicio\n"+
            "   (4) Reportes generales\n" +
            "   (5) Salir\n");
        seleccion = teclado.nextInt();

        if (seleccion == 1){
            System.out.print("* Gestionar personas inscritas *\n"+
                "   (1) Inscribir un nuevo miembro\n" +
                "   (2) Ver quiénes están inscritos\n");
            seleccion = teclado.nextInt();
            if (seleccion == 1){
                System.out.print("¿Cuál es su nombre?: ");
                teclado.nextLine();              // >:(
                String nombre = teclado.nextLine();
                System.out.print("¿Cuál es su sexo?: ");
                String sexo = teclado.nextLine();
                System.out.print("¿Cuántos años tiene?: ");
                int edad = teclado.nextInt();
                Rutina rutina = new Rutina(); // Crea una rutina vacía (en Rutina hay un constructor vacío)
                incritos.add(new Inscrito(nombre, sexo, edad, rutina));
                System.out.println("\nSe ha registrado correctamente :)");
                seleccion = 0;
            } else if (seleccion == 2) {
                for (int i = 0; i < incritos.size(); i++) {
                Inscrito inscrito = incritos.get(i);
                    System.out.println (
                    "   Inscrito #" + (i + 1) + "\n" +
                    "   Nombre: " + inscrito.getNombre() + "\n" +
                    "   Sexo: " + inscrito.getSexo() + "\n" +
                    "   Edad: " + inscrito.getEdad() + "\n" +
                    "   Rutina: " + inscrito.getRutina().getNombre());
                }
                seleccion = 0;
            } else {
                seleccion = 0;
            }

            } else if (seleccion == 2){
                System.out.print("* Gestionar entrenadores del gimnasio *\n" +
                    "   (1) Registrar un nuevo entrenador\n" +
                    "   (2) Ver a los actuales entrenadores\n");
                seleccion = teclado.nextInt();
                if (seleccion == 1){
                    System.out.print("¿Cuál es su nombre?: ");
                    teclado.nextLine();              // >:(
                    String nombre = teclado.nextLine();
                    System.out.print("¿Cuál es su sexo?: ");
                    String sexo = teclado.nextLine();
                    System.out.print("¿Cuántos años tiene?: ");
                    int edad = teclado.nextInt();
                    Entrenador alumnos = new Entrenador(); // Crea una lista de alumnos vacía (en Entrenador hay un constructor vacío)
                    entrenadores.add(new Entrenador(nombre, sexo, edad, alumnos));
                    System.out.println("\nSe ha registrado correctamente :)");
                    seleccion = 0;
                } else if (seleccion == 2){
                    for (int i = 0; i < entrenadores.size(); i++) {
                    Entrenador entrenador = entrenadores.get(i);
                    System.out.println (
                    "   Entrenador #" + (i + 1) + "\n" +
                    "   Nombre: " + entrenador.getNombre() + "\n" +
                    "   Sexo: " + entrenador.getSexo() + "\n" +
                    "   Edad: " + entrenador.getEdad() + "\n" +
                    "   Alumnos: " + entrenador.getAlumnos());
                    }
                    seleccion = 0;
                }   else {
                    seleccion = 0;
                }
            } else if (seleccion == 3){
                System.out.print("* Rutinas de ejercicio *\n" +
                    "   (1) Todas las rutinas\n" +
                    "   (2) Ejercicios en la rutina");
                seleccion = teclado.nextInt();
                System.out.print(seleccion);

            } else if (seleccion == 4){
                System.out.print("* Reportes generales *\n" +
                    "   (1) Rutina con mayor cantidad de practicantes\n" +
                    "   (2) Número total de rutinas activas\n" +
                    "   (3) Entrenador con más alumnos\n");
                seleccion = teclado.nextInt();
                System.out.print(seleccion);

            } else {
                System.out.print("** Fin de programa **\n");
                return;
            }
        }
    }
}
