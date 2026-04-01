package clasesyobjetos.java;

import javax.swing.JOptionPane;

public class Operacion {

    //atributos

    int numero1;
    int numero2;
    int suma;
    int resta;
    int multi;
    float div;

    //metodos

    public void leernumeros(){
        numero1 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
    }

    public void sumar(){
        suma = numero1 + numero2;
        
    }

    public void resta(){
        resta = numero1 - numero2;
        
    }
    public void multiplicacion(){
        multi = numero1 * numero2;
        
    }
    public void division(){
        div = numero1/numero2;
        
    }

    public void mostrarresultado(){

        System.out.println("la suma es: "+suma);
        System.out.println("la resta es: "+resta);
        System.out.println("la multiplicaion es: "+multi);
        System.out.println("la division es: "+div);
    }


}
