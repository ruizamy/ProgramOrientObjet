package hitspoo;

/**
 *
 * @author Angelica Ruiz Rivera
 */
public class Persona {
    //Atributos
    private String nombre;
    private String apellido;
    private int edad;
    private char genero;
    
    //Metodo constructor, despues de instanciar en la clase se debe definir el metodo
    
    public Persona(String _nombre, String _apellido, int _edad, char _genero){
        this.nombre = _nombre;
        this.apellido = _apellido;
        this.edad = _edad;
        this.genero = _genero;
    }
//Para crear de manera automatica los get y set has clic derecho -inset code- getter y setter, luego seleecionas todos
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }
    
    public void imprimir() {
    System.out.println("Nombre: " + getNombre());
    System.out.println("Apellido: " + getApellido());
    System.out.println("Edad: " + getEdad());
    System.out.println("Genero: " + getGenero());
}
    
}
