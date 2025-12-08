package gestioneCatalogo;
import java.util.Objects;
/**
 * Classe che gestisce e contiene le informazioni degli autori
 */
public class Autore {
	private String nomi;
	private String cognome;

	/**
	 * Costruttore per la classe Autore
	 */
	public Autore (String nomi, String cognome){;}

	/**
	 * @brief Getter per i nomi degli autori
	 * 
	 * @return Una stringa contenente i nomi/e dell'autore
	 */
	public String getNomi(){;}
	/**
	 * @brief Getter per i cognomi degli autori
	 * 
	 * @return Una stringa contenente i cognomi dell'autore
	 */
	public String getCognome(){;}

	/**
	 * @brief Setter per i nomi dell'autore
	 */
	public void setNomi(String nomi){;}
	/**
	 * @brief Setter per il cognome dell'autore
	 */
	public void setCognome(String cognome){;}

	/**
	 * @brief Funzione per stampare le informazioni dell'autore
	 * 
	 * @return String contenente i nomi dell'autore separati dal cognome grazie alla virgola
	 */
	@Override
	public String toString(){;}
	/**
	 * @brief Funzione che viene usata per confrontare due autori
	 * 
	 * @return Un avalore booleano che assume valore true se i due autori sono uguali e assume valore false se i due autori sono diversi
	 */
	@Override
	public boolean equals(Object obj){;}
}
