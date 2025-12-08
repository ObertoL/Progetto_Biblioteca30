package com.mycompany.progettogestionebiblioteca;

import gestioneCatalogo.Catalogo;
import gestioneCatalogo.Libro;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Classe App che contiene gli elementi principali dell'interfaccia
 */
public class App extends Application {

    /** Scena condivisa tra le diverse schermate dell'app. */
    private static Scene scene;

    /**
     * @brief Inizializza e avvia la schermata principale dell'applicazione
     */
    @Override
    public void start(Stage stage) throws IOException {;}

    /** 
     * @brief Cambia la schermata visualizzata mantenendo la stessa Scene 
     */
    static void setRoot(String fxml) throws IOException {;}

    /**
     * @brief Carica un file FXML e lo convere in componenti JavaFX
     */
    private static Parent loadFXML(String fxml) throws IOException {;}

    /**
     * @brief Main dell'applicazione
     */
    public static void main(String[] args) {;}
}