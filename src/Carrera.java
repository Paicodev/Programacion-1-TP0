import java.util.ArrayList;

public class Carrera{
    
    private String nombre;
    private ArrayList<Estudiante> estudiantes;
    
    public Carrera(){
        this.estudiantes = new ArrayList<>();
    }

    public Carrera(String nombre){
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
    }

    public String getNombre() { 
        return nombre;
     }
     
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre; 
    }

     public void agregarEstudiante(Estudiante estudiante){
        estudiantes.add(estudiante);
    }

    public ArrayList<Estudiante> getEstudiantes() {
    return estudiantes;
    }

     public void listarEstudiantes(){
        for(int i=0; i< estudiantes.size() ; i++){
            Estudiante e = estudiantes.get(i);
            System.out.println("Alumno " + (i + 1) +": " + e);
        }
    }

    public Estudiante buscarEstudiante(String nombre){
        for (Estudiante e : estudiantes){
            if(e.GetNombre().equalsIgnoreCase(nombre)){
                return e;
            }
        }
        return null;
    }
  
}
