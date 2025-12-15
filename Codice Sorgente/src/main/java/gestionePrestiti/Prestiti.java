/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionePrestiti;

import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Map;

import gestioneStudenti.Studente;
import gestioneStudenti.Elenco;
import gestioneCatalogo.Libro;
import gestioneCatalogo.Catalogo;

/**
 * @brief Gestisce una collezione di prestiti
 * 
 * Fornisce operazioni CRUD per la gestione dei prestiti e operazioni di
 * registrazione della restituzione di libri. Supporta persistenza su file.
 * 
 */
public class Prestiti {

	private ArrayList<Prestito> prestiti;

	/**
	 * @brief Crea una nuova collezione di prestiti vuota
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - prestiti != null
	 *   - prestiti.isEmpty() == true
	 */
	public Prestiti() {
		this.prestiti = new ArrayList<>();
	}

	/**
	 * @brief Ritorna la lista dei prestiti
	 * 
	 * @return ArrayList contnente tutti i prestiti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno contine gli stessi prestiti della collezione
	 */
	public ArrayList<Prestito> getPrestiti(){
		return this.prestiti;
	}

	/**
	 * @brief Registra un nuovo prestito
	 * 
	 * Aggiunge un prestito alla collezione e lo associa allo studente
	 * 
	 * @param p Il prestito da registrare
	 * 
	 * @pre
	 *   - p != null
	 *   - p è un Prestito valido (studente, libro, data non null)
	 * 
	 * @post
	 *   - prestiti.contains(p) == true
	 *   - prestiti.size() == size_precedente + 1
	 *   - p è aggiunto alla lista prestiti dello studente
	 */
	public void registraPrestito(Prestito p) {
		this.prestiti.add(p);
		p.getStudente().aggiungiPrestito(p);
	}

	/**
	 * @brief Modifica i dati di un prestito
	 * 
	 * Rimuove il prestito vecchio e lo sostituisce con il nuovo.
	 * 
	 * @param prestitoVecchio Il prestito da sostituire
	 * @param prestitoNuovo Il prestito con i nuovi dati
	 * 
	 * @pre
	 *   - prestitoVecchio != null
	 *   - prestitoVecchio presente nella collezione
	 *   - prestitoNuovo != null
	 *   - prestitoNuovo dati validi
	 * 
	 * @post
	 *   - prestiti.contains(prestitoVecchio) == false
	 *   - prestiti.contains(prestitoNuovo) == true
	 *   - prestiti.size() invariato
	 */
	public void modificaDatiPrestito(Prestito prestitoVecchio, Prestito prestitoNuovo) {
		this.prestiti.remove(prestitoVecchio);
		this.prestiti.add(prestitoNuovo);
	}

	/**
	 * @brief Elimina un prestito dalla collezione
	 * 
	 * Rimuove il prestito dalla collezione e dallo studente associato.
	 * 
	 * @param p Il prestito da eliminare
	 * 
	 * @pre
	 *   - p != null
	 *   - p presente nella collezione
	 * 
	 * @post
	 *   - prestiti.contains(p) == false
	 *   - prestiti.size() == size_precedente - 1
	 *   - p rimosso dalla lista prestiti dello studente
	 */
	public void eliminaPrestito(Prestito p) {
		p.getStudente().rimuoviPrestito(p);
		this.prestiti.remove(p);
	}

	/**
	 * @brief Registra la restituzione di un libro
	 * 
	 * Rimuove il prestito relativo al libro dello studente specificato.
	 * Aggiorna sia la collezione prestiti che la lista prestiti dello studente.
	 * 
	 * @param studente Lo studente che restituisce il libro
	 * @param libro Il libro restituito
	 * 
	 * @pre
	 *   - studente != null
	 *   - libro != null
	 *   - esiste un prestito per questa coppia studente-libro
	 * 
	 * @post
	 *   - prestito rimosso dalla collezione prestiti
	 *   - prestito rimosso dalla lista prestiti dello studente
	 *   - prestiti.size() diminuito di 1 (se prestito trovato)
	 */
	public void registraRestituzione(Studente studente, Libro libro) {
		Prestito prestitoDaRimuovere = null;
		for (Prestito p : prestiti) {
			if (p.getStudente().getMatricola().equals(studente.getMatricola())
				&& p.getLibro().getISBN().equals(libro.getISBN())) {
				prestitoDaRimuovere = p;
				break;
			}
		}

		if (prestitoDaRimuovere != null) {
			prestiti.remove(prestitoDaRimuovere);
		}

		Prestito prestitoStudente = null;
		for (Prestito p : studente.getPrestiti()) {
			if (p.getLibro().getISBN().equals(libro.getISBN())) {
				prestitoStudente = p;
				break;
			}
		}

		if (prestitoStudente != null) {
			studente.rimuoviPrestito(prestitoStudente);
		}
	}

