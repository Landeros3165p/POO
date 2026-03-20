module utez.edu.mx.exams {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens utez.edu.mx.exams to javafx.fxml;
    exports utez.edu.mx.exams;
}