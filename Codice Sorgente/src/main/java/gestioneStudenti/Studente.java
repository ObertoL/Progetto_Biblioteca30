package gestioneStudenti;

import gestioneCatalogo.Libro;
import java.util.ArrayList;

/**
 * Classe che gestisce le informazioni degli studenti
 */
public class Studente implements Comparable<Studente> {
	private String matricola;
	private String nome;
	private String cognome;
	private String email;
	//HashMap che contiene libri in prestito e data prevista di restituzione
	private HashMap<String, LocalDate> libriInPrestito;

	/**Costruttore dell'oggetto della classe Studente*/
	public Studente(String matricola, String nome, String cognome, String email, HashMap<String, LocalDate> libriInPrestito){
		this.matricola = matricola;
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.libriInPrestito = new HashMap<>();  // Inizializzazione vuota
		if (libriInPrestito != null) {
			this.libriInPrestito.putAll(libriInPrestito);  // Copia parametri
		}
	}

	/**
	 * @brief Funziona che restituisce la matricola di uno studente sotto forma di String
	 * 
	 * @return La matricola dello studente in formato String
	 */
	public String getMatricola(){;}
	/**
	 * @brief Funziona che restituisce il nome di uno studente sotto forma di String
	 * 
	 * @return Il nome dello studente in formato String
	 */
	public String getNome(){;}
	/**
	 * @brief Funziona che restituisce il cognome di uno studente sotto forma di String
	 * 
	 * @return Il cognome dello studente in formato String
	 */
	public String getCognome(){;}
	/**
	 * @brief Funziona che restituisce l'e-mail di uno studente sotto forma di String
	 * 
	 * @return L'e-mail dello studente in formato String
	 */
	public String getEmail(){;}
	/**
	 * @brief Funziona che restituisce la lista dei libri in prestito registrati a nome dello studente
	 * 
	 * @return La lista dei libri in prestito registrati a nome dello studente in formato ArrayList<@{link Libro}>
	 */
	public HashMap<String, LocalDate> getLibriInPrestito(){;}
	/**
	 * @brief Funzione che assegna all'attributo di nome matricola il valore passato come parametro
	 * 
	 * @param[in] matricola Rappresenta il valore che deve assumere la matricola dello Studente
	 */
	public void setMatricola(String matricola){;}
	/**
	 * @brief Funzione che assegna all'attributo di nome nome il valore passato come parametro
	 * 
	 * @param[in] nome Rappresenta il valore che deve assumere il nome dello Studente
	 */
	public void setNome(String nome){;}
	/**
	 * @brief Funzione che assegna all'attributo di nome cognome il valore passato come parametro
	 * 
	 * @param[in] cognome Rappresenta il valore che deve assumere il cognome dello Studente
	 */
	public void setCognome(String cognome){;}
	/**
	 * @brief Funzione che assegna all'attributo di nome e-mail il valore passato come parametro
	 * 
	 * @param[in] e-mail Rappresenta il valore che deve assumere l'e-mail dello Studente
	 */
	public void setEmail(String email){;}
	/**
	 * @brief Funzione che assegna all'attributo di tipo ArrayList di nome libriInPrestito il valore passato come parametro
	 * 
	 * @param[in] libriInPrestito Rappresenta il valore che deve assumere l'ArrayList<Libro> dello Studente
	 */
	public void setLibriInPrestito(HashMap<String, LocalDate> libriInPrestito){;}

	/**
	 * @brief Funzione per confrontare gli oggetti Studente
	 */
	public int compareTo(Object obj){;}

	/**
	 * @brief Funzione per mostrare come String le informazioni dello studente
	 */
	public String toString(){;}
}
