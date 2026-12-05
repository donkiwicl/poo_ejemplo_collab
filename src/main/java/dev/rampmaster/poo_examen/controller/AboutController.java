package dev.rampmaster.poo_examen.controller;

import dev.rampmaster.poo_examen.Navegador;
import javafx.fxml.FXML;

public class AboutController {
    public void configurar(){

    }

    @FXML
    public void onBack(){
        MainController controller = Navegador.navegar("main-view.fxml","Control de Examenes");
        controller.configurar();
    }
}
