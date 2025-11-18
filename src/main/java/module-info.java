module com.example.collage_auto_parts {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;
    requires java.desktop;


    opens com.example.collage_auto_parts to javafx.fxml;
    exports com.example.collage_auto_parts;

    // Add this line to allow JavaFX to access your Model class via reflection
    opens com.example.collage_auto_parts.model to javafx.base;
}