// Cristobal Hernandez Oscar 
// Grupo: 2809
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ventana extends JFrame implements ActionListener{          //implementar la interfaz con el action xd
    int ancho, alto;
    JTextField txtEdad;
    JButton btnAceptar;
    JPanel panelBotones;
   
    public ventana(){
        ancho = 500;
        alto=300;
        setTitle("Mi Ventana");
        setSize(ancho, alto);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        panelBotones = new JPanel();
        txtEdad = new JTextField(5);
        btnAceptar = new JButton("Ingresa tu Edad");
       
        btnAceptar.addActionListener(this);
               
        panelBotones.add(txtEdad);
        panelBotones.add(btnAceptar);
       
       
        add(panelBotones);
    }
   
   public static void main(String[] args) {
        ventana v = new ventana();
        v.setVisible(true);
        //JOptionPane.showMessageDialog(null,"Hola");
    }  

   @Override
public void actionPerformed(ActionEvent e) {                                        //ActionEvent es para llamar al evento
    try {
        int edad = Integer.parseInt(txtEdad.getText());

        if (edad >= 18) {
            JOptionPane.showMessageDialog(this, "Eres mayor de edad");
        } else {
            JOptionPane.showMessageDialog(this, "Eres menor de edad");
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Por favor ingresa un número válido");
    }
}

}
// import java.awt.event.ActionEvent;
//  Importa la clase ActionEvent, que representa el evento que ocurre cuando presionas un botón.