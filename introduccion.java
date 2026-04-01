import java.util.Scanner;

public class introduccion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String cadena;

        System.out.println("Digite un nombre: ");
        cadena = entrada.nextLine();

        System.out.println("La cadena es: "+cadena);
    }
}
