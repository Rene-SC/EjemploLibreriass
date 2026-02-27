module com.example.ejemplolibrerias {
    // Módulos base de JavaFX
    requires javafx.controls;
    requires javafx.fxml;


    // Librerías externas de tu investigación
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires org.kordamp.ikonli.javafx;

    // Este es vital para que no te marque error el icono de la tuerca (cog)
    requires org.kordamp.ikonli.fontawesome5;

    // Esto permite que JavaFX pueda abrir y mostrar tus ventanas
    opens com.example.ejemplolibrerias to javafx.fxml;
    exports com.example.ejemplolibrerias;
}