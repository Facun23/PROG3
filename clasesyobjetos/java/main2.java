package clasesyobjetos.java;

import javax.swing.JOptionPane;

public class main2 {
public static void main(String[] args) {


    String nombre; 

    nombre = JOptionPane.showInputDialog("Ingrese el nombre de la persona: ");

    Persona p1 = new Persona(nombre,67);
    Persona p2 = new Persona("46788652");

    p1.correr();
    p2.correr(100);
 }
}
