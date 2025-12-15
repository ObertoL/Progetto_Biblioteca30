/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionePrestiti;

import gestioneStudenti.Studente;
import gestioneCatalogo.Libro;

import java.time.LocalDate;

/**
 * @brief Rappresenta un prestito di un libro da parte di uno studente
 * 
 * Modella un prestito con lo studente che prende in prestito, il libro,
 * e la data prevista di restituzione. Implementa Comparable per ordinamento
 * per data di restituzione.
 */
public class Prestito implements Comparable<Prestito> {

	private Studente studente;
	private Libro libro;
	private LocalDate dataPrevistaRestituzione;

	/**
	 * @brief Crea un nuovo prestito
	 * 
	 * Inizializza un prestito con i tre attributi fondamentali: studente,
	 * libro e data prevista di restituzione.
	 * 
	 * @param studente Lo studente che prende in prestito
	 * @param libro Il libro in prestito
	 * @param dataPrevistaRestituzione La data prevista di restituzione
	 * 
	 * @pre
	 *   - studente != null
	 *   - libro != null
	 *   - dataPrevistaRestituzione != null
	 *   - dataPrevistaRestituzione > oggi (data futura)
	 * 
	 * @post
	 *   - this.studente == studente
	 *   - this.libro == libro
	 *   - this.dataPrevistaRestituzione == dataPrevistaRestituzione
	 */
	public Prestito(Studente studente, Libro libro, LocalDate dataPrevistaRestituzione) {
		this.studente = studente;
		this.libro = libro;
		this.dataPrevistaRestituzione = dataPrevistaRestituzione;
	}

	/**
	 * @brief Ritorna lo studente del prestito
	 * 
	 * @return Lo studente che ha preso in prestito il libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno è lo stesso oggetto passato nel costruttore
	 */
	public Studente getStudente() {
		return this.studente;
	}

	/**
	 * @brief Ritorna il libro del prestito
	 * 
	 * @return Il libro in prestito
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno è lo stess oggetto passato nel costruttore
	 */
	public Libro getLibro() {
		return this.libro;
	}

	/**
	 * @brief Ritorna la data prevista di restituzione
	 * 
	 * @return La data prevista per la restituzione del libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 */
	public LocalDate getDataPrevistaRestituzione() {
		return this.dataPrevistaRestituzione;
	}

	//Setter
	/**
	 * @brief Modifica lo studente del prestito
	 * 
	 * @param studente Il nuovo studente
	 * 
	 * @pre
	 *   - studente != null
	 * 
	 * @post
	 *   - this.studente == studente
	 */
	public void setStudente(Studente studente) {
		this.studente = studente;
	}

	/**
	 * @brief Modifica il libro del prestito
	 * 
	 * @param libro Il nuovo libro
	 * 
	 * @pre
	 *   - libro != null
	 * 
	 * @post
	 *   - this.libro == libro
	 */
	public void setLibro(Libro libro) {
		this.libro = libro;
	}

	/**
	 * @brief Modifica la data prevista di restituzione
	 * 
	 * @param dataPrevistaRestituzione La nuova data prevista
	 * 
	 * @pre
	 *   - dataPrevistaRestituzione != null
	 * 
	 * @post
	 *   - this.dataPrevistaRestituzione == dataPrevistaRestituzione
	 */
	public void setDataPrevistaRestituzione(LocalDate dataPrevistaRestituzione) {
		this.dataPrevistaRestituzione = dataPrevistaRestituzione;
	}

	/**
	 * @brief Confronta due prestiti per ordinamento
	 * 
	 * Ordina in base alla data prevista di restituzione in ordine crescente
	 * (prestiti con data più vicina vengono prima).
	 * 
	 * @param p Il prestito con cui confrontare
	 * 
	 * @return
	 *   - negativo se this < p (restituzione più vicina)
	 *   - zero se this == p (stessa data restituzione)
	 *   - positivo se this > p (restituzione più lontana)
	 * 
	 * @pre
	 *   - p != null
	 *   - p è un Prestito valido
	 * 
	 * @post
	 *   - ritorno è -1, 0, o 1
	 */
	@Override
	public int compareTo(Prestito p) {
		int comp = this.dataPrevistaRestituzione.compareTo(p.getDataPrevistaRestituzione());
		return comp;
	}

	/**
	 * @brief Converte il prestito in una stringa leggibile
	 * 
	 * Formato: Prestito{Studente=nome cognome, Libro=titolo, DataPrevistaRestituzione=data}
	 * 
	 * @return Stringa rappresentativa del prestito
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno contiene nome e cognome studente
	 *   - ritorno contiene titolo del libro
	 *   - ritorno contiene data prevista restituzione
	 */
	@Override
	public String toString() {
		return "Prestito{"
			+ "Studente=" + studente.getNome() + " " + studente.getCognome()
			+ ", Libro=" + libro.getTitolo()
			+ ", DataPrevistaRestituzione=" + dataPrevistaRestituzione
			+ '}';
	}
}
