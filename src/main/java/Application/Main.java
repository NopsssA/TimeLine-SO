package Application;

//Paqueterias
import Utils.Paths;
import Utils.Reproductor;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Main extends Application{
    public static Main app;
    private Stage stageWindow;

    public static void main(String[] args) {
        launch();
    }


    @Override

    public void start(Stage stage) throws Exception {
        // Inicializa la aplicación y centra la ventana
        app = this;
        stageWindow = stage;

        Reproductor.getInstance().playBackgroundMusic();

        // Establece la escena inicial
        setScene(Paths.GESTIONAR_TIMELINE_VIEW);
        // Hace que no se pueda redimensionar la ventana
        stage.setResizable(false);

        stage.setOnCloseRequest(event -> {
            Reproductor.getInstance().dispose();
        });
    }
    public void setScene(String path) {
        // Carga la vista desde el archivo FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
        // Carga la vista y establece la escena
        try {
            // Carga el archivo FXML y establece la escena
            AnchorPane pane = loader.load();
            // crea una nueva escena con el pane cargado
            Scene scene = new Scene(pane);
            // Establece la escena en la ventana
            stageWindow.setScene(scene);
            // Hace que no se pueda redimensionar la ventana
            stageWindow.setResizable(false);
            // Establece un título para la ventana
            stageWindow.setTitle("Principal");
            // Muestra la ventana
            stageWindow.show();
        } catch (Exception e) {
            // Maneja la excepción si no se puede cargar el archivo FXML
            e.printStackTrace();
        }
    }
}
