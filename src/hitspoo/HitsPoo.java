package hitspoo;


import java.util.Scanner;

/**
 * @author Angelica Ruiz Rivera
 */
public class HitsPoo {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("¿Cuantos usuarios desea registrar?: ");
        int cant = entrada.nextInt();
        entrada.nextLine();                             // Limpiar la memoria
        
        Persona[] usuarios = new Persona[cant];         // Crear arreglo
        for (int i = 0; i < usuarios.length; i++) {
            System.out.println("\nUSUARIO " + (i + 1));
            System.out.println("1. Persona");
            System.out.println("2. Estudiante");
            System.out.println("3. Profesor");
            System.out.println("4. Empleado");
            System.out.print("Seleccione una opción: ");
            int opc = entrada.nextInt();
            entrada.nextLine();

            // Capturar datos
            System.out.print("Nombre: ");
            String nombre = entrada.nextLine();
            System.out.print("Apellido: ");
            String apellido = entrada.nextLine();
            System.out.print("Edad: ");
            int edad = entrada.nextInt();
            System.out.print("Genero (M o F): ");
            char genero = entrada.next().charAt(0);
            entrada.nextLine();                         // Limpiar buffer
            
            if(opc == 1){
                usuarios[i] = new Persona(
                    nombre,
                    apellido,
                    edad,
                    genero
                );
            }else if(opc == 2){
                    System.out.print("Programa: ");
                    String programa = entrada.nextLine();

                    System.out.print("Semestre: ");
                    int semestre = entrada.nextInt();
                    entrada.nextLine();
                
                    usuarios[i] = new Estudiante(
                        nombre,
                        apellido,
                        edad,
                        genero,
                        programa,
                        semestre
                    );
            }else if(opc == 3){
                    System.out.print("Facultad: ");
                    String facultad = entrada.nextLine();

                    System.out.print("Semillero: ");
                    String semillero = entrada.nextLine();
                    entrada.nextLine();
                
                    usuarios[i] = new Profesor(
                        nombre,
                        apellido,
                        edad,
                        genero,
                        facultad,
                        semillero
                    );
            }else if(opc == 4){
                    System.out.print("Cargo: ");
                    String cargo = entrada.nextLine();

                    System.out.print("Salario: ");
                    int salario = entrada.nextInt();
                    entrada.nextLine();
                
                    usuarios[i] = new Empleado(
                        nombre,
                        apellido,
                        edad,
                        genero,
                        cargo,
                        salario
                    );
                }else {
                System.out.println("Opción no válida. Se guardará como Persona básica.");
                usuarios[i] = new Persona(nombre, apellido, edad, genero);
            }
    } 
        System.out.println("\nLISTA DE USUARIOS");
        System.out.println("====================");
        for (Persona est : usuarios) {
            est.imprimir();
            System.out.println("-------------------");
        }
    }
}