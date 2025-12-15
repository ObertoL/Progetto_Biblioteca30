package com.mycompany.progettogestionebiblioteca;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.fxml.FXML;
import java.io.IOException;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import java.util.ArrayList;
import java.time.LocalDate;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import java.util.Collections;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import java.util.Optional;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;

import gestioneStudenti.*;
import gestioneCatalogo.*;
import gestionePrestiti.*;
import javafx.collections.FXCollections;

import javafx.scene.control.TableRow;
import javafx.scene.paint.Color;

public class PrestitiController implements Initializable {

	@FXML
	public Button registraPrestitoBTN;
	@FXML
	public Button registraRestituzioneBTN;
	@FXML
	public Button indietroBTN;
	@FXML
	public Button areaStudentiBTN;
	@FXML
	public Button areaCatalogoBTN;

	@FXML
	public TableView<Prestito> prestitiTable;

	@FXML
	public TableColumn<Prestito, String> matricolaColumn;
	@FXML
	public TableColumn<Prestito, String> ISBNColumn;
	@FXML
	public TableColumn<Prestito, String> dataRestituzioneColumn;

	private Prestiti prestiti = new Prestiti();
	private Elenco elenco = new Elenco();
	private Catalogo catalogo = new Catalogo();

	private static final String FILE_CATALOGO = "Catalogo.csv";
	private static final String FILE_PRESTITI = "Prestiti.csv";
	private static final String FILE_ELENCO = "Elenco.csv";
	private static final String SCHERMATA_INIZIALE_FXML = "schermataIniziale";
	private static final String STUDENTI_FXML = "Elenco";
	private static final String CATALOGO_FXML = "Catalogo";

	@FXML
	private void handleRegistraPrestito() {
		boolean prestitoRegistrato = false;

		while (!prestitoRegistrato) {
			Dialog<Prestito> dialog = new Dialog<>();
			dialog.setTitle("Registra Prestito");
			dialog.initOwner(registraPrestitoBTN.getScene().getWindow());

			ComboBox<Studente> studenteCombo = new ComboBox<>();
			for (Studente s : elenco.getElenco()) {
				studenteCombo.getItems().add(s);
			}

			// Visualizzazione nel dropdown
			studenteCombo.setCellFactory(param -> new ListCell<Studente>() {
				@Override
				protected void updateItem(Studente item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getMatricola() + " - " + item.getCognome());
					}
				}
			});

