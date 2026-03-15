import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import java.util.Map;
import java.util.HashMap;

public class First2DGame extends Application {

   private enum Action {
      ATTACK, CHARGE, BLOCK;
      
      private static final Map<Action, Action> winMap = new HashMap<>();
      
      static {
         winMap.put(ATTACK, CHARGE);
         winMap.put(CHARGE, BLOCK);
         winMap.put(BLOCK, ATTACK);
      }
      
      ActionResult checkAgainst(Action other) {
         if (this == other)
            return ActionResult.DRAW;
            
         return winMap.get(this) == other ? ActionResult.WIN : ActionResult.LOSE;
      }
   }
   
   private enum ActionResult {
      WIN, LOSE, DRAW
   }
   
   private static class Char {
      int hp;
      int attackPower;
      int chargePower;
      int blockPower;
      
      public Char(int hp, int attackPower, int chargePower, int blockPower) {
         this.hp = hp;
         this.attackPower = attackPower;
         this.chargePower = chargePower;
         this.blockPower = blockPower;
      }
      
      int calcDamage(Action action) {
         switch (action) {
            case ATTACK:
               return attackPower;
            case CHARGE:
               return chargePower;
            case BLOCK:
               return blockPower;
         }
         
         throw new AssertionError("Unknown action: " + action);
      }
      
      @Override
      public String toString() {
         return String.format("HP: %d", hp);
      }
   }
   
   private Char player = new Char(100, 15, 20, 5);
   private Char ai = new Char(100, 10, 30, 8);
   
   private TextArea output = new TextArea();

      
   private void checkHp() {
      if (player.hp <= 0 || ai.hp <= 0)
         output.appendText("Game Over");
   }
   private void makeMove(Action userAction) {
      Action aiAction = makeAIMove();
      
      ActionResult result = userAction.checkAgainst(aiAction);
      
      if (result == ActionResult.DRAW) {
         output.appendText("Draw\n");
      } else if (result == ActionResult.WIN) {
         
         int dmg = player.calcDamage(userAction);
         ai.hp -= dmg;
         
         output.appendText("Player deals " + dmg + " to AI\n");
         updateInfo();
         
      } else {
         
         int dmg = ai.calcDamage(aiAction);
         player.hp -= dmg;
      
         output.appendText("AI deals " + dmg + " to Player\n");
         updateInfo();
         
      }
   }
   
   private void updateInfo() {
      output.appendText("Player: " + player + ", AI: " + ai + "\n");
   }
   
   private Action makeAIMove() {
      return Action.values()[(int) (Math.random() * Action.values().length)];
   }
   
   public void start(Stage stage) {
      VBox root = new VBox();
      Scene scene = new Scene(root, 600, 400);
      stage.setScene(scene);
      stage.setTitle("2D Game");
      
      Button btnAttack = new Button("Attack");
      btnAttack.setOnAction(e -> makeMove(Action.ATTACK));
      Button btnCharge = new Button("Charge");
      btnCharge.setOnAction(e -> makeMove(Action.CHARGE));
      Button btnBlock = new Button("Block");
      btnBlock.setOnAction(e -> makeMove(Action.BLOCK));
      
      updateInfo();
      checkHp();
      
      root.getChildren().addAll(btnAttack, btnCharge, btnBlock, output);
      stage.show();
   }
}