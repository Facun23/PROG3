import java.util.Scanner;

import javax.swing.JOptionPane;

public class condejercicio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, resto;

        numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero: "));

        resto = numero%10;

        if (resto == 0) {
            JOptionPane.showMessageDialog(null, "El numero " +numero+" es multiplo de 10");
        }else{
            JOptionPane.showMessageDialog(null, "el numero "+numero+" sno es multiplo de 10");
        }




    }
}

