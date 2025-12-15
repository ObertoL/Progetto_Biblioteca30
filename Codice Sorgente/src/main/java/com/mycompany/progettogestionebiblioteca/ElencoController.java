package com.mycompany.progettogestionebiblioteca;

import java.net.URL;
import java.io.IOException;
import java.util.ResourceBundle;
import java.util.ArrayList;
import java.util.Collections;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.FXCollections;
import gestioneStudenti.*;
import gestionePrestiti.*;
import gestioneCatalogo.*;

/**
 * Controller per lagestione degli studenti
 *
 */
public class ElencoController implements Initializable {

	private static final String FILE_CATALOGO = "Catalogo.csv";
	private static final String FILE_PRESTITI = "Prestiti.csv";
	private static final String FILE_ELENCO = "Elenco.csv";
	private static final String SCHERMATA_INIZIALE_FXML = "schermataIniziale";
	private static final String PRESTITI_FXML = "Prestiti";
	private static final String CATALOGO_FXML = "Catalogo";

	@FXML
	public Button registraNuovoStudenteBTN;
	@FXML
	public Button modificaDatiBTN;
	@FXML
	public Button eliminaDatiBTN;
	@FXML
	public TextField barraDiRicerca;
	@FXML
	public Button indietroBTN;
	@FXML
	public Button areaCatalogoBTN;
	@FXML
	public Button areaPrestitiBTN;
	@FXML
	public TableView<Studente> elencoStudentiTable;

	@FXML
	public TableColumn<Studente, String> matricolaColumn;
	@FXML
	public TableColumn<Studente, String> nomeColumn;
	@FXML
	public TableColumn<Studente, String> cognomeColumn;
	@FXML
	public TableColumn<Studente, String> emailColumn;

	private Elenco elenco = new Elenco();
	private Catalogo catalogo = new Catalogo();
	private Prestiti prestiti = new Prestiti();

	public FilteredList<Studente> listaFiltrata;

	@FXML
	private void handleRegistraNuovoStudente() {
		boolean studenteRegistrato = false;

		while (!studenteRegistrato) {
			//Crea la finestra dialog
			Dialog<Studente> dialog = new Dialog<>();
			dialog.setTitle("Registra nuovo studente");
			dialog.initOwner(registraNuovoStudenteBTN.getScene().getWindow());

			TextField matricolaField = new TextField();
			TextField nomeField = new TextField();
			TextField cognomeField = new TextField();
			TextField emailField = new TextField();

			//Layout
			GridPane grid = new GridPane();
			grid.setHgap(10);
			grid.setVgap(10);
			grid.addRow(0, new Label("Matricola:"), matricolaField);
			grid.addRow(1, new Label("Nome:"), nomeField);
			grid.addRow(2, new Label("Cognome:"), cognomeField);
			grid.addRow(3, new Label("E‑mail:"), emailField);

			dialog.getDialogPane().setContent(grid);
			dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

			dialog.setResultConverter(button -> {
				//Se l 'utente preme OK allora viene eseguito il codice all 'interno dell 'if
				if (button == ButtonType.OK) {
					//Viene creato uno studente con le informazioni compilate dall 'utente
					Studente s = new Studente(
						matricolaField.getText(),
						nomeField.getText(),
						cognomeField.getText(),
						emailField.getText()
					);
					return s;
				}
				return null;
			});

			Optional<Studente> result = dialog.showAndWait();

			if (result.isPresent()) {
				Studente s = result.get();
				boolean errore = false;

				// Controllo matricola
				if (!ValidatoreStudente.controlloMatricola(s.getMatricola())) {
					mostraErrore("Matricola non valida", "La matricola inserita deve contenere solo numeri.");
					errore = true;
				} // Controllo nome
				else if (!ValidatoreStudente.controlloNome(s.getNome())) {
					mostraErrore("Nome non valido", "Il nome inserito deve contenere solo lettere e spazi");
					errore = true;
				} // Controllo cognome
				else if (!ValidatoreStudente.controlloCognome(s.getCognome())) {
					mostraErrore("Cognome non valido", "Il cognome inserito deve contenere solo lettere seguite da eventiali trattini o spazi e altre lettere");
					errore = true;
				} // Controllo email
				else if (!ValidatoreStudente.controlloEmail(s.getEmail())) {
					mostraErrore("E-mail non valida", "L'e-mail inserita non e` una e-mail valida\nUna mail valida e` composta cosi: nome@indirizzo.dominio.\nEs: email@prova.it, ciao@hotmail.com");
					errore = true;
				} // Controllo duplicati (solo se i campi sono validi)
				else {
					//Scorre gli studenti in elenco per controllare eventuali duplicati su matricola ed email istituzionale
					for (Studente stud : elenco.getElenco()) {
						if (s.getMatricola().equals(stud.getMatricola())) {
							mostraErrore("Matricola duplicata", "Uno studente con questa matricola è già registrato");
							errore = true;
							break;
						}
						if (s.getEmail().equals(stud.getEmail())) {
							mostraErrore("E-mail istituzionale duplicata", "Uno studente con questa e-mail è già registrato");
							errore = true;
							break;
						}
					}
				}

				// Se NON ci sono errori, registra e esci dal while
				if (!errore) {
					//Aggiorna elenco e il file CSV per gli studenti
					elenco.registraStudente(s);
					elenco.stampaSuFile(FILE_ELENCO);

					//Aggiorna la tabella da mostrare
					caricaDaCSV();
					studenteRegistrato = true;
					//Mostra un messaggio di successo
					mostraMessaggio("Successo", "Studente registrato con successo");
				}
				// Se c'è errore, studenteRegistrato rimane false e il while ricomincia
			} else {
				// Premi CANCEL
				studenteRegistrato = true;
			}
		}
	}

