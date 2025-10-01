import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //1-Creacion de Carrera
        System.out.println("Ingresa el nombre de la carrera:\n");
        String nombreCarrera = sc.nextLine();
        Carrera carrera = new Carrera(nombreCarrera);

        //2- Creacion de Varios estudiantes
        for(int i = 0; i < 3; i++){
            System.out.println("\nIngrese los datos del alumno " + (i + 1) + ":");

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Apellido: ");
            String apellido = sc.nextLine();

            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("Carrera: ");
            String carreraEst = sc.nextLine();

            System.out.print("Promedio: ");
            double promedio = sc.nextDouble();
            sc.nextLine();

            Estudiante e = new Estudiante(nombre, apellido, edad, carreraEst, promedio);

            // 3- Asignar Varias materias asignadas a los estudiantes
            for (int j = 0; j < 2; j++) {
                System.out.println("\nIngrese los datos de la materia " + (j + 1) + ":");

                System.out.print("Nombre: ");
                String nombreM = sc.nextLine();

                System.out.print("Codigo: ");
                String codigo = sc.nextLine();

                System.out.print("Creditos: ");
                int creditos = sc.nextInt();
                sc.nextLine();

                System.out.print("Calificación: ");
                double calificacion = sc.nextDouble();
                sc.nextLine();

                Materia m = new Materia(nombreM, codigo, creditos, calificacion);
                e.AgregarMateria(m);
            }

            carrera.agregarEstudiante(e);
        }

           

            //4 - Mostrar el promedio de cada estudiante
            System.out.println("\nPromedios:");
            for (Estudiante e : carrera.getEstudiantes()) {
            System.out.println(e.GetNombre() + " " + e.GetApellido() + " - Promedio: " + e.calcularPromedio());
            }

            //5 - Listar todos los estudiantes de la Carrera
            System.out.println();
            System.out.println("\n Estudiantes de la carrera " + carrera.getNombre() + " ===");
            carrera.listarEstudiantes();

            //Buscar Estudiante
            for (int i = 0; i < 3; i++) {
            Estudiante e = carrera.buscarEstudiante(carrera.buscarEstudiante("").GetNombre());
            }

        sc.close();
        
    }

}
