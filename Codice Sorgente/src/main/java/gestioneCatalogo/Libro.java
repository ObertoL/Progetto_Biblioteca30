/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneCatalogo;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.time.LocalDate;

/**
 * @brief Rappresenta un libro nel catalogo
 * 
 * Modella un libro con ISBN, titolo, autori, data di pubblicazione
 * e gestione delle copie disponibili. Implementa Comparable per ordinamento
 * per titolo e utilizza equals/hashCode basati su ISBN.
 */
public class Libro implements Comparable<Libro> {

	private String ISBN;
	private String titolo;
	private List<Autore> autori;
	private LocalDate annoPubblicazione;
	private int maxCopie;
	private int copieDisponibili;

	/**
	 * @brief Crea un nuovo libro
	 * 
	 * Inizializza un libro con tutti gli attributi fondamentali.
	 * 
	 * @param ISBN L'ISBN del libro (formato 978/979 + 10 cifre)
	 * @param titolo Il titolo del libro
	 * @param autori Lista degli autori
	 * @param annoPubblicazione La data di pubblicazione
	 * @param copieDisponibili Il numero di copie attualmente disponibili
	 * @param maxCopie Il numero massimo di copie
	 * 
	 * @pre
	 *   - ISBN != null e valido secondo ValidatoreLibro
	 *   - titolo != null e non vuoto
	 *   - autori != null (può essere lista vuota)
	 *   - annoPubblicazione != null e non nel futuro
	 *   - copieDisponibili >= 0
	 *   - maxCopie > 0 e maxCopie >= copieDisponibili
	 * 
	 * @post
	 *   - this.ISBN == ISBN
	 *   - this.titolo == titolo
	 *   - this.autori è una copia di autori (non riferimento stesso)
	 *   - this.annoPubblicazione == annoPubblicazione
	 *   - this.copieDisponibili == copieDisponibili
	 *   - this.maxCopie == maxCopie
	 */
	public Libro(String ISBN, String titolo, List<Autore> autori, LocalDate annoPubblicazione, int copieDisponibili, int maxCopie) {
		this.ISBN = ISBN;
		this.titolo = titolo;
		this.autori = new ArrayList<>(autori);
		this.annoPubblicazione = annoPubblicazione;
		this.copieDisponibili = copieDisponibili;
		this.maxCopie = maxCopie;
	}

	/**
	 * @brief Ritorna l'ISBN del libro
	 * 
	 * @return L'ISBN (formato 978/979 + 10 cifre)
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno è valido secondo ValidatoreLibro
	 */
	public String getISBN() {
		return this.ISBN;
	}

	/**
	 * @brief Ritorna il titolo del libro
	 * 
	 * @return Il titolo del libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null e non vuoto
	 */
	public String getTitolo() {
		return this.titolo;
	}

	/**
	 * @brief Ritorna la lista degli autori
	 * 
	 * @return Lista dei libri che hanno scritto il libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno è una copia della lista originale
	 */
	public List<Autore> getAutori() {
		return this.autori;
	}

	/**
	 * @brief Ritorna la data di pubblicazione
	 * 
	 * @return La data di pubblicazione del libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno è una data nel passato o odierna
	 */
	public LocalDate getAnnoPubblicazione() {
		return this.annoPubblicazione;
	}

	/**
	 * @brief Ritorna il numero di copie disponibili
	 * 
	 * @return Il numero di copie attualmente disponibili per il prestito
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno >= 0
	 *   - ritorno <= maxCopie
	 */
	public int getNumeroCopieDisponibili() {
		return this.copieDisponibili;
	}

	/**
	 * @brief Ritorna il numero massimo di copie
	 * 
	 * @return Il numero massimo di copie che possono esistere del libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno > 0
	 *   - ritorno >= copieDisponibili
	 */
	public int getMaxCopie() {
		return this.maxCopie;
	}

	//SETTER
	/**
	 * @brief Modifica l'ISBN del libro
	 * 
	 * @param ISBN Il nuovo ISBN
	 * 
	 * @pre
	 *   - ISBN != null e valido secondo ValidatoreLibro
	 * 
	 * @post
	 *   - this.ISBN == ISBN
	 */
	public void setISBN(String ISBN) {
		this.ISBN = ISBN;
	}

	/**
	 * @brief Modifica il titolo del libro
	 * 
	 * @param titolo Il nuovo titolo
	 * 
	 * @pre
	 *   - titolo != null e non vuoto
	 * 
	 * @post
	 *   - this.titolo == titolo
	 */
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	/**
	 * @brief Modifica la lista degli autori
	 * 
	 * @param autori La nuova lista di autori
	 * 
	 * @pre
	 *   - autori != null
	 * 
	 * @post
	 *   - this.autori contiene una copia degli autori forniti
	 */
	public void setAutori(List<Autore> autori) {
		this.autori = autori;
	}

