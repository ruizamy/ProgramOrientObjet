package hitspoo;

/**
 *
 * @author Angelica Ruiz Rivera
 */

public class Empleado extends Persona {
    private String cargo;
    private int salario; 
//Luego de establecer los nuevos atributos de la clase hija se establece el constructor
    //CONSTRUCTOR
    public Empleado(String nombre, String apellido, int edad, char genero, String cargo, int salario){
        super(nombre, apellido, edad, genero);
        this.cargo =cargo;
        this.salario = salario;
    }
    
        //Metodo para imprimir en pantalla
    public void imprimir(){
        System.out.print("El nombre es: " + getNombre() + " " + getApellido() );
        System.out.println("Tiene: " + getEdad() + " anios" );
        System.out.println("Pertenece al genero: " +  getGenero() );
        System.out.println("Su cargo actual es: " +  cargo );
        System.out.println("Devenga la suma de: " +  salario );
    }
}
