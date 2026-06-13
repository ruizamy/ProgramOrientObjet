package hitspoo;

/**
 *
 * @author Angelica Ruiz Rivera
 */

public class Persona {
    //ATRIBUTOS
    private String nombre;
    private String apellido;
    int edad;
    private char genero;
    
    //CONSTRUCTOR
    public Persona(String _nombre, String _apellido, int _edad, char _genero){
        this.nombre = _nombre;
        this.apellido = _apellido;
        this.edad = _edad;
        this.genero = _genero;
    }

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
    
    public void imprimir(){
        System.out.println("El nombre es: " + getNombre() + " " + getApellido());
        System.out.println("Su edad es: " + getEdad());
        System.out.println("Pertenece al genero " + getGenero());
    }
}