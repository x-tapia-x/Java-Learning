package repaso_Excepciones;

import java.util.Scanner;

//Definición de excepción propia
class EdadNegativaException extends Exception {
 public EdadNegativaException(String mensaje) {
     super(mensaje);
 }
}

public class ejer_41 {
	static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            int edad = pedirEdad();
            System.out.println("Edad introducida: " + edad);
        } catch (EdadNegativaException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: No es un número válido");
        }
    }

    public static int pedirEdad() throws EdadNegativaException {
        System.out.print("Introduce tu edad: ");
        int edad;
        edad = Integer.parseInt(sc.nextLine());
        if (edad < 0) {
            throw new EdadNegativaException("La edad no puede ser negativa");
        }
        return edad;
    }

}
