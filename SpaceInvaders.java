import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.animation.AnimationTimer;
import java.util.List;
import java.util.stream.Collectors;

public class SpaceInvaders extends Application {
   Pane root;
   Sprite player;
   private double t = 0;
   
   public class Sprite extends Rectangle {
      boolean dead = false;
      final String type;
      
      Sprite(int x, int y, int w, int h, String type, Color color) {
         super(w, h, color);
         this.type = type;
         setTranslateX(x);
         setTranslateY(y);
      }
      
      void moveLeft() {
         setTranslateX(getTranslateX() - 5);
      }
      
      void moveRight() {
         setTranslateX(getTranslateX() + 5);
      }
      void moveUp() {
         setTranslateY(getTranslateY() - 5);
      }
      void moveDown() {
         setTranslateY(getTranslateY() + 5);
      }
   }
   
   private void shoot(Sprite who) {
      Sprite s = new Sprite((int) who.getTranslateX() + 20, (int) who.getTranslateY(), 5, 20, who.type + "bullet", Color.BLACK);
      root.getChildren().add(s);
   }
   
   private List<Sprite> sprites() {
      return root.getChildren().stream().map(n -> (Sprite)n).collect(Collectors.toList());
   }
   
   private void update() {
      t += 0.016;
   
      sprites().forEach(s -> {
         switch (s.type) {
            
            case "enemybullet":
               s.moveDown();
               if (s.getBoundsInParent().intersects(player.getBoundsInParent())) {
                  player.dead = true;
                  s.dead = true;
               }
               break;
               
            case "playerbullet":
               s.moveUp();
               
               sprites().stream().filter(e -> e.type.equals("enemy")).forEach(enemy -> {
                  if (s.getBoundsInParent().intersects(enemy.getBoundsInParent())) {
                     enemy.dead = true;
                     s.dead = true;
                  }
               });
               break;
               
            case "enemy":
               
               if (t > 2) {
                  if (Math.random() < 0.3) {
                     shoot(s);
                  }
               }
               
               break;
         }
      });
      
      root.getChildren().removeIf(n -> {
         Sprite s = (Sprite) n;
         return s.dead;
      });
      
      if (t > 2) {
         t = 0;
      }
   }
   
   private void nextLevel() {
      for (int i = 0; i < 5; i++) {
         Sprite s = new Sprite(90 + i*100, 150, 30, 30, "enemy", Color.RED);
         root.getChildren().add(s);
      }
   }
   
   public void start(Stage stage) {
      root = new Pane();
      player = new Sprite(300, 750, 40, 40, "player", Color.BLUE);
      Scene scene = new Scene(root, 600, 800);
      
      scene.setOnKeyPressed(e -> {
         switch (e.getCode()) {
            case A:
               player.moveLeft();
               break;
            case D:
               player.moveRight();
               break;
            case SPACE:
               shoot(player);
               break;
         }
      });
      
      stage.setScene(scene);
      stage.setTitle("Space Invaders");
      
      root.getChildren().add(player);
      
      AnimationTimer timer = new AnimationTimer() {
         @Override
         public void handle(long now) {
            update();
         }
      };
      
      timer.start();
      nextLevel();
      
      
      stage.show();
   }
}