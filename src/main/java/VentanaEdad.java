/**
 *
 * @author Karen Ariana Marquez Lopez
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaEdad extends JFrame implements ActionListener{
    JTextField txtEdad;
    JButton btnAceptar;
    JPanel panel01;
   
    public VentanaEdad(){
        setTitle("Mayor o Menor de Edad");
        setSize(400,200);
        setDefaultCloseOperation(3);
               
        txtEdad = new JTextField(5);
        btnAceptar = new JButton("Verificar Edad");
        btnAceptar.addActionListener(this);
       
        panel01 = new JPanel();
       
        panel01.add(txtEdad);
        panel01.add(btnAceptar);
       
        add(panel01);
        setVisible(true);
    }
   
    public static void main(String[] args) {
        VentanaEdad v = new VentanaEdad();        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String edadTexto = txtEdad.getText();
       
        int edad = Integer.parseInt(edadTexto);
       
        if(edad >= 18){
            JOptionPane.showMessageDialog(null, "Eres mayor de edad");
        }else{
            JOptionPane.showMessageDialog(null, "Eres menor de edad");
        }
    }
}
