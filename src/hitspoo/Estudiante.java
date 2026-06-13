
package hitspoo;

/**
 *
 * @author Angelica Ruiz Rivera
 */
public class Estudiante extends Persona {
    private String programa;
    private int semestre; 
//Luego de establecer los nuevos atributos de la clase hija se establece el constructor
    //CONSTRUCTOR
    public Estudiante(String nombre, String apellido, int edad, char genero, String programa, int semestre){
        super(nombre, apellido, edad, genero);
        this.programa =programa;
        this.semestre = semestre;
    }
    
        //Metodo para imprimir en pantalla
    public void imprimir(){
        System.out.print("El nombre es: " + getNombre() + " " + getApellido() );
        System.out.println("Tiene: " + getEdad() + " anios" );
        System.out.println("Pertenece al genero: " +  getGenero() );
        System.out.println("Pertenece al Programa: " +  programa );
        System.out.println("Pertenece al Semestre: " +  semestre );
    }
}

