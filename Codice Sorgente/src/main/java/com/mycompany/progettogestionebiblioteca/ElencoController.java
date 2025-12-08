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
import javafx.scene.control.ListView;
import java.util.ArrayList;

import gestioneStudenti.*;
import javafx.collections.FXCollections;

/**
 * Classe che gestisce il controller legato ad un'interfaccia, cioè la classe che lega l'interfaccia alle funzioni codificate.
 */
public class ElencoController implements Initializable {

 	/** Pulsante per registrare un nuovo studente*/
	@FXML
	public Button registraNuovoStudenteBTN; 
 	/** Pulsante per modificare i dati di uno studente*/
	@FXML
	public Button modificaDatiBTN; 
 	/** Pulsante per eliminare i dati di uno studente*/
	@FXML
	public Button eliminaDatiBTN; 
 	/** Pulsante per cercare uno studente o gli studenti che corrispondono ai criteri di ricerca */
	@FXML
	public Button ricercaStudenteBTN; 
 	/** Pulsante per tornare alla schermata iniziale dell'App*/
	@FXML
	public Button indietroBTN; 
	/** Lista che mostra l'elenco degli studenti registrati nel sistema*/
	@FXML
	public ListView<Elenco> elencoStudentiList; 

	/**
	 * @brief Funzione che si attiva alla pressione del pulsante con ID = registraNuovoStudenteBTN
	 * 
	 * Alla pressione del pulsante con id registraNuovoStudenteBTN, apre una nuova finestra dove è permesso all'utente di registrare
	 * un nuovo studente inserendo nome, cognome, matricola e email.
	 */
	@FXML
	private void handleRegistraNuovoStudente() {;}
	/**
	 * @brief Funzione che si attiva alla pressione del pulsante con ID = modificaDatiBTN
	 * 
	 * Alla pressione del pulsante con id = modificaDatiBTN, apre una nuova finestra dove è permesso all'utente di modificare
	 * i dati relativi ad uno studente registrato
	 */
	@FXML
	private void handleModificaDati() {
	};
	/**
	 * @brief Funzione che si attiva alla pressione del pulsante con ID = eliminaDatiBTN
	 * 
	 * Alla pressione del pulsante con id = eliminaDatiBTN, apre una nuova finestra dove è permesso all'utente di eliminare
	 * uno studente registrato dal sistema
	 */
	@FXML
	private void handleEliminaDati() {
	};
	/**
	 * @brief Funzione che si attiva alla pressione del pulsante con ID = ricercaStudenteBTN
	 * 
	 * Alla pressione del pulsante con id = ricercaStudenteBTN, apre una nuova finestra dove è permesso all'utente di cercare
	 * lo studente o gli studenti che corrispondono ai criteri di ricerca inseriti
	 */
	@FXML
	private void handleRicercaStudente() {
	};
	/**
	 * @brief Funzione che si attiva alla pressione del pulsante con ID = indietroBTN
	 * 
	 * Alla pressione del pulsante con id = indietroBTN, l'interfaccia ritorna alla schermata iniziale dove l'utente può scegliere
	 * se accedere alla sezione 'Gestisci studenti', 'Gestisci catalogo' o 'Gestisci prestiti'
	 */
	@FXML
	public void handleIndietroBTN(){;}
	
	/**
	 * @brief Inizializza l'interfaccia per la gestione studente
	 * Funzione che viene chiamata alla pressione del pulsante 'Gestisci studenti' presente nella schermata iniziale, inizializza tutti i componenti dell'interfaccia
	 * 'Gestisci studenti'
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {;}	
}
