
package hitspoo;

/**
 *
 * @author Angelica Ruiz Rivera
 */

public class Profesor extends Persona {
    private String facultad;
    private String semillero; 
//Luego de establecer los nuevos atributos de la clase hija se establece el constructor
    //CONSTRUCTOR
    public Profesor(String nombre, String apellido, int edad, char genero, String facultad, String semillero){
        super(nombre, apellido, edad, genero);
        this.facultad =facultad;
        this.semillero = semillero;
    }
    
        //Metodo para imprimir en pantalla
    public void imprimir(){
        System.out.print("El nombre es: " + getNombre() + " " + getApellido() );
        System.out.println("Tiene: " + getEdad() + " anios" );
        System.out.println("Pertenece al genero: " +  getGenero() );
        System.out.println("Pertenece a la Facultad de: " +  facultad );
        System.out.println("Orienta el semilleto de: " +  semillero );
    }
}
