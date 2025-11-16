import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Rock_Paper_Scissor_GUI extends JFrame implements ActionListener {
    //player button
    JButton rockButton,scissorButton,paperButton;
    //will display the choice of the computer
    JLabel computerChoice;
    // will display the score of the computer and player
    JLabel computerScoreLabel,playerScoreLabel;
    RockPaperScissor rockPaperScissor;

    public  Rock_Paper_Scissor_GUI(){
        //invoke jframe constructor and ddd title to the GUI
        super("Rock Paper Scissor");
        //set size of the GUI
        setSize(450,574);
        //set layout to null to disable layout management.so we can use absolute positing for the element
        //(i.e. setting x,y coordinates and width/height values)
        setLayout(null);
        //terminate the java virtual machine closing the GUI
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //load GUI in the center of the screen every time we run the application
        setLocationRelativeTo(null);
         rockPaperScissor = new RockPaperScissor();
        addGuiComponent();
    }
    private void addGuiComponent(){
        //create computer score label
        computerScoreLabel = new JLabel("Computer: 0");
            //set x,y coordinates and width/height values
        computerScoreLabel.setBounds(0, 43, 450, 30);
        computerScoreLabel.setFont(new Font("Dialog", Font.BOLD, 26));
        computerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(computerScoreLabel);
        //create computer choice
         computerChoice = new JLabel("?");
         computerChoice.setBounds(175,118,98,81);
         computerChoice.setFont(new Font("Dialog",Font.PLAIN,18));
         computerChoice.setHorizontalAlignment(SwingConstants.CENTER);
         computerChoice.setBorder(BorderFactory.createLineBorder(Color.BLACK));
         add(computerChoice);

         //create label for player score
        playerScoreLabel=new JLabel("Player: 0");
        playerScoreLabel.setBounds(0,317,450,30);
        playerScoreLabel.setFont(new Font("Dialog",Font.BOLD,25));
        playerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(playerScoreLabel);

        //rockButton
        rockButton=new JButton("Rock");
        rockButton.setBounds(40,387,105,81);
        rockButton.setFont(new Font("Dialog",Font.PLAIN,18));
        rockButton.addActionListener(this);
        add(rockButton);

        //ScissorButton
        scissorButton=new JButton("Scissor");
        scissorButton.setBounds(165,387,105,81);
        scissorButton.setFont(new Font("Dialog",Font.PLAIN,18));
        scissorButton.addActionListener(this);
        add(scissorButton);

        //paperButton
        paperButton=new JButton("Paper");
        paperButton.setBounds(290,387,105,81);
        paperButton.setFont(new Font("Dialog",Font.PLAIN,18));
        paperButton.addActionListener(this);
        add(paperButton);

    }
    private void showDialog(String message){
        JDialog resultDialog = new JDialog(this,"Result",true);
        resultDialog.setSize(227,124);
        resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        resultDialog.setResizable(false);

        JLabel resultLabel = new JLabel(message);
        resultLabel.setFont(new Font("Dialog",Font.BOLD,18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultDialog.add(resultLabel,BorderLayout.CENTER);

        //try Again button
        JButton tryAgainButton =new JButton("Try Again");
        tryAgainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                computerChoice.setText("?");
                resultDialog.dispose();
            }

        });
        resultDialog.add(tryAgainButton,BorderLayout.SOUTH);
        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //get player choice
        String playerChoice=e.getActionCommand().toString();

        //get computer choice
        String result=rockPaperScissor.playRockPaperScissor(playerChoice);

        //load computer choice
        computerChoice.setText(rockPaperScissor.getComputerChoice());

        //update Score
         computerScoreLabel.setText("Computer:" +rockPaperScissor.getComputerScore());
         playerScoreLabel.setText("Player: "+rockPaperScissor.getPlayerScore());

         showDialog(result);
    }
}