	@FXML
	private void handleModificaDati() {
		//Crea la finestra di dialog con il campo matricola da compilare
		Dialog<Studente> primoDialog = new Dialog<>();
		primoDialog.setTitle("Ricerca Studente");
		primoDialog.initOwner(modificaDatiBTN.getScene().getWindow());

		//Campo per la matricola
		TextField matricolaRicercaField = new TextField();

		//Layout del dialog primoDialog
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		grid.addRow(0, new Label("Matricola dello studente:"), matricolaRicercaField);

		primoDialog.getDialogPane().setContent(grid);
		primoDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

		primoDialog.setResultConverter(button -> {
			//Se l 'utente preme il pulsante OK viene eseguito il codice 
			if (button == ButtonType.OK) {
				String vecchiaMatricola = matricolaRicercaField.getText();
				//Si scorrono gli studenti in elenco
				for (Studente s : elenco.getElenco()) {
					//Se la matricola dello studente inserito corrisponde alla matricola dello studente in elenco che stiamo analizzando, allora la funzione restituisce s, cioé lo studente
					if (s.getMatricola().equals(vecchiaMatricola)) {
						return s;
					}
				}
				//Se la ricerca non va a buon fine viene mostrato un messaggio di errore
				mostraErrore("Studente non trovato", "La matricola inserita non corrisponde a nessun studente");
			}
			return null;
		});

		Optional<Studente> result = primoDialog.showAndWait();

		if (result.isPresent()) {
			Studente studente = result.get();

			//Creazione seconda finestra dialog chiamata secondoDialog
			Dialog<Studente> secondoDialog = new Dialog<>();
			secondoDialog.setTitle("Modifica Studente");
			secondoDialog.initOwner(modificaDatiBTN.getScene().getWindow());

			// Campi precompilati con i dati dello studente selezionato con l 'inserimento della matricola
			TextField matricolaField = new TextField(studente.getMatricola());
			TextField nomeField = new TextField(studente.getNome());
			TextField cognomeField = new TextField(studente.getCognome());
			TextField emailField = new TextField(studente.getEmail());

			//Layout di secondoDialog
			GridPane grid2 = new GridPane();
			grid2.setHgap(10);
			grid2.setVgap(10);
			grid2.addRow(0, new Label("Matricola:"), matricolaField);
			grid2.addRow(1, new Label("Nome:"), nomeField);
			grid2.addRow(2, new Label("Cognome:"), cognomeField);
			grid2.addRow(3, new Label("Email:"), emailField);

			secondoDialog.getDialogPane().setContent(grid2);
			secondoDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

			secondoDialog.setResultConverter(button -> {
				//Se si preme il pulsante OK esegue i lcodice contenuto dall 'if
				if (button == ButtonType.OK) {
					//Crea uno studente con i nuovi dati inseriti
					Studente s = new Studente(
						matricolaField.getText(),
						nomeField.getText(),
						cognomeField.getText(),
						emailField.getText());
					//Ritorna lo studnete
					return s;
				}
				return null;
			});

			//Risultato di secondoDialog (cioè i campi compilati)
			Optional<Studente> risultatoModifica = secondoDialog.showAndWait();

			if (risultatoModifica.isPresent()) {
				//studenteVecchio contiene le informazioni vecchie dello studente (result.get())
				Studente studenteVecchio = result.get();
				//studenteNuovo contien ele informaizoni nuove dello studente (risultatoModifica.get())
				Studente studenteNuovo = risultatoModifica.get();

				boolean errore = false;

				//Controllo sulla matricola
				if (!ValidatoreStudente.controlloMatricola(studenteNuovo.getMatricola())) {
					mostraErrore("Nuova matricola non valida", "La matricola deve essere composta da un numero a 8 cifre");
					errore = true;
				} //Se la matricola del nuovo studente è diversa rispetto la matricola del vecchio studente (lo studente di cui si intendono modificare le info)
				else if (!studenteNuovo.getMatricola().equals(studenteVecchio.getMatricola())) {
					for (Studente s : elenco.getElenco()) {
						//Controllo che la nuova matricola inserita non sia duplicata
						//Se la matricola è dulicata mostra un messaggio di errore
						if (s.getMatricola().equals(studenteNuovo.getMatricola())) {
							mostraErrore("Nuova matricola non valida", "La matricola `e gia registrata nel sistema e non sono ammesse matricole duplicate");
							errore = true;
							break;
						}
					}
				}
				//Controllo sul nome
				if (!ValidatoreStudente.controlloNome(studenteNuovo.getNome())) {
					mostraErrore("Nuovo nome non valido", "Il nome deve essere composto solamenta da lettere ed eventuali trattini");
					errore = true;
				}
				//Controllo sul cognome
				if (!ValidatoreStudente.controlloCognome(studenteNuovo.getCognome())) {
					mostraErrore("Nuovo cognome non valido", "Il cognome deve essere composto solamenta da lettere ed eventuali trattini");
					errore = true;
				}
				//Controllo sull 'email
				if (!ValidatoreStudente.controlloEmail(studenteNuovo.getEmail())) {
					mostraErrore("Nuova email non valida", "L'e-mail deve rispettare questo formato: nome@indirizzo.dominio. Il nome e l'indirizzo ammettono lettere,numeri, trattini e punti mentre il dominio ammette solo lettere e dev'essere piu lungo di 1 lettera");
					errore = true;
				} //Se l 'email del nuovo studente è diversa rispetto la mail del vecchio studente (studente di cui si vogliono modificare le informazioni)
				else if (!studenteNuovo.getEmail().equals(studenteVecchio.getEmail())) {
					for (Studente s : elenco.getElenco()) {
						//Controlla l 'unicita della mail 
						//Se l 'email nuova non è unica nell 'elenco studenti allora mostra un messaggio di errore
						if (s.getEmail().equals(studenteNuovo.getEmail())) {
							mostraErrore("Nuova email non valida", "L'e-mail e` gi`a registrata nel sistema e non sono ammesse email duplicate");
							errore = true;
							break;
						}
					}
				}
				//Se non sono stati rivelati errori
				if (!errore) {
					//Salva le nuove informazioni in elenco e aggiorna il file CSV
					elenco.modificaDatiStudente(studenteVecchio, studenteNuovo);
					elenco.stampaSuFile(FILE_ELENCO);
					//Aggiorna i file CSV dei prestiti
					prestiti.stampaSuFile(FILE_PRESTITI);

					//Aggiorna la tabella
					caricaDaCSV();
					//Mostra un messaggio di successo dell 'operazione
					mostraMessaggio("Successo", "Dati dello studente modificati con successo");
				}
			}
		}
	}

