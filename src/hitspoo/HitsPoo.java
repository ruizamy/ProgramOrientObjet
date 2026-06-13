package hitspoo;
import java.util.Scanner;
/**
 *
 * @author Angelica Ruiz Rivera
 */
public class HitsPoo {

    public static void main(String[] args) {
        //para preguntarle cuantas personas va crear 
        Scanner entrada = new Scanner(System.in);
        System.out.print("¿Cuantas personas desea registrar?: ");
        int cant = entrada.nextInt();
        entrada.nextLine();                         //Limpiar la memoria
        
        Persona[] usuarios = new Persona[cant];     // Crear arreglo
        for (int i = 0; i < usuarios.length; i++) {     // Capturar datos
            System.out.println("\nUSUARIO " + (i + 1));
            System.out.print("Nombre: ");
            String nombre = entrada.nextLine();
            System.out.print("Apellido: ");
            String apellido = entrada.nextLine();
            System.out.print("Edad: ");
            int edad = entrada.nextInt();
            System.out.print("Genero (M o F): ");
            char genero = entrada.next().charAt(0);
            entrada.nextLine();                         // Limpiar buffer
            
            usuarios[i] = new Persona(
                    nombre,
                    apellido,
                    edad,
                    genero
            );
        }
        // para hacer los cambio en los atributos es ecesario quitar el private en la clase persona
            usuarios[1].setEdad(55);
            usuarios[0].setEdad(80);

        System.out.println("\nLISTA DE PERSONAS");
        System.out.println("====================");
        for (Persona est : usuarios) {
            est.imprimir();
            System.out.println("-------------------");
        }
    }
    
}
