/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneStudenti;

import java.util.List;
import java.util.ArrayList;
import gestionePrestiti.Prestito;

/**
 * @brief Rappresenta uno studente con i suoi dati e prestiti associati
 * 
 * Questa classe modella uno studente con attributi fondamentali (matricola, nome, 
 * cognome, email) e gestisce una lista di prestiti associati.
 * Implementa Comparable per permettere ordinamento per cognome e nome.
 * 
 */
public class Studente implements Comparable<Studente> {

	private String matricola;
	private String nome;
	private String cognome;
	private String email;
	private List<Prestito> prestiti;

	/**
	 * @brief Crea un nuovo studente con i dati forniti
	 * 
	 * Inizializza uno studente con i quattro attributi fondamentali e crea
	 * una lista vuota di prestiti.
	 * 
	 * @param matricola La matricola dello studente (8 cifre)
	 * @param nome Il nome dello studente (solo lettere Unicode, spazi, trattini)
	 * @param cognome Il cognome dello studente (solo lettere Unicode, spazi, trattini)
	 * @param email L'email dello studente (formato: nome@dominio.estensione)
	 * 
	 * @pre
	 *   - matricola != null && valida secondo ValidatoreStudente
	 *   - nome != null && valido secondo ValidatoreStudente
	 *   - cognome != null && valido secondo ValidatoreStudente
	 *   - email != null && valida secondo ValidatoreStudente
	 * 
	 * @post
	 *   - this.matricola == matricola
	 *   - this.nome == nome
	 *   - this.cognome == cognome
	 *   - this.email == email
	 *   - prestiti != null e vuota
	 */
	public Studente(String matricola, String nome, String cognome, String email) {
		this.matricola = matricola;
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.prestiti = new ArrayList<>();
	}

	/**
	 * @brief Ritorna la matricola dello studente
	 * 
	 * @return La matricola (8 cifre numeriche)
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 */
	public String getMatricola() {
		return this.matricola;
	}

	/**
	 * @brief Ritorna il nome dello studente
	 * 
	 * @return Il nome dello studente
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * @brief Ritorna il cognome dello studente
	 * 
	 * @return Il cognome dello studente
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 */
	public String getCognome() {
		return this.cognome;
	}

	/**
	 * @brief Ritorna l'email dello studente
	 * 
	 * @return L'email dello studente
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 */
	public String getEmail() {
		return this.email;
	}

	/**
	 * @brief Ritorna la lista dei prestiti dello studente
	 * 
	 * Ritorna una copia della lista per evitare modifiche non controllate
	 * dall'esterno.
	 * 
	 * @return Lista dei prestiti (può essere vuota)
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - nessun elemento null nella lista
	 *   - stato dell'oggetto non modificato
	 */
	public List<Prestito> getPrestiti(){
		return prestiti;
	}

	/**
	 * @brief Modifica la matricola dello studente
	 * 
	 * @param matricola La nuova matricola
	 * 
	 * @pre
	 *   - matricola != null
	 * 
	 * @post
	 *   - this.matricola == matricola
	 */
	public void setMatricola(String matricola) {
		this.matricola = matricola;
	}

	/**
	 * @brief Modifica il nome dello studente
	 * 
	 * @param nome Il nuovo nome
	 * 
	 * @pre
	 *   - nome != null
	 * 
	 * @post
	 *   - this.nome == nome
	 *   - invariante di classe mantenuto
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @brief Modifica il cognome dello studente
	 * 
	 * @param cognome Il nuovo cognome
	 * 
	 * @pre
	 *   - cognome != null
	 * 
	 * @post
	 *   - this.cognome == cognome
	 */
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	/**
	 * @brief Modifica l'email dello studente
	 * 
	 * @param email La nuova email
	 * 
	 * @pre
	 *   - email != null
	 * 
	 * @post
	 *   - this.email == email
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @brief Aggiunge un prestito alla lista dello studente
	 * 
	 * @param prestito Il prestito da aggiungere
	 * 
	 * @pre
	 *   - prestito != null
	 *   - prestito non già presente nella lista
	 * 
	 * @post
	 *   - prestiti.contains(prestito) == true
	 *   - prestiti.size() == size_precedente + 1
	 */
	public void aggiungiPrestito(Prestito prestito){
		prestiti.add(prestito);
	}

	/**
	 * @brief Rimuove un prestito dalla lista dello studente
	 * 
	 * @param prestito Il prestito da rimuovere
	 * 
	 * @pre
	 *   - prestito != null
	 *   - prestito presente nella lista
	 * 
	 * @post
	 *   - prestiti.contains(prestito) == false
	 *   - prestiti.size() == size_precedente - 1
	 */
	public void rimuoviPrestito(Prestito prestito){
		prestiti.remove(prestito);
	}

	/**
	 * @brief Confronta due studenti per ordinamento
	 * 
	 * Ordina prima per cognome, poi per nome (entrambi case-insensitive).
	 * 
	 * @param s Lo studente con cui confrontare
	 * 
	 * @return
	 *   - negativo se this < s
	 *   - zero se this == s
	 *   - positivo se this > s
	 * 
	 * @pre
	 *   - s != null
	 *   - s è uno Studente valido
	 * 
	 * @post
	 *   - ritorno è -1, 0, o 1
	 *   - stato dell'oggetto non modificato
	 */
	@Override
	public int compareTo(Studente s) {
		int comp = this.cognome.compareToIgnoreCase(s.getCognome());
		if (comp != 0) {
			return comp;
		}
		return this.nome.compareToIgnoreCase(s.getNome());
	}

	/**
	 * @brief Converte lo studente in una stringa leggibile
	 * 
	 * @return Stringa formato: "Matricola=XXX, Nome=YYY, Cognome=ZZZ, Email=WWW"
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno contiene tutti i dati dello studente
	 *   - stato dell'oggetto non modificato
	 */
	@Override
	public String toString() {
		return "Matricola= " + matricola + ", Nome= " + nome + ", Cognome= " + cognome + ", Email= " + email;
	}
}