	@FXML
	private void handleEliminaDati() {
		//Crea la finestra dialog che richiede la matricola dello studente che si intende eliminare
		Dialog<String> dialog = new Dialog<>();
		dialog.setTitle("Elimina Studente");
		dialog.initOwner(eliminaDatiBTN.getScene().getWindow());

		// Campo input per la matricola dello studente
		TextField matricolaField = new TextField();

		//Layout del dialog
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		grid.addRow(0, new Label("Matricola:"), matricolaField);

		dialog.getDialogPane().setContent(grid);
		dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

		//Definisce il risultato del dialog (se viene premuto OK o no)
		dialog.setResultConverter(button -> {
			//Nel caso l 'utente prema OK viene ritornato come valore la matricola inserita
			if (button == ButtonType.OK) {
				return matricolaField.getText().trim();
			}
			//Se l 'utente preme CANCEL non restituisce nulla e l 'operazione si ferma
			return null;
		});

		//Mostra il dialog e attende la risposta dell 'utente
		Optional<String> result = dialog.showAndWait();

		//Se è presente un valore in risultato, cioé se risultato contiene la matricola, esegue queste righe di codice
		if (result.isPresent()) {
			boolean trovato = false;
			String matricola = result.get();

			//Ricerca lo studente per matricola scorrendo l 'elenco (elenco.getElenco())
			for (Studente stud : elenco.getElenco()) {
				//Se la matricola dello studente che si vuole eliminare corrisponde alla matricola dello studente in elenco che si sta analizzando procede con il chiedere conferma
				if (stud.getMatricola().trim().equals(matricola.trim())) {

					String messaggio = "Stai per eliminare lo studente con le seguenti credenziali\nMatricola: " + stud.getMatricola() + "\nNome: " + stud.getNome() + "\nCognome: " + stud.getCognome() + "\nE-mail: " + stud.getEmail();
					if (!mostraConferma("Sei sicuro?", messaggio)) {
						return;
					}
					Prestiti prestitiTemporaneo = new Prestiti();
					prestitiTemporaneo.leggiDaFile(FILE_PRESTITI, elenco, catalogo);
					Catalogo catalogoTemporaneo = new Catalogo();
					catalogoTemporaneo.leggiDaFile(FILE_CATALOGO);

					//Popola prestitiDaRimuovere con la lsita dei prestiti legati a quello studente
					ArrayList<Prestito> prestitiDaRimuovere = new ArrayList<>();
					for (Prestito p : prestitiTemporaneo.getPrestiti()) {
						if (p.getStudente().getMatricola().equals(stud.getMatricola())) {
							prestitiDaRimuovere.add(p);
						}
					}
					//Scorre la lista dei prestiti da rimuovere chiamando la funzione eliminaPrestito per ogni presitto
					for (Prestito p : prestitiDaRimuovere) {
						for (Libro l : catalogoTemporaneo.getCatalogo()) {
							if (l.getISBN().equals(p.getLibro().getISBN())) {
								l.aumentaCopie();
								break;
							}
						}
					}
					catalogoTemporaneo.stampaSuFile(FILE_CATALOGO);
					for (Prestito p : prestitiDaRimuovere) {
						prestitiTemporaneo.eliminaPrestito(p);
					}
					//Aggiorna i file CSV dei prestiti
					prestitiTemporaneo.stampaSuFile(FILE_PRESTITI);

					//Elimina lo studente da elenco ed aggiorna il file CSV degli studenti
					elenco.eliminaStudente(stud);
					elenco.stampaSuFile(FILE_ELENCO);
					caricaDaCSV();

					//Mostra un messaggio che conferma la cancellazione dei dati
					mostraMessaggio("Successo", "Dati dello studente eliminati con successo");
					trovato = true;
					break;
				}
			}
			//Se nessuno studente corrisponde allora mostra il messaggio
			if (!trovato) {
				mostraErrore("Studente non trovato", "Le credenziali inserite non corrispondono a nessun studente");
			}
		}
	}

