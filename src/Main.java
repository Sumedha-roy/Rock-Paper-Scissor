import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                //instantiate a Rock_Papper_Scissor object
                Rock_Paper_Scissor_GUI rps = new Rock_Paper_Scissor_GUI();
                //display the GUI
                rps.setVisible(true);
                //to resize the window
                rps.setResizable(false);

            }
        });
    }
}