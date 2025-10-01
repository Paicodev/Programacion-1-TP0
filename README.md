## Aplicando lo Aprendido 0 - POO

### Encapsulamiento
- En la solución apliqué el **principio de encapsulamiento** declarando los atributos de cada clase como `private`. De esta manera, no son accesibles directamente desde afuera de la clase, y esto me asegura que la modificación de dichos atributos se realice por los **metodos públicos getter y setter**. Esto me sirve para proteger la integridad de los datos y evita accesos indebidos que puedan ocasionar probelmas. 
Por ejemplo, en la clase `Estudiante`, atributos como `nombre`, `apellido`, `edad` y `carrera` se manejan solo por medio de sus metodos `get` y `set`.
---

### Relaciones entre clases
Las relaciones que implementé fue de la siguiente manera:  
- **Composición**:  
  - Un `Estudiante` contiene una lista de objetos `Materia`, es decir, un alumno tendrá una lista de materias.  
  - Una `Carrera` contiene una lista de objetos `Estudiante`, es decir, que una carrera tendrá varios estudiantes.  
  - Opcionalmente, una `Universidad` contiene una lista de objetos `Carrera`, relacionaria una universidad con varias carreras (descartado por la consigna del práctico).
Estas relaciones las implementé utilizando la clase **`ArrayList`**, lo que permite manejar dinámicamente la cantidad de elementos sin necesidad de definir tamaños fijos de arreglo (Aún así defini la cantidad en App.java).  

---

### Validaciones en setters
Las validaciones que hice en los métodos `setter` fueron para asegurar que los datos ingresados sean coherentes antes de asignarlos a los atributos. por ej:  
- En `setEdad(int edad)`: se valida que la edad sea mayor que cero.
- En `setPromedio(double promedio)` y `setCalificacion(double calificacion)`: se controla que los valores estén dentro del rango válido (por ejemplo, entre 0 y 10).  
- En `setNombre(String nombre)` y `setApellido(String apellido)`: se verifica que no sean cadenas vacías (con IsEmpty) o nulas (null).

Gracias a estas validaciones, el programa evita inconsistencias y asegura que los objetos creados representen correctamente la información del dominio.
Como extra, me gustaria aclarar que podria pulirse más con un switch y tener mas libertad a la hora de crear mas objetos, pero no tuve tiempo.