	/**
	 * @brief Ricerca un prestito per studente e libro
	 * 
	 * Cerca un prestito specifico usando matricola dello studente e ISBN del libro.
	 * 
	 * @param matricola La matricola dello studente
	 * @param ISBN L'ISBN del lbro
	 * 
	 * @return Il Prestito trovato, null se non presente
	 * 
	 * @pre
	 *   - matricola != null e vlida
	 *   - ISBN != null e valido
	 * 
	 * @post
	 *   - se ritorna P != null: P.getStudente().getMatricola() == matricola && P.getLibro().getISBN() == ISBN
	 *   - se ritorna null: nessun prestto con questa coppia
	 *   - collezione non modificata
	 */
	public Prestito trovaPrestito(String matricola, String ISBN) {
		for (Prestito p : prestiti) {
			if (p.getStudente().getMatricola().equals(matricola)
				&& p.getLibro().getISBN().equals(ISBN)) {
				return p;
			}
		}
		return null;
	}

	/**
	 * @brief Converte la collezione in una stringa formato CSV
	 * 
	 * @return Stringa con formato: matricola;ISBN;data\n per ogni prestito
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - collezione non modificata
	 */
	@Override
	//cambiare metodo
	public String toString() {
		Collections.sort(this.prestiti);
		StringBuilder sb = new StringBuilder();
		for (Prestito p : prestiti) {
			sb.append(p.getStudente().getMatricola());
			sb.append(";");
			sb.append(p.getLibro().getISBN());
			sb.append(";");
			sb.append(p.getDataPrevistaRestituzione());
			sb.append("\n");
		}
		return sb.toString();
	}

	/**
	 * @brief Salva la collezione di prestiti su file CSV
	 * 
	 * Scrive i prestiti ordinati per data prevista di restituzione su file.
	 * 
	 * @param nomeFile Il percorso del file di output
	 * 
	 * @pre
	 *   - nomeFile != null e non vuoto
	 *   - percorso accessibile per scrittura
	 * 
	 * @post
	 *   - file creato/sovrascritto con dati prestiti ordinati
	 *   - collezione non modificata
	 */
	public void stampaSuFile(String nomeFile) {
		Collections.sort(this.prestiti);
		try (BufferedWriter write = new BufferedWriter(new FileWriter(nomeFile))) {
			write.write("MATRICOLA;ISBN;DATA PREVISTA DI RESTITUZIONE\n");
			write.write(this.toString());
		} catch (IOException e) {
			System.err.println("Errore: " + e);
		}
	}

	/**
	 * @brief Carica prestiti da file CSV
	 * 
	 * Legge prestiti da file e li aggiunge alla collezione.
	 * Associa i prestiti agli studenti e ai libri tramite elenco e catalogo.
	 * 
	 * @param nomeFile Il percorso del file di input
	 * @param elenco L'elenco degli studenti
	 * @param catalogo Il catalogo dei libri
	 * 
	 * @pre
	 *   - nomeFile != null e non vuoto
	 *   - file deve esistere con formato valido
	 *   - elenco != null
	 *   - catalogo != null
	 * 
	 * @post
	 *   - prestiti caricati dalla file aggiunto alla collezione
	 *   - solo prestiti con studente e libro validi sono inseriti
	 *   - prestiti associati agli studenti corrispondenti
	 */
	public void leggiDaFile(String nomeFile, Elenco elenco, Catalogo catalogo) {
		try (BufferedReader read = new BufferedReader(new FileReader(nomeFile))) {
			String linea;
			boolean primaLinea = true;
			while ((linea = read.readLine()) != null) {
				if (primaLinea) {
					primaLinea = false;
					continue;
				}

				String[] campi = linea.split(";");
				// Dati base studente
				if (campi.length >= 3) {
					String matricola = campi[0].trim();
					String ISBN = campi[1].trim();
					String dataPrevistaRestituzione = campi[2].trim();

					LocalDate data = LocalDate.parse(dataPrevistaRestituzione);

					Studente studente = elenco.trovaStudente(matricola);
					Libro libro = catalogo.trovaLibro(ISBN);
					if (studente != null && libro != null) {
						Prestito prestito = new Prestito(studente, libro, data);
						this.prestiti.add(prestito);
					}
				} else {
					System.err.println("Lo studente o il libro non `e stato trovato");
				}
			}
		} catch (IOException e) {
			System.err.println("Errore: " + e);
		}
	}
}
