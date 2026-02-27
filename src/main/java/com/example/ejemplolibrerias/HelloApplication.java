package com.example.ejemplolibrerias;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Importaciones
import org.controlsfx.control.textfield.TextFields;
import org.kordamp.ikonli.javafx.FontIcon;
import com.dlsc.formsfx.model.structure.Field;
import com.dlsc.formsfx.model.structure.Form;
import com.dlsc.formsfx.model.structure.Group;
import com.dlsc.formsfx.view.renderer.FormRenderer;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        // --- IKONLI ---
        FontIcon icon = new FontIcon("fas-cog");

        // --- BOOTSTRAPFX ---
        Button btn = new Button(" Registrar", icon);
        btn.getStyleClass().setAll("btn", "btn-primary");

        // --- CONTROLSFX ---
        TextField txt = new TextField();
        txt.setPromptText("Materia...");
        TextFields.bindAutoCompletion(txt, "Tópicos Avanzados", "Cálculo Integral", "Ecuaciones Diferenciales");

        // --- FORMSFX ---
        Form miFormulario = Form.of(
                Group.of(
                        Field.ofStringType("")
                                .label("Usuario: Rene Servin")
                                .placeholder("Ingresa datos")
                )
        );
        FormRenderer renderer = new FormRenderer(miFormulario);

        // Layout unificado
        VBox root = new VBox(20, renderer, txt, btn);
        root.setPadding(new Insets(30));

        Scene scene = new Scene(root, 450, 450);


        scene.getStylesheets().add("org/kordamp/bootstrapfx/bootstrap.css");

        stage.setTitle("Tarea: Rene Servin Cansino - 4 Librerías");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}