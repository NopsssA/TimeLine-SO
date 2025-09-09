package Controls;

import Model.Eventos;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.util.Duration;
import javafx.scene.control.ScrollPane;

import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;

public class TimeController{
    @FXML
    private ScrollPane scrollPane;

    @FXML
    private HBox timelineContainer;

    @FXML
    public void initialize() {
        cargarEventos();
    }

    private void cargarEventos() {
        try {
            // Leer JSON en recursos
            Type listType = new TypeToken<List<Eventos>>() {
            }.getType();
            List<Eventos> eventos = new Gson().fromJson(
                    new InputStreamReader(getClass().getResourceAsStream("/eventos.json")),
                    listType);
            for (Eventos evento : eventos) {
                VBox card = crearCard(evento);
                timelineContainer.getChildren().add(card);

                // Animación Fade al aparecer
                FadeTransition ft = new FadeTransition(Duration.seconds(1), card);
                ft.setFromValue(0);
                ft.setToValue(1);
                ft.play();
            }

            // scroll horizontal
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private VBox crearCard(Eventos evento) {
        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream(evento.getImagen())));
        imageView.setFitWidth(200);
        imageView.setPreserveRatio(true);

        Label lblTitulo = new Label(evento.getTitulo());
        lblTitulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        lblTitulo.setWrapText(true);
        lblTitulo.setMaxWidth(200);

        Label lblDescripcion = new Label(evento.getDescripcion());
        lblDescripcion.setWrapText(true);
        lblDescripcion.setStyle("-fx-font-size: 16px;");
        lblDescripcion.setMaxWidth(200);

        VBox card = new VBox(13, imageView, lblTitulo, lblDescripcion);
        card.setPrefWidth(220);
        card.setStyle("""
        -fx-background-color: #e6f2ff;
        -fx-border-color: #808080;
        -fx-border-radius: 10;
        -fx-background-radius: 10;
        -fx-padding: 10;
        -fx-effect: dropshadow(gaussian, #d9d9d9, 8, 0, 0, 2);
    """);

        return card;
    }
}
