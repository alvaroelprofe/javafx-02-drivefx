package es.dam.fx;
import javafx.application.*;
import javafx.animation.*;
import javafx.beans.binding.*;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.concurrent.*;
import javafx.fxml.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.canvas.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Launcher extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override public void start(Stage stage) throws Exception {
        CarModel car = new CarModel();
        Pane area = new Pane();
        area.setPrefSize(720, 430);
        area.setMinSize(720, 430);
        area.setMaxSize(720, 430);
        area.setStyle("-fx-background-color:#3c4651;");
        Rectangle island = new Rectangle(175, 105, 370, 220);
        island.setFill(Color.DARKSEAGREEN);
        area.getChildren().add(island);
        for (double[] r:new double[][] {
            {
                610, 330, 90, 80
            }, {
                610, 20, 90, 65
            }, {
                20, 20, 80, 65
            }
        }) {
            Rectangle cp = new Rectangle(r[0], r[1], r[2], r[3]);
            cp.setFill(Color.color(1,.8, 0,.3));
            area.getChildren().add(cp);
        }
        Rectangle sprite = new Rectangle(28, 16, Color.TOMATO);
        sprite.setArcWidth(8);
        sprite.setArcHeight(8);
        area.getChildren().add(sprite);
        DoubleProperty speed = new SimpleDoubleProperty(), time = new SimpleDoubleProperty();
        IntegerProperty laps = new SimpleIntegerProperty();
        BooleanProperty paused = new SimpleBooleanProperty(false);
        Label v = new Label(), t = new Label(), l = new Label(), state = new Label();
        v.textProperty().bind(speed.asString("Velocidad: %.0f u/s"));
        t.textProperty().bind(time.asString("Tiempo: %.1f s"));
        l.textProperty().bind(laps.asString("Vueltas: %d"));
        state.textProperty().bind(Bindings.when(paused).then("PAUSA").otherwise("En marcha"));
        ComboBox<String> type = new ComboBox<>(FXCollections.observableArrayList("Urbano", "Deportivo"));
        type.setValue("Urbano");
        type.setFocusTraversable(false);
        Button reset = new Button("Reiniciar");
        reset.setFocusTraversable(false);
        Runnable render = () -> {
            sprite.setLayoutX(car.x - 14);
            sprite.setLayoutY(car.y - 8);
            sprite.setRotate(car.heading);
            speed.set(car.speed);
            time.set(car.elapsed);
            laps.set(car.laps);
        };
        reset.setOnAction(e -> {
            car.reset();
            render.run();
        });
        VBox root = new VBox(10, new HBox(12, type, reset, v, t, l, state), area);
        root.setPadding(new Insets(12));
        render.run();
        Scene scene = new Scene(root, 760, 510);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("DriveFX");
        stage.setScene(scene);
        stage.show();
        // TODO: registrar pulsaciones y liberaciones en un EnumSet, limpiar al perder foco.
        // TODO: AnimationTimer que llame a car.step con delta time, actualice render y gestione pausa.
        // TODO: Escape y R; conectar selección de vehículo a velocidad máxima.
    }
}
