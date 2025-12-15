package com.mycompany.progettogestionebiblioteca;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.fxml.FXML;
import java.io.IOException;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import java.util.List;
import java.time.LocalDate;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import java.util.Collections;
import javafx.scene.control.Alert;
import java.util.ArrayList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;

import gestioneCatalogo.*;
import gestionePrestiti.*;
import gestioneStudenti.*;


/**
 * @brief Controller per la gestione dei libri
 */
public class CatalogoController implements Initializable {

	private static final String FILE_CATALOGO = "Catalogo.csv";
	private static final String FILE_PRESTITI = "Prestiti.csv";
	private static final String FILE_ELENCO = "Elenco.csv";
	private static final String SCHERMATA_INIZIALE_FXML = "schermataIniziale";
	private static final String STUDENTI_FXML = "Elenco";
	private static final String PRESTITI_FXML = "Prestiti";

	@FXML
	public Button registraLibroBTN;
	@FXML
	public Button modificaLibroBTN;
	@FXML
	public Button eliminaLibroBTN;
	@FXML
	public Button indietroBTN;
	@FXML
	public Button areaStudentiBTN;
	@FXML 
	public Button areaPrestitiBTN;
	@FXML
	public TextField barraDiRicerca;
	@FXML
	public TableView<Libro> catalogoTableView;
	@FXML
	public TableColumn<Libro, String> ISBNColumn;
	@FXML
	public TableColumn<Libro, String> titoloColumn;
	@FXML
	public TableColumn<Libro, String> autoriColumn;
	@FXML
	public TableColumn<Libro, String> annoPubblicazioneColumn;
	@FXML
	private TableColumn<Libro, String> copieColumn;

	private Catalogo catalogo = new Catalogo();
	private Elenco elenco = new Elenco();
	private Prestiti prestiti = new Prestiti();

	public FilteredList<Libro> listaFiltrata;
	private ObservableList<Libro> listaLibri;


	public void initialize(URL url, ResourceBundle rb) {
		// Configurazione colonne
		ISBNColumn.setCellValueFactory(c
			-> new SimpleStringProperty(c.getValue().getISBN())
		);

		titoloColumn.setCellValueFactory(c
			-> new SimpleStringProperty(c.getValue().getTitolo())
		);

		autoriColumn.setCellValueFactory(c -> {
			List<Autore> autori = c.getValue().getAutori();
			if (autori == null || autori.isEmpty()) {
				return new SimpleStringProperty("");
			}

			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < autori.size(); i++) {
				Autore autore = autori.get(i);  
				sb.append(autore.getNomi());
				sb.append(" ");
				sb.append(autore.getCognome());
				if (i < autori.size() - 1) {
					sb.append(", ");
				}
			}
			return new SimpleStringProperty(sb.toString());
		});

		annoPubblicazioneColumn.setCellValueFactory(c -> {
			LocalDate data = c.getValue().getAnnoPubblicazione();
			if (data == null) {
				return new SimpleStringProperty("");
			}
			return new SimpleStringProperty(data.toString());
		});

		copieColumn.setCellValueFactory(c
			-> new SimpleStringProperty(String.valueOf(c.getValue().getNumeroCopieDisponibili()))
		);

