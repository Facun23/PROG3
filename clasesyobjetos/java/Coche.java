package clasesyobjetos.java;

import javax.print.DocFlavor.STRING;

public class Coche {
String color;
String Marca;
int km;
String nigger;

public static void main(String[] args) {
   Coche coche1 = new Coche();

   coche1.color = "blanco";
   coche1.Marca = "Ford";
   coche1.km = 0;   

   System.out.println("La marca del coche es: "+coche1.Marca);
   System.out.println("El color del coche es: "+coche1.color);
   System.out.println("El kilometraje del coche es: "+coche1.km);

 }

}
