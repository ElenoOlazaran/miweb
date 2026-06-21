
import java.util.Scanner;

public class archivo2 {
    public static void main(String[] args) {
        Scanner k = new Scanner();

        String nombre;
        String apellidoPaterno;
        int edad;
        
        System.err.println("Llena los siguientes campos...");
        System.err.print ("Nombre:");
        nombre = k.nextLine();
        System.err.print ("Apellido_P:");
        apellidoPaterno = k.nextLine();
        System.err.print ("Edad:");
        edad = k.nextInt();
        System.err.println("-------------------");


        
        /*String nombre = "Juan";
        String apellidoP = "Perez";
        int edad = 21;*/
        System.err.println("ESTOS SON TUS DATOS:");
        System.err.println("Nombre:" + nombre);
        System.err.println("Apellido_P:" + apellidoPaterno);
        System.err.println("Edad:" + edad);

    }
}