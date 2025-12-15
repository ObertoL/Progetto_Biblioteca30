package gestioneCatalogo;

import java.util.ArrayList;
import java.lang.StringBuilder;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collections;
import java.time.LocalDate;
import java.util.List;

/**
 * @brief Gestisce un catalogo di libri
 * 
 * Fornisce operazioni CRUD per la gestione dei libri del catalogo.
 * Supporta ricerca per ISBN e persistenza su file in formato CSV.
 */
public class Catalogo {

	private ArrayList<Libro> catalogo = new ArrayList<>();

	/**
	 * @brief Ritorna il catalogo di libri
	 * 
	 * @return ArrayList contenente tutti i libri del catalogo
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno contiene gli stessi libri del catalogo
	 */
	public ArrayList<Libro> getCatalogo() {
		return this.catalogo;
	}

	/**
	 * @brief Converte il catalogo in una stringa formato CSV
	 * 
	 * Ordina i libri per titolo e genera una stringa in formato CSV.
	 * 
	 * @return Stringa con formato: ISBN;titolo;autori;anno;copie;maxCopie\n per ogni libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - catalogo ordinato per titolo
	 *   - catalogo non permanentemente modificato in ordine
	 */
	@Override
	public String toString() {
		Collections.sort(this.catalogo);
		StringBuilder sb = new StringBuilder();
		for (Libro libro : catalogo) {
			sb.append(libro.getISBN());
			sb.append(";");
			sb.append(libro.getTitolo());
			sb.append(";");
			sb.append(libro.getAutori());
			sb.append(";");
			sb.append(libro.getAnnoPubblicazione());
			sb.append(";");
			sb.append(libro.getNumeroCopieDisponibili());
			sb.append(";");
			sb.append(libro.getMaxCopie());
			sb.append("\n");
		}
		return sb.toString();
	}

	/**
	 * @brief Aggiunge un libro al catalogo
	 * 
	 * Inserisce un nuovo libro nella collezione.
	 * 
	 * @param l Il libro da aggiungere
	 * 
	 * @pre
	 *   - l != null
	 *   - l è un Libro valido
	 * 
	 * @post
	 *   - catalogo.contains(l) == true
	 *   - catalogo.size() == size_precedente + 1
	 */
	public void aggiungiLibro(Libro l) {
		catalogo.add(l);
	}

	/**
	 * @brief Rimuove un libro dal catalogo
	 * 
	 * Elimina un libro dalla collezione.
	 * 
	 * @param l Il libro da rimuovere
	 * 
	 * @pre
	 *   - l != null
	 *   - l presente nel catalogo
	 * 
	 * @post
	 *   - catalogo.contains(l) == false
	 *   - catalogo.size() == size_precedente - 1
	 */
	public void rimuoviLibro(Libro l) {
		catalogo.remove(l);
	}

	/**
	 * @brief Modifica un libro nel catalogo
	 * 
	 * Sostituisce un libro con uno nuovo (mantiene la dimensione del catalogo).
	 * 
	 * @param libroVecchio Il libro da sostituire
	 * @param libroNuovo Il libro con cui sostituire
	 * 
	 * @pre
	 *   - libroVecchio != null
	 *   - libroVecchio presente nel catalogo
	 *   - libroNuovo != null
	 * 
	 * @post
	 *   - catalogo.contains(libroVecchio) == false
	 *   - catalogo.contains(libroNuovo) == true
	 *   - catalogo.size() invariato
	 */
	public void modificaLibro(Libro libroVecchio, Libro libroNuovo) {
		this.catalogo.remove(libroNuovo);
		this.catalogo.add(libroVecchio);
	}

	/**
	 * @brief Ricerca un libro per ISBN
	 * 
	 * Cerca un libro nel catalogo usando l'ISBN come chiave di ricerca.
	 * 
	 * @param ISBN L'ISBN da cercare
	 * 
	 * @return Il Libro trovato, null se non presente
	 * 
	 * @pre
	 *   - ISBN != null e non vuoto
	 *   - ISBN valido secondo ValidatoreLibro
	 * 
	 * @post
	 *   - se ritorna L != null: L.getISBN().equals(ISBN)
	 *   - se ritorna null: nessun libro con questo ISBN
	 *   - catalogo non modificato
	 */
	public Libro trovaLibro(String ISBN){
		for(Libro l : catalogo){
			if(l.getISBN().equals(ISBN)){
				return l;
			}
		}
		return null;
	}