	@FXML
	private void handleIndietroBTN() {
		try {
			App.setRoot(SCHERMATA_INIZIALE_FXML);
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	@FXML
	private void handleAreaCatalogo() {
		try {
			App.setRoot(CATALOGO_FXML);
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	@FXML
	private void handleAreaPrestiti() {
		try {
			App.setRoot(PRESTITI_FXML);

		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public void initialize(URL url, ResourceBundle rb
	) {
		matricolaColumn.setCellValueFactory(c
			-> new SimpleStringProperty(c.getValue().getMatricola()));
		nomeColumn.setCellValueFactory(c
			-> new SimpleStringProperty(c.getValue().getNome()));
		cognomeColumn.setCellValueFactory(c
			-> new SimpleStringProperty(c.getValue().getCognome()));
		emailColumn.setCellValueFactory(c
			-> new SimpleStringProperty(c.getValue().getEmail()));

		caricaDaCSV();

		barraDiRicerca.textProperty().addListener((observable, vecchioValore, nuovoValore) -> {
			filtroStudenti(nuovoValore.toLowerCase());
		});

	}

	private void filtroStudenti(String parametro) {
		ObservableList<Studente> tutti = FXCollections.observableArrayList(elenco.getElenco());

		//Crea una lista filtrata che inizialmente è senza filtra (s-> true) e quindi mostra tutti gli studenti
		FilteredList<Studente> studentiFiltrati = new FilteredList<>(tutti, s -> true);

		//Definisce il predicato del filtro
		studentiFiltrati.setPredicate(s -> {
			//Se il parametro è vuoto o null, mostra tutti gli studenti
			if (parametro == null || parametro.isEmpty()) {
				return true;
			}

			//Converte il parametro in minuscolo (LowerCase) per implementare la ricerca case-insensitive
			String minuscoleFiltro = parametro.toLowerCase();

			//Se la matricola dello studente trasformata in minuscolo (s.getMatricola().toLowerCase()) contiene il parametro in minuscolo, allora il predicato è true mostrando lo studente in tabella
			if (s.getMatricola().toLowerCase().contains(minuscoleFiltro)) {
				return true;
			}

			//Se il cognome dello studente trasformato in minuscolo (s.getCognome().toLowerCase()) contiene il parametro in minuscolo, allora il predicato è true mostrando lo studente in tabella
			if (s.getCognome().toLowerCase().contains(minuscoleFiltro)) {
				return true;
			}

			//Per tutti gli altri casi il predicato è false non mostrando la riga corrispondente a quello studente
			return false;
		});
		//Aggiorna la tabella con gli studenti filtrati
		elencoStudentiTable.setItems(studentiFiltrati);
	}

	private void caricaDaCSV() {
		//Svuota e ricarica l' elenco degli studenti
		elenco.getElenco().clear();
		elenco.leggiDaFile(FILE_ELENCO);

		//SVuota e ricarica l' elenco dei libri
		catalogo.getCatalogo().clear();
		catalogo.leggiDaFile(FILE_CATALOGO);

		//Svuota e ricarica l' elenco dei prestiti
		prestiti.getPrestiti().clear();
		prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);

		//Ordina il catalogo per titolo del libro
		Collections.sort(catalogo.getCatalogo());

		//ordina l' elenco per cognome e nome
		Collections.sort(elenco.getElenco());

		//Ordina la lsita dei prestiti per data prevista di restituzione
		Collections.sort(prestiti.getPrestiti());

		// AGgiorna la tabella con gli studenti ordinati
		ObservableList<Studente> righe = FXCollections.observableArrayList(elenco.getElenco());
		elencoStudentiTable.setItems(righe);
	}

	private void mostraErrore(String titolo, String messaggio) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Errore");
		alert.setHeaderText(titolo);
		alert.setContentText(messaggio);
		alert.showAndWait();
	}

	private void mostraMessaggio(String titolo, String messaggio) {
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Avviso");
		alert.setHeaderText(titolo);
		alert.setContentText(messaggio);
		alert.showAndWait();
	}

	private boolean mostraConferma(String titolo, String messaggio) {
		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
		alert.setTitle("Conferma");
		alert.setHeaderText(titolo);
		alert.setContentText(messaggio);

		Optional<ButtonType> result = alert.showAndWait();
		return result.isPresent() && result.get() == ButtonType.OK;
	}
}
