package dev.rampmaster.poo_examen.controller;

import dev.rampmaster.poo_examen.Navegador;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {
    @FXML
    private Label welcomeText;

    public void configurar(){

    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onAbout(){
        AboutController controller = Navegador.navegar("about-view.fxml","Acerca de");
        controller.configurar();
    }
}
