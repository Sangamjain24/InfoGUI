import javax.swing.JOptionPane;

public class GUIintro {
    public static void main(String[] args) {

        String name =JOptionPane.showInputDialog("Enter Your Name");
        JOptionPane.showMessageDialog(null, "Hello " +name);

        int age = Integer.parseInt(JOptionPane.showInputDialog("Enter Your Age"));
        JOptionPane.showMessageDialog(null, "you are " +age+" years old");

        Double height = Double.parseDouble(JOptionPane.showInputDialog("Enter Your height in cm"));
        JOptionPane.showMessageDialog(null, "your height is " +height);

        Double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Your salary"));
        JOptionPane.showMessageDialog(null, "your salary is " +salary);

         
    }
    
}
