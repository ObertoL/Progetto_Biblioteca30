package gestioneCatalogo;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.time.LocalDate;

/**
 * Classe contenente le informazioni sui singoli libri
 */
public class Libro implements Comparable<Libro>{
	private String ISBN;
	private String titolo;
	private List<Autore> autori;
	private LocalDate annoPubblicazione;
	private int maxCopie;
	private int copieDisponibili;

	/** 
	 * @brief Costruttore della classe libro
	 */
	public Libro( String ISBN,String titolo, List<Autore> autori,LocalDate annoPubblicazione,int copieDisponibili, int maxCopie){;}
	/**
	 * @brief Getter per il codice ISBN
	 * 
	 * @return Stringa contenente il codice ISBN del libro
	 */
	public String getISBN(){;}
	/**
	 * @brief Getter per il titolo
	 * 
	 * @return Stringa contenente il titolo del libro
	 */
	public String getTitolo(){;}
	/**
	 * @brief Getter per l'autore o gli autori del libro
	 * 
	 * @return Lista contenente gli autori, oggetti di classe Autore, del libro
	 */
	public List<Autore> getAutori(){;}
	/**
	 * @brief Getter per l'anno di pubblicazione del libro
	 * 
	 * @return LocalDate contenente l'anno id pubblicazione del libro
	 */
	public LocalDate getAnnoPubblicazione(){;}
	/**
	 * @brief Getter per il numero di copie del libro disponibili
	 * 
	 * @return int che rappresenta il numero di copie del libro disponibili, ovver il numero di copie non prestate e conservate in biblioteca
	 */
	public int getNumeroCopieDisponibili(){;}
	/**
	 * @brief Getter per il numero di copie del libro conservate in biblioteca
	 * 
	 * @return int che rappresenta il numero di copie del libro che sono a carico della biblioteca
	 */
	public int getMaxCopie(){;}

	/**
	 * @brief Setter per il codice ISBN
	 */
	public void setISBN(String ISBN){;}
	/**
	 * @brief Setter per il titolo
	 */
	public void setTitolo(String titolo){;}
	/**
	 * @brief Setter per la lista di autori del libro
	 */
	public void setAutori(List<Autore> autori){;}
	/**
	 * @brief Setter per l'anno di pubblicazione del libro 
	 */
	public void setAnnoPubblicazione(LocalDate annoPubblicazione){;}
	/**
	 * @brief Setter per il numero di copie disponibili del libro, ovvero il numero di copie non prestate
	 */
	public void setCopieDisponibili(int copieDisponibili){;}
	/**
	 * @brief Setter per il numero di copie del libro conservate in biblioteca
	 */
	public void setMaxCopie(int maxCopie){;}

	/**
	 * @brief Funzione che determina quando due libro sono uguali
	 * 
	 * @param[in] obj Il libro che si intende confrontare con un altro libro
	 * 
	 * @return boolean booleano che rappresenta l'uguaglianza o meno tra i due libri (true = i libri sono uguali, false = i libri sono diversi) 
	 */
	@Override
	public boolean equals(Object obj){;}

	/**
	 * @brief Aumenta il numero di copie disponibili
	 * 
	 * @pre Il numero di copie disponibili non deve essere uguale al numero di copie conservate dalla biblioteca
	 * @post Il numero di copie disponibili viene aggiornato
	 */
	public void aumentaCopie(){;}

	/** 
	 * @brief Diminuisce il numero di copie disponibili
	 * 
	 * @pre Il numero di copie disponibili deve essere maggiore di 0
	 * @post Il numero di copie disponibili viene aggiornato
	 */
	public void diminuisciCopie(){;}

	/**
	 * @brief Aggiunge un autore ad un libro
	 * 
	 * @post L'autore viene aggiunto alla lista di autori del libro
	 * 
	 * @param[in] aut Che contiene le informazioni relative all'autore che vogliamo collegare al libro
	 */
	public void aggiungiAutore(Autore aut){;}
	
	/**
	 * @brief Funzione utilizzata per confrontare due libri e contorllare l'uguaglianza
	 */
	@Override
	public int compareTo(Libro altro){;}

	/**
	 * @brief Funzione per stampare come String le informazioni del libro
	 * 
	 * @return Stringa contenente tutte le informazioni del libro
	 */
	@Override
	public String toString(){;}
}
