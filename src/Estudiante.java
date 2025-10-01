import java.util.ArrayList;

public class Estudiante {
    //Atributos//
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private ArrayList<Materia> materias;

    //Constructor con parámetros//
    public Estudiante(String nombre, String apellido, int edad, String carrera, double promedio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = new ArrayList<>();
    }

    //Constructor sin parámetros//
    public Estudiante(){
        this.materias = new ArrayList<>();
    };

    //Metodos Getters y Setters//
    //Getter y Setter de Nombre
    public String GetNombre(){
        return this.nombre;
    }

    public void SetNombre(String nombre){
        if (nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    //Getter y Setter de Apellido
    public String GetApellido(){
        return this.apellido;
    }

    public void SetApellido(String apellido){
        if (apellido == null || apellido.isEmpty()){
            throw new IllegalArgumentException("El apellido no puede estar vacío");
        }
        this.apellido = apellido;
    }
    
    //Getter y Setter de Edad
    public int GetEdad(){
        return this.edad;
    }

    public void SetEdad(int edad){
        if (edad <= 16){
            throw new IllegalArgumentException("La edad debe ser mayor a 16 años");
        }
        this.edad = edad;
    }
    
    //Getter y Setter de Carrera
    public String GetCareera(){
        return this.carrera;
    }

     public void SetCareera(String carrera){
        if (carrera == null || carrera.isEmpty()){
            throw new IllegalArgumentException("La carrera no puede estar vacía");
        }
        this.carrera = carrera;
    }

    //Getter y Setter de Promedio
    public double GetPromedio(){
        return this.promedio;
    }

    
    public void SetPromedio(double promedio){
        if (promedio < 0.0 || promedio > 10.0){
            throw new IllegalArgumentException("El promedio debe estar entre 0 y 10");
        }
        this.promedio = promedio;
    }

    //Metodos de clase Estudiante
    public void AgregarMateria(Materia materia){
        materias.add(materia);
    }

    public double calcularPromedio(){
        if (materias.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (Materia m : materias) {
            suma += m.getCalificacion();
        }
        return suma / materias.size();
    }

        @Override
    public String toString() {
        return nombre + " " + apellido + " (" + edad + " años, " + carrera + ")";
    }
}