	/**
	 * @brief Carica il catalogo da un file CSV
	 * 
	 * Legge libri da file CSV e li aggiunge al catalogo.
	 * Il catalogo corrente viene svuotato prima della lettura.
	 * 
	 * @param nomeFile Il percorso del file CSV
	 * 
	 * @pre
	 *   - nomeFile != null e non vuoto
	 *   - file deve esistere con formato valido
	 *   - righe: ISBN;Titolo;Autori;Anno;CopieDisp;MaxCopie
	 * 
	 * @post
	 *   - catalogo contiene i libri caricati da file
	 *   - solo libri con dati validi sono inseriti
	 *   - libri con dati non validi sono scartati
	 */
	public void leggiDaFile(String nomeFile) {
		catalogo.clear();
		try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
			String linea;
			boolean primaRiga = true;

			while ((linea = reader.readLine()) != null) {
				if (primaRiga) {
					primaRiga = false;
					continue;
				}

				String[] dati = linea.split(";");
				if (dati.length < 6) {
					continue;  //Ora controlla 6 colonne
				}
				try {
					String isbn = dati[0].trim().replace("'", "");
					String titolo = dati[1].trim();
					String autoriString = dati[2].trim();
					LocalDate anno = LocalDate.parse(dati[3].trim());
					int copieDisponibili = Integer.parseInt(dati[4].trim());
					int maxCopie = Integer.parseInt(dati[5].trim());  // ← NUOVA COLONNA

					// ===== PARSING AUTORI: "Nomi, Cognome | Nomi2, Cognome2" =====
					ArrayList<Autore> autori = new ArrayList<>();

					if (!autoriString.isEmpty()) {
						String[] autoriArray = autoriString.split("\\|");

						for (String autoreString : autoriArray) {
							String nomiTrim = autoreString.trim();
							String[] nomeParti = nomiTrim.split(",");

							if (nomeParti.length == 2) {
								String nome = nomeParti[0].trim();
								String cognome = nomeParti[1].trim();
								autori.add(new Autore(nome, cognome));
							} else if (nomeParti.length == 1) {
								autori.add(new Autore("", nomiTrim));
							}
						}
					}

					Libro libro = new Libro(isbn, titolo, autori, anno, copieDisponibili, maxCopie);
					catalogo.add(libro);

				} catch (Exception e) {
					System.out.println("Errore: " + e.getMessage());
				}
			}
		} catch (IOException e) {
			System.out.println("Errore: " + e.getMessage());
			e.printStackTrace();
		}
	}

	/**
	 * @brief Salva il catalogo su un file CSV
	 * 
	 * Scrive tutti i libri del catalogo su file in formato CSV.
	 * 
	 * @param nomeFile Il percorso del file di output
	 * 
	 * @pre
	 *   - nomeFile != null e non vuoto
	 *   - percorso accessibile per scrittura
	 * 
	 * @post
	 *   - file creato/sovrascritto con dati catalogo
	 *   - catalogo non modificato
	 *   - intestazione CSV: ISBN;Titolo;Autori;Anno;CopieDisp;MaxCopie
	 */
	public void stampaSuFile(String nomeFile) {
		try {
			try (BufferedWriter write = new BufferedWriter(new FileWriter(nomeFile))) {

				// INTESTAZIONE
				write.write("ISBN;Titolo;Autori;Anno di pubblicazione;Numero di copie Disponibili;Numero massimo di copie in biblioteca");
				write.write("\n");

				// DATI
				for (Libro l : catalogo) {

					StringBuilder riga = new StringBuilder();

					riga.append("'");
					riga.append(l.getISBN());
					riga.append("'");
					riga.append(";");
					riga.append(l.getTitolo());
					riga.append(";");

					// AUTORI - formato: "Nomi, Cognome | Nomi2, Cognome2"
					List<Autore> autori = l.getAutori();
					StringBuilder autoriStr = new StringBuilder();

					for (int i = 0; i < autori.size(); i++) {
						Autore a = autori.get(i);

						autoriStr.append(a.getNomi());
						autoriStr.append(", ");
						autoriStr.append(a.getCognome());

						if (i < autori.size() - 1) {
							autoriStr.append(" | ");
						}
					}

					riga.append(autoriStr.toString());
					riga.append(";");

					// Anno
					riga.append(l.getAnnoPubblicazione().toString());
					riga.append(";");

					// Copie disponibili
					riga.append(String.valueOf(l.getNumeroCopieDisponibili()));
					riga.append(";");

					// Max copie
					riga.append(String.valueOf(l.getMaxCopie()));

					// Scrivi la riga
					write.write(riga.toString());
					write.write("\n");
				}

			} catch (IOException e) {
				System.out.println("Errore: " + e.getMessage());
				e.printStackTrace();
			}
		} catch (Exception e) {
			System.out.println("Errore: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
