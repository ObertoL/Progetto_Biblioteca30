package gestionePrestiti;

import java.time.LocalDate;
/**
 * Classe per contenere i dati (Matricola, ISBN e data prevista di restituzione) di ogni prestito.
 * Ha la funzionalità di modificare i dati relativi ad un singolo prestito
 */
public class Prestito implements Comparable<Prestito> {
	
	private String matricola;
	private String ISBN;
	private LocalDate dataPrevistaRestituzione;

	/**
	 * @brief Costruttore del prestito
	 * 
	 * @param[in] matricola String che corrisponde alla matricola dello studente a cui viene registrato un prestito
	 * @param[in] ISBN String che corrisponde al codice ISBN del libro che viene prestato allo studente di cui è fornita la matricola come parametro
	 * @param[in] dataPrevistaRestituzione LocalDate che corrisponde alla data in cui è prevista la restituzione del libro
	 */
	public Prestito(String matricola, String ISBN,LocalDate dataPrevistaRestituzione){;}

	//getter
	/**
	 * @brief Getter per la matricola
	 * 
	 * @return la matricola dello studente in formato Stringa
	 */
	public String getMatricola(){;}
	/**
	 * @brief Getter per il codice ISBN
	 * 
	 * @return il codice isbn del libro in formato Stringa
	 */
	public String getISBN(){;}
	/**
	 * @brief Getter per la data prevista per la restituzione del libro
	 * 
	 * @return la data prevista per la restituzione del libro in formato LocalDate
	 */
	public LocalDate getDataPrevistaRestituzione(){;}

	//setter
	/**
	 * @brief Setter per la matricola
	 */
	public void setMatricola(String matricola){;}
	/**
	 * @brief Setter per il codice ISBN del libro prestato
	 */
	public void setISBN(String ISBN){;}
	/**
	 * @brief Setter per la data prevista per la restituzione del libro
	 */
	public void setDataPrevistaRestituzione(LocalDate dataPrevistaRestituzione){;}

	/**
	 * @brief Metodo che serve per ordinare secondo data prevista di restituzione crescente
	 * 
	 * @param[in] obj Oggetto di classe Object
	 */
	public int compareTo(Object obj){;}
}