		// Carica i dati
		catalogo.leggiDaFile(FILE_CATALOGO);
		elenco.leggiDaFile(FILE_ELENCO);
		prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);

		listaLibri = FXCollections.observableArrayList(catalogo.getCatalogo());
		FilteredList<Libro> libroFiltrato = new FilteredList<>(
			listaLibri,
			p -> true // Inizialmente mostra tutto
		);

		// Listener sulla barra di ricerca
		barraDiRicerca.textProperty().addListener((observable, vecchioValore, nuovoValore) -> {
			libroFiltrato.setPredicate(libro -> {
				if (nuovoValore == null || nuovoValore.isEmpty()) {
					return true;  // Mostra tutto se la ricerca è vuota
				}

				String lowerCaseFilter = nuovoValore.toLowerCase();

				// Filtra per Titolo
				if (libro.getTitolo().toLowerCase().contains(lowerCaseFilter)) {
					return true;
				}

				// Filtra per ISBN
				if (libro.getISBN().toLowerCase().contains(lowerCaseFilter)) {
					return true;
				}

				// Filtra per Autori
				for (Autore autore : libro.getAutori()) {
					String nomeCompleto = (autore.getNomi() + " " + autore.getCognome()).toLowerCase();
					if (nomeCompleto.contains(lowerCaseFilter)) {
						return true;
					}
				}

				return false;
			});
		});

		// Mostra la lista 
		catalogoTableView.setItems(libroFiltrato);
	}

	@FXML
	public void handleIndietro() {
		try {
			App.setRoot(SCHERMATA_INIZIALE_FXML);
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}
	@FXML
	public void handleAreaStudenti() {
		try {
			App.setRoot(STUDENTI_FXML);
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}
	@FXML
	public void handleAreaPrestiti() {
		try {
			App.setRoot(PRESTITI_FXML);
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	@FXML
	public void handleRegistraLibro() {
		boolean libroRegistrato = false;

		while (!libroRegistrato) {
			Dialog<Libro> dialog = new Dialog<>();
			dialog.setTitle("Registra nuovo libro");
			dialog.initOwner(registraLibroBTN.getScene().getWindow());

			TextField ISBNField = new TextField();
			TextField titoloField = new TextField();
			TextField autoriField = new TextField();
			DatePicker annoPubblicazioneField = new DatePicker();
			TextField numeroMaxField = new TextField();

			GridPane grid = new GridPane();
			grid.setHgap(10);
			grid.setVgap(10);
			grid.addRow(0, new Label("CODICE ISBN:"), ISBNField);
			grid.addRow(1, new Label("TITOLO:"), titoloField);
			grid.addRow(2, new Label("AUTORI\nFormato:\nNome/i del primo autore Cognome del primo autore, Nome/i\ndel secondo autore Cognome del secondo autore, etc"), autoriField);
			grid.addRow(3, new Label("ANNO DI PUBBLICAZIONE:"), annoPubblicazioneField);
			grid.addRow(4, new Label("NUMERO DI COPIE:"), numeroMaxField);

			dialog.getDialogPane().setContent(grid);
			dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

			dialog.setResultConverter(button -> {
				if (button == ButtonType.OK) {
					//DEVO PARSARE AUTORI FIELD E POPOLARE UNA LIST DI AUTORE
					String ISBN = ISBNField.getText().trim();
					String titolo = titoloField.getText().trim();
					LocalDate anno = annoPubblicazioneField.getValue();
					String autoriString = autoriField.getText().trim();
					ArrayList<Autore> autori = new ArrayList<>();

					if (ISBN.isEmpty() || titolo.isEmpty() || anno == null
						|| numeroMaxField.getText().trim().isEmpty() || autoriString.isEmpty()) {
						mostraErrore("Compila tutti i campi", "Non tutti i campi sono stati compilati correttamente");
						return null;
					} else {
						//Controllo se ha inserito un numero
						if (!numeroMaxField.getText().trim().matches("^\\d+$")) {
							mostraErrore("Campo numero di copie invalido", "Il campo numero di copie accetta solo numeri composti da cifre che vanno da 0 a 9\nEs: 0900, 30, 5");
							return null;
						} //Controllo se inserisce data futura
						else if (!ValidatoreLibro.controlloData(anno)) {
							mostraErrore("Data non valida", "Inserisci una data che non sia futura!");
							return null;
						}
						//Controllo se gli autori rispettano il formato
						String[] autoriArray = autoriString.split(",");

						int numeroMax = Integer.parseInt(numeroMaxField.getText().trim());
						for (String autoreString : autoriArray) {
							String nomiTrim = autoreString.trim();
							String[] nomeParti = nomiTrim.split("\\s+");
							//Controllo sull'inserimento dei dati
							if (nomeParti.length == 1) {
								mostraErrore("Formato autore non valido", "Inserisci almeno un nome e il cognome di un autore. Usa il formato Nome Cognome. Nel caso gli autori fossero piu di uno separa i nomi degli autori con la virgola.");
								return null;
							}
							String cognome = nomeParti[nomeParti.length - 1].trim();
							//Popolo nomi
							StringBuilder nomiCostruttore = new StringBuilder();
							for (int i = 0; i < nomeParti.length - 1; i++) {
								if (i > 0) {
									nomiCostruttore.append(" ");
								}
								nomiCostruttore.append(nomeParti[i]);
							}
							String nomi = nomiCostruttore.toString();
							//Controllo sul nome o sui nomi
							if (!ValidatoreLibro.controlloNome(nomi)) {
								mostraErrore("Nome di un autore non valido", "Il nome deve contenere solo lettere, lettere accentate, spazi, trattini o apostrofi");
								return null;
							}
							//Controllo sul cognome
							if (!ValidatoreLibro.controlloCognome(cognome)) {
								mostraErrore("Cognome di un autore non valido", "Il cognome deve contenere solo lettere, lettere accentate, spazi, trattini o apostrofi");
								return null;
							}
							autori.add(new Autore(nomi, cognome));
						}
						Libro l = new Libro(
							ISBNField.getText(), titoloField.getText(), autori, anno, numeroMax, numeroMax);
						return l;
					}
				}
				return null;
			});

			Optional<Libro> result = dialog.showAndWait();

			if (result.isPresent()) {
				Libro l = result.get();
				boolean errore = false;

				// Controllo ISBN
				if (!ValidatoreLibro.controlloISBN(l.getISBN())) {
					mostraErrore("ISBN non valido", "L'ISBN inserito deve contenere 13 cifre e avere come prime 3 cifre iniziali 978 o 979 .\nEs: 978-8893880725, 979 39999999, 978393939399");
					errore = true;
				} else {
					errore = false;
					String ISBNNormalizzato = l.getISBN().replaceAll("[-\\s]", "");
					for (Libro lib : catalogo.getCatalogo()) {
						String ISBNLibNormalizzato = lib.getISBN().replaceAll("[-\\s]", "");
						if (ISBNNormalizzato.equals(ISBNLibNormalizzato)) {
							mostraErrore("Codice ISBN duplicato", "Un libro con questo codice ISBN è già registrato");
							errore = true;
							break;
						}
					}
				}

				// Se NON ci sono errori, registra e esci dal while
				if (!errore) {
					catalogo.aggiungiLibro(l);
					catalogo.stampaSuFile(FILE_CATALOGO);
					caricaDaCSV();
					libroRegistrato = true;
				}
				// Se c'è errore, studenteRegistrato rimane false e il while ricomincia
			} else {
				// Premi CANCEL
				libroRegistrato = true;
			}
		}
	}

	@FXML
	public void handleModificaLibro() {
		Dialog<Libro> primoDialog = new Dialog<>();
		primoDialog.setTitle("Ricerca Libro");
		primoDialog.initOwner(modificaLibroBTN.getScene().getWindow());

		TextField ISBNRicercaField = new TextField();
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		grid.addRow(0, new Label("Codice ISBN del libro da modificare:"), ISBNRicercaField);

		primoDialog.getDialogPane().setContent(grid);
		primoDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

		primoDialog.setResultConverter(button -> {
			if (button == ButtonType.OK) {
				String vecchioISBN = ISBNRicercaField.getText().trim();
				for (Libro l : catalogo.getCatalogo()) {
					if (l.getISBN().equals(vecchioISBN)) {
						return l;
					}
				}
				mostraErrore("ISBN non trovato!", "Non esiste un libro nel catalogo con quel ISBN");
			}
			return null;
		});

		Optional<Libro> result = primoDialog.showAndWait();

		if (result.isPresent()) {
			Libro libro = result.get();

			Dialog<Libro> secondoDialog = new Dialog<>();
			secondoDialog.setTitle("Modifica Libro");
			secondoDialog.initOwner(modificaLibroBTN.getScene().getWindow());

			// Campi precompilati
			TextField ISBNField = new TextField(libro.getISBN());
			TextField titoloField = new TextField(libro.getTitolo());

			// Formato INTERFACCIA: "Nome Cognome, Nome2 Cognome2" (con virgola)
			List<Autore> autori = libro.getAutori();
			StringBuilder autoriString = new StringBuilder();
			for (int i = 0; i < autori.size(); i++) {
				Autore aut = autori.get(i);
				autoriString.append(aut.getNomi());
				autoriString.append(" ");
				autoriString.append(aut.getCognome());

				if (i < autori.size() - 1) {
					autoriString.append(", ");  
				}
			}
			TextField autoriField = new TextField(autoriString.toString());
			DatePicker annoPubblicazioneField = new DatePicker(libro.getAnnoPubblicazione());
			TextField copieMaxField = new TextField(String.valueOf(libro.getMaxCopie()));

			GridPane grid2 = new GridPane();
			grid2.setHgap(10);
			grid2.setVgap(10);
			grid2.addRow(0, new Label("NUOVO ISBN"), ISBNField);
			grid2.addRow(1, new Label("NUOVO TITOLO"), titoloField);
			grid2.addRow(2, new Label("NUOVO AUTORE O NUOVI AUTORI\nFormato:\nNome/i del primo autore Cognome del primo autore, Nome/i\ndel secondo autore Cognome del secondo autore, etc"), autoriField);
			grid2.addRow(3, new Label("NUOVO ANNO DI PUBBLICAZIONE"), annoPubblicazioneField);
			grid2.addRow(4, new Label("NUOVO NUMERO MASSIMO DI COPIE"), copieMaxField);

			secondoDialog.getDialogPane().setContent(grid2);
			secondoDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

			secondoDialog.setResultConverter(button -> {
				if (button == ButtonType.OK) {
					String nuovoISBN = ISBNField.getText().trim();
					String nuovoTitolo = titoloField.getText().trim();
					String autoriNuovi = autoriField.getText().trim();
					LocalDate nuovoAnno = annoPubblicazioneField.getValue();
					String copieMaxString = copieMaxField.getText().trim();

					if (nuovoISBN.isEmpty() || nuovoTitolo.isEmpty() || nuovoAnno == null
						|| copieMaxString.isEmpty() || autoriNuovi.isEmpty()) {
						mostraErrore("Errore", "Compila tutti i campi");
						return null;
					}

					if (!copieMaxString.matches("^\\d+$")) {
						mostraErrore("Errore", "Il numero di copie deve essere un numero intero");
						return null;
					}

					int nuovoMaxCopie = Integer.parseInt(copieMaxString);
					int copieDisponibili = libro.getNumeroCopieDisponibili();
					int inPrestito = libro.getMaxCopie() - copieDisponibili;

					if (!ValidatoreLibro.controlloCopieMax(nuovoMaxCopie, inPrestito)) {
						mostraErrore("Errore copie",
							"Non puoi impostare un massimo di " + nuovoMaxCopie + " copie quando "
							+ "ne sono disponibili " + copieDisponibili + ". "
							+ "Aumenta il numero massimo o riduci le copie disponibili.");
						return null;
					}

					// Se il massimo aumenta, aumenta anche le disponibili della differenza
					int nuoveCopieDisponibili = nuovoMaxCopie - inPrestito;

					if (!ValidatoreLibro.controlloData(nuovoAnno)) {
						mostraErrore("Errore", "La data non può essere futura");
						return null;
					}

					if (!ValidatoreLibro.controlloISBN(nuovoISBN)) {
						mostraErrore("ISBN non valido",
							"L'ISBN deve avere 13 cifre e iniziare con 978 o 979");
						return null;
					}

					ArrayList<Autore> autoriNuoviLista = new ArrayList<>();
					String[] autoriArray = autoriNuovi.split(",");

					for (String autoreString : autoriArray) {
						String nomiTrim = autoreString.trim();
						String[] nomeParti = nomiTrim.split("\\s+");
						//Controllo sull'inserimento dei dati
						if (nomeParti.length == 1) {
							mostraErrore("Formato autore non valido", "Inserisci almeno un nome e il cognome di un autore. Usa il formato Nome Cognome. Nel caso gli autori fossero piu di uno separa i nomi degli autori con la virgola.");
							return null;
						}
						String cognome = nomeParti[nomeParti.length - 1].trim();
						//Popolo nomi
						StringBuilder nomiCostruttore = new StringBuilder();
						for (int i = 0; i < nomeParti.length - 1; i++) {
							if (i > 0) {
								nomiCostruttore.append(" ");
							}
							nomiCostruttore.append(nomeParti[i]);
						}
						String nomi = nomiCostruttore.toString();
						//Controllo sul nome o sui nomi
						if (!ValidatoreLibro.controlloNome(nomi)) {
							mostraErrore("Nome di un autore non valido", "Il nome deve contenere solo lettere, lettere accentate, spazi, trattini o apostrofi");
							return null;
						}
						//Controllo sul cognome
						if (!ValidatoreLibro.controlloCognome(cognome)) {
							mostraErrore("Cognome di un autore non valido", "Il cognome deve contenere solo lettere, lettere accentate, spazi, trattini o apostrofi");
							return null;
						}
						autoriNuoviLista.add(new Autore(nomi, cognome));
					}
					// Crea il libro con le copie disponibili corrette
					Libro lib = new Libro(
						nuovoISBN,
						nuovoTitolo,
						autoriNuoviLista,
						nuovoAnno,
						nuoveCopieDisponibili, 
						nuovoMaxCopie);
					return lib;
				}
				return null;
			});

			Optional<Libro> risultatoModifica = secondoDialog.showAndWait();

			if (risultatoModifica.isPresent()) {
				Libro libroVecchio = result.get();
				Libro libroNuovo = risultatoModifica.get();

				if (!libroVecchio.getISBN().equals(libroNuovo)) {
					prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);
					ArrayList<Prestito> prestitiDaAggiornare = new ArrayList<>();
					for (Prestito p : prestiti.getPrestiti()) {
						if (p.getLibro().getISBN().equals(libroVecchio.getISBN())) {
							prestitiDaAggiornare.add(p);
						}
					}

					for (Prestito p : prestitiDaAggiornare) {
						p.setLibro(libroNuovo);
					}
					prestiti.stampaSuFile(FILE_PRESTITI);
				}
				catalogo.modificaLibro(libroVecchio, libroNuovo);
				catalogo.stampaSuFile(FILE_CATALOGO);
				caricaDaCSV();

				// Aggiorna i prestiti
				prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);
				prestiti.stampaSuFile(FILE_PRESTITI);
			}
		}
	}

	@FXML
	public void handleEliminaLibro() {
		Dialog<String> dialog = new Dialog<>();
		dialog.setTitle("Elimina Libro");
		dialog.initOwner(eliminaLibroBTN.getScene().getWindow());

		TextField ISBNField = new TextField();

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		grid.addRow(0, new Label("ISBN:"), ISBNField);

		dialog.getDialogPane().setContent(grid);
		dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

		dialog.setResultConverter(button -> {
			if (button == ButtonType.OK) {
				String ISBN = ISBNField.getText().trim();

				if (ISBN.isEmpty()) {
					mostraErrore("Compila tutti i campi!", "Non tutti i campi sono stati compilati correttamente");
					return null;
				}
				if (!ValidatoreLibro.controlloISBN(ISBN)){
					mostraErrore ( "ISBN non valido", "ISBN non rispetta il formato (979/978)-xxxxxxxxxx, dove x sono cifre da 0 a 9");
					return null;
				}

				return ISBN;
			}
			return null;  
		});

		Optional<String> result = dialog.showAndWait();

		if (result.isPresent()) {
			String ISBN = result.get();
			Libro libroTrovato = null;
			for (Libro lib : catalogo.getCatalogo()) {
				if (lib.getISBN().equals(ISBN)) {
					libroTrovato = lib;
					break;
				}
			}

			if (libroTrovato == null) {
				mostraErrore("Libro inesistente", "Non esiste nessun libro nel catalogo con questo ISBN");
				return;
			}

			if (libroTrovato.getMaxCopie() != libroTrovato.getNumeroCopieDisponibili()) {
				Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
				alert.setTitle("Conferma Eliminazione");
				alert.setContentText("Ci sono copie in prestito di questo libro.\nProcedere con l'eliminazione?");

				Optional<ButtonType> scelta = alert.showAndWait();

				if (!scelta.isPresent() || scelta.get() != ButtonType.OK) {
					return;
				}
			}

			catalogo.rimuoviLibro(libroTrovato);
			catalogo.stampaSuFile(FILE_CATALOGO);
			caricaDaCSV();

			Prestiti prestiti = new Prestiti();
			prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);
			ArrayList<Prestito> listaPrestiti = new ArrayList<>(prestiti.getPrestiti());
			for (Prestito p : listaPrestiti) {
				if (p.getLibro().getISBN().equals(libroTrovato.getISBN())) {
					prestiti.eliminaPrestito(p);
				}
			}
			prestiti.stampaSuFile(FILE_PRESTITI);
		}
	}

	public void filtroLibri(String parametro) {
		catalogo.getCatalogo().clear();
		catalogo.leggiDaFile(FILE_CATALOGO);

		ArrayList<Libro> libriFiltrati = new ArrayList<>();

		for (Libro l : catalogo.getCatalogo()) {
			if (l.getTitolo().toLowerCase().contains(parametro)) {
				libriFiltrati.add(l);
			} else if (l.getISBN().contains(parametro)) {
				libriFiltrati.add(l);
			}

			for (Autore autore : l.getAutori()) {
				String nomeCompleto = autore.getNomi() + " " + autore.getCognome().toLowerCase();
				if (nomeCompleto.contains(parametro)) {
					libriFiltrati.add(l);
				}
			}
		}
		Collections.sort(libriFiltrati);

		ObservableList<Libro> righe = FXCollections.observableArrayList();

		for (Libro l : libriFiltrati) {
			righe.add(new Libro(l.getISBN(), l.getTitolo(), l.getAutori(), l.getAnnoPubblicazione(), l.getNumeroCopieDisponibili(), l.getMaxCopie()));
		}
		catalogoTableView.setItems(righe);
	}

	public void mostraErrore(String titolo, String messaggio) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Errore");
		alert.setHeaderText(titolo);
		alert.setContentText(messaggio);
		alert.showAndWait();
	}

	public void caricaDaCSV() {
		try {
			catalogo.getCatalogo().clear();
			catalogo.leggiDaFile(FILE_CATALOGO);

			// Ordina i libri
			ArrayList<Libro> libriOrdinati = new ArrayList<>(catalogo.getCatalogo());
			Collections.sort(libriOrdinati);

			listaLibri.clear();
			listaLibri.setAll(libriOrdinati);
			// Aggiungi direttamente gli oggetti già caricati
			ObservableList<Libro> righe = FXCollections.observableArrayList(libriOrdinati);
			//catalogoTableView.setItems(righe);

		} catch (Exception e) {
			mostraErrore("Errore caricamento", "Non riesco a caricare il file Catalogo.csv");
			e.printStackTrace();
		}
	}
}
