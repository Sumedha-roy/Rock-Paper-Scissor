import java.util.Random;

public class RockPaperScissor {
    //all the choices that a computer can choose
    private static final String[] computerChoices={"Rock","Paper","Scissor"};
    public String getComputerChoice(){
        return computerChoice;
    }
    public int getComputerScore(){
        return computerScore;
    }
    public int getPlayerScore(){
        return playerScore;
    }

    //store the computer choice so that we can retrieve the value and display it to the frontend
    private String computerChoice;
    //store the score so that we can retrieve the values and display it
    private int computerScore,playerScore;
    // use of generate a random number to Randomly choose an option for the computer
    private Random random;
    //constructor - to initialize random obj
    public RockPaperScissor(){
        random=new Random();
    }
    //call this method to playing rock paper scissor
    //playerChoice -is the choice made by the player(i.e. rock,paper, or scissor)
    //this method will return the result of the game(i.e. computer win,player win, draw)
    public String playRockPaperScissor(String playerchoice ) {
        //generate computer choice
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];
        //will contain the returning message indicating the result of the game.
        String result;
        //elevate the winner
        if (computerChoice.equals("Rock")) {
            if (playerchoice.equals("Paper")) {
                result = "Player win";
                playerScore++;
            } else if (playerchoice.equals("Scissor")) {
                result = "Computer win";
                computerScore++;

            } else {
                result = "Draw";
            }
        }else if(computerChoice.equals("Scissor")) {
            if (playerchoice.equals("Rock")) {
                result = "Player win";
                playerScore++;
            } else if (playerchoice.equals("Paper")) {
                result = "Computer win";
                computerScore++;

            } else {
                result = "Draw";
            }
        }else{
            if (playerchoice.equals("Scissor")) {
                result = "Player win";
                playerScore++;
            } else if (playerchoice.equals("Rock")) {
                result = "Computer win";
                computerScore++;

            } else {
                result = "Draw";
            }
        }
        return result;
    }
}
