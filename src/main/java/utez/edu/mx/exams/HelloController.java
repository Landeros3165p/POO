package utez.edu.mx.exams;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Circle;

public class HelloController {
    @FXML
    private Circle circulo;
    @FXML
    private Polygon Triangulo ;

    @FXML
    protected void onTriangulo() {

        Triangulo.setVisible(true);

    }
    @FXML
    protected void onCirculo() {

        circulo.setVisible(true);

    }
}
