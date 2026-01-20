import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ConnexionApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Création des champs
        Label titre = new Label("Connexion à GYLSI");
        TextField utilisateur = new TextField();
        utilisateur.setPromptText("Nom d'utilisateur");

        PasswordField motDePasse = new PasswordField();
        motDePasse.setPromptText("Mot de passe");

        Button connexion = new Button("Se connecter");

        Label message = new Label();

        connexion.setOnAction(e -> {
            String user = utilisateur.getText();
            String pass = motDePasse.getText();
            if(user.equals("admin") && pass.equals("1234")) {
                message.setText("Connexion réussie !");
            } else {
                message.setText("Identifiants incorrects !");
            }
        });

        VBox layout = new VBox(10, titre, utilisateur, motDePasse, connexion, message);
        layout.setStyle("-fx-padding: 20px; -fx-alignment: center;");

        Scene scene = new Scene(layout, 300, 250);
        primaryStage.setTitle("Page de Connexion");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