			// Visualizzazione nella casella selezionata
			studenteCombo.setButtonCell(new ListCell<Studente>() {
				@Override
				protected void updateItem(Studente item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getMatricola() + " - " + item.getCognome());
					}
				}
			});

			ComboBox<Libro> libroCombo = new ComboBox<>();
			for (Libro l : catalogo.getCatalogo()) {
				libroCombo.getItems().add(l);
			}

			// Visualizzazione nel dropdown
			libroCombo.setCellFactory(param -> new ListCell<Libro>() {
				@Override
				protected void updateItem(Libro item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getISBN() + " - " + item.getTitolo());
					}
				}
			});

			// Visualizzazione nella casella selezionata
			libroCombo.setButtonCell(new ListCell<Libro>() {
				@Override
				protected void updateItem(Libro item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getISBN() + " - " + item.getTitolo());
					}
				}
			});

			// Data predefinita (30 giorni da oggi)
			DatePicker dataRestituzionePicker = new DatePicker();
			dataRestituzionePicker.setValue(LocalDate.now().plusDays(30));

			GridPane grid = new GridPane();
			grid.setHgap(10);
			grid.setVgap(10);
			grid.addRow(0, new Label("Studente:"), studenteCombo);
			grid.addRow(1, new Label("Libro:"), libroCombo);
			grid.addRow(2, new Label("Data prevista per la restituzione:"), dataRestituzionePicker);

			dialog.getDialogPane().setContent(grid);
			dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

			dialog.setResultConverter(button -> {
				if (button == ButtonType.OK) {
					Studente studente = studenteCombo.getValue();
					Libro libro = libroCombo.getValue();
					LocalDate data = dataRestituzionePicker.getValue();

					if (studente == null || libro == null || data == null) {
						mostraErrore("Compila tutti i campi",
							"Seleziona studente, libro e data");
						return null;
					}
					return new Prestito(studente, libro, data);
				}
				return null;
			});

			Optional<Prestito> result = dialog.showAndWait();

			if (result.isPresent()) {
				Prestito p = result.get();
				boolean errore = false;

				// Controllo sulla data
				if (p.getDataPrevistaRestituzione().isBefore(LocalDate.now())
					|| p.getDataPrevistaRestituzione().isEqual(LocalDate.now())) {
					mostraErrore("Data non valida",
						"La data inserita deve essere futura. Non può essere né passata né presente");
					errore = true;
				}

				// Controllo copie disponibili
				if (!errore && p.getLibro().getNumeroCopieDisponibili() <= 0) {
					mostraErrore("Copie non disponibili",
						"Questo libro non ha copie disponibili");
					errore = true;
				}

				// Controllo limite prestiti
				if (!errore) {
					int prestitiAttivi = 0;
					for (Prestito prestito : prestiti.getPrestiti()) {
						if (prestito.getStudente().getMatricola()
							.equals(p.getStudente().getMatricola())) {
							prestitiAttivi++;
						}
					}

					if (prestitiAttivi >= 3) {
						mostraErrore("Supera i limiti",
							"Lo studente ha già " + prestitiAttivi + " prestiti attivi. "
							+ "Non può prendere più di 3 libri in prestito.");
						errore = true;
					}
				}
				//Cntrollo prestiti attivi
				if (!errore) {
					for (Prestito prestito : prestiti.getPrestiti()) {
						if (prestito.getStudente().getMatricola().equals(p.getStudente().getMatricola())
							&& prestito.getLibro().getISBN().equals(p.getLibro().getISBN())) {
							mostraErrore("Errore sul libro ", "Lo studente ha già un prestito attivo con questo libro");
							errore = true;
							break;
						}
					}
				}

				// Registra il prestito
				if (!errore) {
					prestiti.registraPrestito(p);
					p.getLibro().diminuisciCopie();

					prestiti.stampaSuFile(FILE_PRESTITI);
					catalogo.stampaSuFile(FILE_CATALOGO);

					caricaDaCSV();
					prestitoRegistrato = true;
				}
			} else {
				prestitoRegistrato = true;
			}
		}
	}

	@FXML
	public void handleRegistraRestituzione() {
		boolean prestitoRegistrato = false;

		while (!prestitoRegistrato) {
			Dialog<ArrayList<Object>> dialog = new Dialog<>();
			dialog.setTitle("Registra restituzione di un libro");
			dialog.initOwner(registraRestituzioneBTN.getScene().getWindow());

			ComboBox<Studente> studenteCombo = new ComboBox<>();
			for (Studente s : elenco.getElenco()) {
				studenteCombo.getItems().add(s);
			}

			// Visualizzazione nel dropdown
			studenteCombo.setCellFactory(param -> new ListCell<Studente>() {
				@Override
				protected void updateItem(Studente item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getMatricola() + " - " + item.getCognome());
					}
				}
			});

			// Visualizzazione nella casella selezionata
			studenteCombo.setButtonCell(new ListCell<Studente>() {
				@Override
				protected void updateItem(Studente item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getMatricola() + " - " + item.getCognome());
					}
				}
			});

			ComboBox<Libro> libroCombo = new ComboBox<>();
			for (Libro l : catalogo.getCatalogo()) {
				libroCombo.getItems().add(l);
			}

			// Visualizzazione nel dropdown
			libroCombo.setCellFactory(param -> new ListCell<Libro>() {
				@Override
				protected void updateItem(Libro item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getISBN() + " - " + item.getTitolo());
					}
				}
			});

			// Visualizzazione nella casella selezionata
			libroCombo.setButtonCell(new ListCell<Libro>() {
				@Override
				protected void updateItem(Libro item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null) {
						setText(null);
					} else {
						setText(item.getISBN() + " - " + item.getTitolo());
					}
				}
			});

			// Data predefinita (30 giorni da oggi)
			DatePicker dataRestituzionePicker = new DatePicker();
			dataRestituzionePicker.setValue(LocalDate.now().plusDays(30));

			GridPane grid = new GridPane();
			grid.setHgap(10);
			grid.setVgap(10);
			grid.addRow(0, new Label("Studente:"), studenteCombo);
			grid.addRow(1, new Label("Libro:"), libroCombo);
			grid.addRow(2, new Label("Data prevista per la restituzione:"), dataRestituzionePicker);

			dialog.getDialogPane().setContent(grid);
			dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

			dialog.setResultConverter(button -> {
				if (button == ButtonType.OK) {
					Studente studente = studenteCombo.getValue();
					Libro libro = libroCombo.getValue();
					LocalDate data = dataRestituzionePicker.getValue();

					if (studente == null || libro == null || data == null) {
						mostraErrore("Compila tutti i campi",
							"Seleziona studente, libro e data");
						return null;
					}
					ArrayList<Object> risultati = new ArrayList<>();
					risultati.add(studente);
					risultati.add(libro);
					risultati.add(data);
					return risultati;

				} else {
					return null;
				}
			});

			Optional<ArrayList<Object>> result = dialog.showAndWait();

			if (result.isPresent()) {
				ArrayList<Object> dati = result.get();

				Studente studente = (Studente) dati.get(0);
				Libro libro = (Libro) dati.get(1);
				LocalDate data = (LocalDate) dati.get(2);

				boolean errore = false;

				// Controllo copie disponibili
				if (!errore) {
					Prestito prestitoAttivo = null;
					for (Prestito p : prestiti.getPrestiti()) {
						if (p.getStudente().getMatricola().equals(studente.getMatricola())
							&& p.getLibro().getISBN().equals(libro.getISBN())) {
							prestitoAttivo = p;
							break;
						}
					}
					if (prestitoAttivo == null) {
						mostraErrore("Prestito non trovato", "Non esiste un prestito attivo per questa coppia di studente e libro");
						errore = true;
					}

				}
				if (!errore) {
					prestiti.registraRestituzione(studente, libro);
					libro.aumentaCopie();;

					prestiti.stampaSuFile(FILE_PRESTITI);
					elenco.stampaSuFile(FILE_ELENCO);
					catalogo.stampaSuFile(FILE_CATALOGO);

					caricaDaCSV();

					prestitoRegistrato = true;
				}
			} else {
				break;
			}
		}
		if (prestitoRegistrato == true) {
			mostraMessaggio("Avviso ", "Restituzione registrata con successo ");
		}
	}

	@FXML
	public void handleIndietro() {
		try {
			App.setRoot(SCHERMATA_INIZIALE_FXML);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleAreaCatalogo() {
		try {
			App.setRoot(CATALOGO_FXML);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleAreaStudenti() {
		try {
			App.setRoot(STUDENTI_FXML);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void initialize(URL url, ResourceBundle rb
	) {
		elenco.leggiDaFile(FILE_ELENCO);
		catalogo.leggiDaFile(FILE_CATALOGO);
		prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);

		matricolaColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStudente().getMatricola()));
		ISBNColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getLibro().getISBN()));
		dataRestituzioneColumn.setCellValueFactory(c -> {
			LocalDate data = c.getValue().getDataPrevistaRestituzione();
			return new SimpleStringProperty(data.toString());
		});
		caricaDaCSV();
		prestitiTable.setRowFactory(tv -> new TableRow<Prestito>() {
			@Override
			protected void updateItem(Prestito p, boolean empty) {
				super.updateItem(p, empty);

				setStyle("");

				if (!empty && p != null) {
					LocalDate data = p.getDataPrevistaRestituzione();
					if (data != null && data.isBefore(LocalDate.now())) {
						//Colora la riga del prestito in ritardo
						setStyle("-fx-background-color: #ffb3b3;"); 
					}
				}
			}
		});

	}

	private void caricaDaCSV() {
		elenco.getElenco().clear();
		elenco.leggiDaFile(FILE_ELENCO);

		catalogo.getCatalogo().clear();
		catalogo.leggiDaFile(FILE_CATALOGO);

		prestiti.getPrestiti().clear();
		prestiti.leggiDaFile(FILE_PRESTITI, elenco, catalogo);

		ArrayList<Prestito> prestitiOrdinati = new ArrayList<>(prestiti.getPrestiti());
		Collections.sort(prestitiOrdinati);

		ObservableList<Prestito> righe = FXCollections.observableArrayList(prestitiOrdinati);
		prestitiTable.setItems(righe);
	}

	public void mostraErrore(String titolo, String messaggio) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Errore");
		alert.setHeaderText(titolo);
		alert.setContentText(messaggio);
		alert.showAndWait();
	}

	public void mostraMessaggio(String titolo, String messaggio) {
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Avviso");
		alert.setHeaderText(titolo);
		alert.setContentText(messaggio);
		alert.showAndWait();
	}

}
