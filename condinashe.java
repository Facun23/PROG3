import javax.swing.JOptionPane;

public class condinashe {
    public static void main(String[] args) {
        float horastrabajo, salario40, salariomas40;

        horastrabajo = Float.parseFloat(JOptionPane.showInputDialog("Ingrese la cantidad de horas trabajadas"));

        if (horastrabajo <= 40) {

            salario40 = horastrabajo * 16;
            JOptionPane.showMessageDialog(null, "Las horas de trabajo fueron: "+horastrabajo+" por lo tanto la paga es de: $"+salario40);
            
        }else{

            salariomas40 = (40*16) + ((horastrabajo-40) * 20);
            
            JOptionPane.showMessageDialog(null, "las horas de trabajo fueron: "+horastrabajo+" por lo tanto la paga es de: $"+salariomas40);

        }


    }
}
