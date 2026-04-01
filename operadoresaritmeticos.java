import java.util.Scanner;

public class operadoresaritmeticos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        float numero1, numero2, suma, resta, mult, div, resto;

        System.out.println("Digite 2 numeros: ");
        numero1 = entrada.nextFloat();
        numero2 = entrada.nextFloat();

        suma = numero1 + numero2;
        resta = numero1-numero2;
        mult = numero1 * numero2;
        div = numero1/numero2;
        resto = numero1%numero2;

        System.out.println("Suma es: "+suma);
        System.out.println("Resta: "+resta);
        System.out.println("multiplicacion: "+mult);
        System.out.println("division: "+div);
        System.out.println("el resto es: "+resto);



    }
}
