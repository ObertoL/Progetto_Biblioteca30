package gestioneCatalogo;
import java.util.ArrayList;
import java.lang.StringBuilder;
import java.util.Map;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collections;
/**
 * Classe che gestisce le operazioni sul catalogo. Lavora con @{link Libro} e @{link Autore} per gestire i dati dei prestiti.
 */
public class Catalogo {
	private ArrayList<Libro> catalogo;

	public Catalogo(){;}
	/**
	 * @brief Il metodo traduce le informazioni contenute dall'oggetto Libro in stringa
	 * 
	 * @return La stringa contenente l'oggetto libro
	 */
	@Override
	public String toString(){;}
	/**
	 * @brief Aggiunge un libro al catalogo
	 * 
	 * @pre Il libro non deve essere già registrato nel catalogo 
	 * @pre Il numero di copie disponibili del libro che si intende registrare devono essere maggiore di 0
	 * @pre Tutte le informazioni riguardante il libro devono essere state inserite
	 * 
	 * @post Il libro viene aggiunto al catalogo
	 * 
	 * @param[in] l oggetto appartenente alla classe libro che contiene le informazioni sul libro
	 */
	public void aggiungiLibro(Libro l){;}
	/**
	 * @brief Rimuove un libro dal catalogo
	 *
	 * @pre Il libro deve essere presente nel catalogo
	 * @pre Il libro non deve avere prestiti attivi (tutte le copie del libro devono essere presenti in biblioteca) 
	 * @post Il libro viene eliminato dal catalogo
	 * 
	 * @param[in] l Oggetto della classe libro che rappresenta il libro che vogliamo eliminare dal catalogo
	 */
	public void rimuoviLibro(Libro l){;}
	//MODIFICA I DATI DEL LIBRO
	/**
	 * @brief Modifica i dati di un libro
	 * 
	 * Il libroVecchio viene eliminato dal catalogo e viene aggiunto il libroNuovo contenente le informazioni aggiornate del libro
	 * 
	 * @pre Il libro deve essere presente nel catalogo
	 * @post Le informazioni del libro vengono modificate
	 * 
	 * @param[in] libroVecchio Oggetto della classe libro ceh contiene le informazioni vecchie del libro
	 * @param[in] libroNuovo Oggetto della classe libro che contiene le informazioni aggiornate del libro
	 */
	public void modificaLibro(Libro libroVecchio, Libro libroNuovo){;}
	/**
	 * @brief Ricerca un libro per Titolo, Autore o ISBN
	 * 
	 * L'utente sceglie il metodo di ricerca (per Titolo, per Autore o per codice ISBN) e inserisce il parametro di ricerca
	 * (il titolo, l'autore o il codice ISBN del libro che vogliamo cercare). Vengono restituite le informazioni del libro trovato.
	 * Se non viene trovato nessun libro restituisce {@code null}
	 * 
	 * @pre L'utente deve inserire una scelta
	 * @pre Il catalogo deve essere inizializzato
	 * @post Il sistema mostra le informazioni relative al libro/libri che rispettano i criteri di ricerca
	 * 
	 * 
	 * @param[in] parametro Stringa che contiene il parametro di ricerca
	 * @param[in] scelta Stringa che contiene la scelta per il metodo di ricerca
	 * 
	 * @return List<Libro> Lista contenente oggetto/oggetti della classe libro che corrispondono  alle criteri di ricerca inseriti
	 */
	public List<Libro> cercaLibro(String parametro, String scelta){;}

	/**
	 * @brief Salva il catalogo su un file
	 * 
	 * @param[in] nomeFile contiene il nome del file su cui salvare il catalogo
	 */
	public void stampaSuFile(String nomeFile){;}
	
	/**
	 * @brief Popola l'ArrayList catalogo con i dati contenuti nel file
	 * 
	 * @param[in] nomeFile Nome del file dove sono conservati i dati dei libri
	 */
	public void leggiDaFile(String nomeFile){;}
}
