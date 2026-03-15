import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.paint.Color;
import javafx.application.Platform;

public class MainGameController {
    String correctWord = "";
    String[] displayWord = {"___","___","___","___","___","___","___"};
    String badguesses = "";
    int incorrectGuesses = 0;
    boolean win = false;
    
    String[] wordList = {"ABANDON", "ABILITY", "BACKING", "CABBAGE", "DAIRIES", "DABBING", "EARNERS", "EARTHLY", "FABRICS", "FACTORY", "GAINFUL",
    "HACKING", "HACKSAW", "ICEBURG", "IDIOTIC", "JACKETS", "JACKPOT", "KARAOKE", "MACHINE", "MACRONS", "NAMETAG", "NAPKINS", "OATMEAL", "PACIFIC",
    "QUARTER", "RABBITS", "RACECAR", "SABBATH", "TABLOID", "VACCINE", "VACUUMS", "YAWNING"};
    
    @FXML
    public void initialize() {
      resetGame();
    }
    
    @FXML
    private Line body;

    @FXML
    private Button button;

    @FXML
    private Label guesses;

    @FXML
    private Circle head;

    @FXML
    private Line leftarm;
    
    @FXML
    private Button playAgainButton;
    
    @FXML
    private Button quitGame;
    
    @FXML
    private Label guesstext;
    
    @FXML
    private Label gameOverText;

    @FXML
    private Line leftleg;

    @FXML
    private Line rightarm;

    @FXML
    private Line rightleg;

    @FXML
    private TextField text;

    @FXML
    private Label word;
    
    @FXML
    void testGuess(ActionEvent event) {
         boolean found = false;
         char cguess = ' ';
         String ogguess = text.getText();
         String guess = ogguess.toUpperCase();
         if (correctWord.equals(guess)) {
            win = true;
            gameOver();
            return;
         }
         else if (guess.length() > 1) {
            System.out.println("Not a single Letter");
            incorrectGuesses += 1;
         }
         else if (guess.length() == 0) {
            System.out.println("Nothing in guess");
            return;
         }
         else {
            cguess = guess.charAt(0);
         }
         for(int i = 0; i < correctWord.length(); i++) {
            if (correctWord.charAt(i) == cguess) {
               displayWord[i] = String.valueOf(correctWord.charAt(i));
               found = true;
            }
         }
         if (!found && guess.length() < 2) {
            badguesses += cguess + ", ";
            incorrectGuesses += 1;
         }
         if (!String.join("", displayWord).contains("___")) {
            win = true;
            gameOver();
         }
         word.setText(String.join(" ", displayWord));
         guesses.setText(badguesses);
         text.setText("");
         switch (incorrectGuesses) {
            case 1:
               head.setVisible(true);
               break;
            case 2:
               body.setVisible(true);
               break;
            case 3:
               rightarm.setVisible(true);
               break;
            case 4:
               leftarm.setVisible(true);
               break;
            case 5:
               leftleg.setVisible(true);
               break;
            case 6:
               rightleg.setVisible(true);
               gameOver();
               break;
         }
       }
       
    @FXML
    void exitGame(ActionEvent event) {
      Platform.exit();
    }
    
    @FXML
    void playAgain(ActionEvent event) {
      resetGame();
    }
       
    void gameOver() {
      text.setVisible(false);
      button.setVisible(false);
      guesstext.setVisible(false);
      gameOverText.setVisible(true);
      playAgainButton.setVisible(true);
      quitGame.setVisible(true);
      word.setText(correctWord);
      if (win) {
         gameOverText.setText("You Win!");
         gameOverText.setTextFill(Color.GREEN);
      }
      else {
         gameOverText.setText("You Lose");
         gameOverText.setTextFill(Color.RED);
      }
    }
    
    void resetGame() {
      head.setVisible(false);
      body.setVisible(false);
      rightarm.setVisible(false);
      leftarm.setVisible(false);
      leftleg.setVisible(false);
      rightleg.setVisible(false);
      text.setVisible(true);
      button.setVisible(true);
      guesstext.setVisible(true);
      gameOverText.setVisible(false);
      playAgainButton.setVisible(false);
      quitGame.setVisible(false);
      text.setText("");
      guesses.setText("");
      win = false;
      incorrectGuesses = 0;
      badguesses = "";
      correctWord = "";
      displayWord = new String[]{"___","___","___","___","___","___","___"};
      String badguesses = "";
      int randomInt = 0;
      randomInt = (int)(Math.random() * wordList.length);
      correctWord = wordList[randomInt];
      word.setText(String.join(" ", displayWord));
    }
}