	/**
	 * @brief Modifica la data di pubblicazione
	 * 
	 * @param annoPubblicazione La nuova data di pubblicazione
	 * 
	 * @pre
	 *   - annoPubblicazione != null e non nel futuro
	 * 
	 * @post
	 *   - this.annoPubblicazione == annoPubblicazione
	 */
	public void setAnnoPubblicazione(LocalDate annoPubblicazione) {
		this.annoPubblicazione = annoPubblicazione;
	}

	/**
	 * @brief Modifica il numero di copie disponibili
	 * 
	 * @param copieDisponibili Il nuovo numero di copie disponibili
	 * 
	 * @pre
	 *   - copieDisponibili >= 0
	 *   - copieDisponibili <= maxCopie
	 * 
	 * @post
	 *   - this.copieDisponibili == copieDisponibili
	 */
	public void setCopieDisponibili(int copieDisponibili) {
		this.copieDisponibili = copieDisponibili;
	}

	/**
	 * @brief Modifica il numero massimo di copie
	 * 
	 * @param maxCopie Il nuovo numero massimo di copie
	 * 
	 * @pre
	 *   - maxCopie > 0
	 *   - maxCopie >= copieDisponibili
	 * 
	 * @post
	 *   - this.maxCopie == maxCopie
	 */
	public void setMaxCopie(int maxCopie) {
		this.maxCopie = maxCopie;
	}

	//Ricontrollare dopo refactoring
	@Override
	public int hashCode() {
		return Objects.hash(ISBN);
	}

	//Ricontrollare dopo refactoring
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || obj.getClass() != this.getClass()) {
			return false;
		}
		Libro libro = (Libro) obj;
		return Objects.equals(libro.getISBN(), this.getISBN());
	}

	/**
	 * @brief Aumenta il numero di copie disponibili di 1
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - copieDisponibili aumentato di 1
	 *   - copieDisponibili <= maxCopie
	 */
	public void aumentaCopie() {
		if (this.copieDisponibili < this.maxCopie) {
			this.copieDisponibili++;
		}
	}
	/**
	 * @brief Diminuisce il numero di copie disponibili di 1
	 * 
	 * Solo se ci sono copie disponibili (> 0). Non effettua alcuna operazione se
	 * copieDisponibili è già 0.
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - se copieDisponibili > 0: copieDisponibili diminuito di 1
	 *   - se copieDisponibili == 0: non modificato
	 *   - copieDisponibili >= 0
	 */
	public void diminuisciCopie() {
		if (this.copieDisponibili > 0) {
			this.copieDisponibili--;
		}
	}

	/**
	 * @brief Aggiunge un autore al libro
	 * 
	 * @param aut L'autore da aggiungere
	 * 
	 * @pre
	 *   - aut != null
	 * 
	 * @post
	 *   - autori.contains(aut) == true
	 *   - autori.size() aumentato di 1
	 */
	public void aggiungiAutore(Autore aut) {
		autori.add(aut);
	}

	/**
	 * @brief Confronta due libri per ordinamento
	 * 
	 * Ordina per titolo in ordine alfabetico (case-sensitive).
	 * 
	 * @param altro Il libro con cui confrontare
	 * 
	 * @return
	 *   - negativo se this.titolo < altro.titolo
	 *   - zero se this.titolo == altro.titolo
	 *   - positivo se this.titolo > altro.titolo
	 * 
	 * @pre
	 *   - altro != null
	 * 
	 * @post
	 *   - ritorno è -1, 0 o 1
	 *   - ordinamento per titolo
	 *   - stato dell'oggetto non modificato
	 */
	@Override
	public int compareTo(Libro altro) {
		return this.titolo.compareTo(altro.getTitolo());
	}

	/**
	 * @brief Converte il libro in una stringa leggibile
	 * 
	 * Formato: Libro{ISBN='...', titolo='...', autori=[...], annoPubblicazione=..., copieDisponibili=...}
	 * 
	 * @return Stringa rappresentativa del libro
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno contiene ISBN, titolo, autori, data, copie
	 *   - stato dell'oggetto non modificato
	 */
	@Override
	public String toString() {
		return "Libro{"
			+ "ISBN='" + this.ISBN + '\''
			+ ", titolo='" + this.titolo + '\''
			+ ", autori=" + this.autori.toString()
			+ ", annoPubblicazione=" + this.annoPubblicazione
			+ ", copieDisponibili=" + this.copieDisponibili
			+ '}';
	}
}
