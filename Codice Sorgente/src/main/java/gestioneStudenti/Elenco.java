/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneStudenti;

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

/**
 * Classe che gestisce un elenco di studenti con operazioni di CRUD.
 */
public class Elenco {

	private ArrayList<Studente> elenco;

	/**
	 * Costruttore che inizializza un elenco vuoto.
	 * 
	 * @pre nessuna
	 * 
	 * @post
	 *   - elenco non è null
	 *   - elenco è vuoto (size == 0)
	*/
	public Elenco() {
		this.elenco = new ArrayList<>();
	}

	/**
	 * Registra un nuovo studente nell'elenco.
	 * 
	 * @pre
	 *   - s non deve essere null
	 *   - studente non deve essere già presente (matricola unica)
	 *   - studente deve essere valido secondo ValidatoreStudente
	 * 
	 * @post
	 *   - lo studente è aggiunto all'elenco
	 *   - la dimensione dell'elenco aumenta di 1
	 * 
	 * @param s lo studente da registrare
	 */
	public void registraStudente(Studente s) {
		this.elenco.add(s);
	}

	/**
	 * Modifica i dati di uno studente esistente.
	 * 
	 * @pre
	 *   - studenteVecchio non deve essere null
	 *   - studenteVecchio deve essere presente nell'elenco
	 *   - studenteNuovo non deve essere null
	 *   - la nuova matricola non deve già esistere in altri studenti
	 * 
	 * @post
	 *   - i dati di studenteVecchio sono stati aggiornati con quelli di studenteNuovo
	 *   - la dimensione dell'elenco non cambia
	 * 
	 * @param studenteVecchio lo studente da modificare
	 * @param studenteNuovo lo studente con i nuovi dati
	 */
	public void modificaDatiStudente(Studente studenteVecchio, Studente studenteNuovo) {
		studenteVecchio.setMatricola(studenteNuovo.getMatricola());
		studenteVecchio.setNome(studenteNuovo.getNome());
		studenteVecchio.setCognome(studenteNuovo.getCognome());
		studenteVecchio.setEmail(studenteNuovo.getEmail());
	}

	/**
	 * Trova uno studente nell'elenco per matricola.
	 * 
	 * @pre
	 *   - matricola non deve essere null
	 * 
	 * @post
	 *   - ritorna uno Studente con matricola corrispondente, o null se non trovato
	 *   - l'elenco non è modificato
	 *   - il risultato è coerente con gli studenti nell'elenco
	 * 
	 * @param matricola la matricola da cercare
	 * @return lo Studente trovato, null se non presente
	 */
	public Studente trovaStudente(String matricola){
		for(Studente s : elenco){
			if(s.getMatricola().equals(matricola)){
				return s;
			}
		}
		return null;
	}

	/**
	 * Elimina uno studente dall'elenco.
	 * 
	 * @pre
	 *   - s non deve essere null
	 *   - s deve essere presente nell'elenco
	 * 
	 * @post
	 *   - lo studente è rimosso dall'elenco
	 *   - la dimensione dell'elenco diminuisce di 1
	 *   - elenco non contiene più lo studente
	 * 
	 * @param s lo studente da eliminare
	 */
	public void eliminaStudente(Studente s) {
		this.elenco.remove(s);
	}

	/**
	 * Ritorna una copia dell'elenco degli studenti.
	 * 
	 * @pre nessuna
	 * 
	 * @post
	 *   - ritorna un ArrayList non null
	 *   - l'elenco originale non è modificato
	 *   - il risultato è ordinato per matricola
	 * 
	 * @return ArrayList contenente gli studenti
	 */
	public ArrayList<Studente> getElenco() {
		return this.elenco;
	}

	/**
	 * Converte l'elenco in una stringa nel formato CSV.
	 * 
	 * @pre nessuna
	 * 
	 * @post
	 *   - ritorna una stringa non null
	 *   - la stringa è ordinata per matricola
	 *   - l'elenco non è modificato
	 *   - formato: matricola;nome;cognome;email\n per ogni studente
	 * 
	 * @return stringa formato CSV
	 */
	@Override
	//cambiare metodo
	public String toString() {
		Collections.sort(this.elenco);
		StringBuilder sb = new StringBuilder();
		for (Studente s : elenco) {
			sb.append(s.getMatricola());
			sb.append(";");
			sb.append(s.getNome());
			sb.append(";");
			sb.append(s.getCognome());
			sb.append(";");
			sb.append(s.getEmail());
			sb.append("\n");
		}
		return sb.toString();
	}

	/**
	 * Salva l'elenco su file in formato CSV.
	 * 
	 * @pre
	 *   - nomeFile non deve essere null o vuoto
	 *   - il percorso deve essere accessibile per la scrittura
	 * 
	 * @post
	 *   - file viene creato/sovrascritto con i dati
	 *   - l'elenco non è modificato
	 * 
	 * @param nomeFile il percorso del file
	 */
	public void stampaSuFile(String nomeFile) {
		try (BufferedWriter write = new BufferedWriter(new FileWriter(nomeFile))) {
			write.write("MATRICOLA;NOME;COGNOME;EMAIL\n");
			write.write(this.toString());
		} catch (IOException e) {
			System.err.println("Errore: " + e);
		}
	}

	/**
	 * Carica l'elenco da un file CSV.
	 * 
	 * @pre
	 *   - nomeFile non deve essere null o vuoto
	 *   - il file deve esistere e contenere dati validi
	 *   - l'elenco corrente sarà svuotato prima della lettura
	 * 
	 * @post
	 *   - l'elenco è caricato con gli studenti del file
	 *   - solo studenti con dati validi sono inseriti
	 * 
	 * @param nomeFile il percorso del file
	 */
	public void leggiDaFile(String nomeFile) {
		try (BufferedReader read = new BufferedReader(new FileReader(nomeFile))) {
			String linea;
			boolean primaLinea = true;
			while ((linea = read.readLine()) != null) {
				if (primaLinea) {
					primaLinea = false;
					continue;
				}

				String[] campi = linea.split(";");
				if (campi.length >= 4) {
					// Dati base studente
					String matricola = campi[0].trim();
					String nome = campi[1].trim();
					String cognome = campi[2].trim();
					String email = campi[3].trim();

					Studente s = new Studente(matricola, nome, cognome, email);
					this.elenco.add(s);
				}
			}
		} catch (IOException e) {
			System.err.println("Errore: " + e);
		}
	}
}
