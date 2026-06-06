package hitspoo;

/**
 *
 * @author Angelica Ruiz Rivera
 */
public class Persona {
    //Atributos
    String nombre;
    String apellido;
    int edad;
    char genero;
    
    //Metodo constructor, despues de instanciar en la clase se debe definir el metodo
    
    public Persona(String _nombre, String _apellido, int _edad, char _genero){
        this.nombre = _nombre;
        this.apellido = _apellido;
        this.edad = _edad;
        this.genero = _genero;
    }
    
    //Metodo para imprimir en pantalla
    public void imprimir (){
        System.out.print("El nombre es: " + nombre + " " + apellido );
        System.out.println("Tiene: " + edad + " anios" );
        System.out.println("Pertenece al genero: " +  genero );
    }
    
}
