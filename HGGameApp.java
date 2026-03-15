import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

public class HGGameApp extends Application {
   public void start(Stage stage) throws IOException {
      Parent root = FXMLLoader.load(getClass().getResource("HGGameScreen.fxml"));
      Scene scene = new Scene(root);
      stage.setScene(scene);
      stage.setTitle("Hang Man");
      stage.setResizable(false);
      stage.show();
   }
}