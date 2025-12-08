package com.mycompany.progettogestionebiblioteca;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.fxml.FXML;
import java.io.IOException;

import gestioneCatalogo.*;
import gestioneStudenti.*;
/**
 * Classe che gestisce il controller legato ad un'interfaccia, cioè la classe che lega l'interfaccia alle funzioni per accedere
 * alle 3 interfacce: 'Gestisci studenti', 'Gestisci catalogo' e 'Gestisci prestiti'
 */
public class SchermataInizialeController implements Initializable {
	/** Pulsante per accedere alla sezione 'Gestisci catalogo' */
	@FXML
	private Button gestisciCatalogoBTN;
	    
	/** Pulsante per accedere alla sezione 'Gestisci prestiti' */
        @FXML
	private Button gestisciPrestitiBTN;
	    
	/** Pulsante per accedere alla sezione 'Gestisci studenti' */
	@FXML
	private Button gestisciStudentiBTN;
	    	
	/**
	 * @brief Funzione per accedere alla sezione 'Gestisci catalogo'
	 * 
	 * Alla pressione del pulsante con id gestisciCatalogoBTN, si apre una nuova finestra dove
	 * l'utente può visualizzare e gestire le informazioni dei libri registrati nel catalogo
	 */
	@FXML
	private void handleGestisciCatalogo() {;}
	    
	/**
	 * @brief Funzione per accedere alla sezione 'Gestisci prestiti'
	 * 
	 * Alla pressione del pulsante con id gestisciPrestitiBTN, si apre una nuova finestra dove
	 * l'utente può visualizzare e gestire le informazioni dei prestiti
	 */
	@FXML
	private void handleGestisciPrestiti() {;}
	    
	/**
	 * @brief Funzione per accedere alla sezione 'Gestisci studenti'
	 * 
	 * Alla pressione del pulsante con id gestisciStudentiBTN, si apre una nuova finestra dove
	 * l'utente può visualizzare e gestire le informazioni degli studenti
	 */
	@FXML
	private void handleGestisciStudenti() {;}
	/**
	 * @brief Funzione che inizializza la schermata iniziale dell'app
	 * 
	 * Funzione che viene chiamata quando si avvia l'app e mostra all'utente 3 pulsanti per 3 opzioni per accedere alle sezioni
	 * principali: 'Gestisci studenti', 'Gestisci catalogo' e 'Gestisci prestiti'
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {;}
}
