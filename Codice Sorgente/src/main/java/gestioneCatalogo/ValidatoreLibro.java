package gestioneCatalogo;

import java.time.LocalDate;

/**
 * @brief Validatore per gli attributi dei libri
 * 
 * Fornisce metodi statici per validare i dati relativi ai libri:
 * ISBN, titolo, nomi e cognomi di autori, data di pubblicazione e copie.
 * 
 */
public class ValidatoreLibro {

	/**
	 * @brief Valida un ISBN
	 * 
	 * Controlla che l'ISBN sia nel formato corretto (978 o 979 seguito da 10 cifre).
	 * Accetta ISBN con o senza trattini e spazi.
	 * 
	 * @param isbn L'ISBN da validare
	 * 
	 * @return true se ISBN valido, false altrimenti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: ISBN inizia con 978 o 979 e ha 10 cifre aggiuntive
	 *   - se false: ISBN è null, vuoto, o non rispetta il formato
	 */
	public static boolean controlloISBN(String isbn) {
		if (isbn == null || isbn.trim().isEmpty()) {
			return false;
		}
		return isbn.replaceAll("[-\\s]", "").matches("^(978|979)\\d{10}$");
	}

	/**
	 * @brief Valida un titolo di libro
	 * 
	 * Controlla che il titolo non sia null o vuoto.
	 * 
	 * @param titolo Il titolo da validare
	 * 
	 * @return true se titolo valido, false altrimenti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: titolo != null && !titolo.trim().isEmpty()
	 *   - se false: titolo è null o vuoto dopo trim()
	 */
	public static boolean controlloTitolo(String titolo) {
		if (titolo == null || titolo.trim().isEmpty()) {
			return false;
		}
		return true;
	}

	/**
	 * @brief Valida un nome di autore
	 * 
	 * Controlla che il nome contnga solo lettere Unicode, spazi, trattini e apostrofi.
	 * 
	 * @param nome Il nome dell'autore da validare
	 * 
	 * @return true se nome valido, false altrimenti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: nome contiene solo lettere Unicode, spazi, trattini e apostrofi
	 *   - se false: nome è null, vuoto, o contiene caratteri non consntiti
	 */
	public static boolean controlloNome(String nome) {
		return nome != null && !nome.trim().isEmpty()
			&& nome.matches("^[\\p{L}\\s\\-']+$");
	}

	/**
	 * @brief Valida un cognome di autore
	 * 
	 * Controlla che il cognome contenga solo lettere Unicode, spazi, trattini e apostrofi.
	 * 
	 * @param cognome Il cognome dell'autore da validare
	 * 
	 * @return true se cognome valido, false altrimenti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: cognome contiene solo lettere Unicode, spazi, trattini e apostrofi
	 *   - se false: cognome è null, vuoto, o contiene caratteri non consentiti
	 */
	public static boolean controlloCognome(String cognome) {
		return cognome != null && !cognome.trim().isEmpty()
			&& cognome.matches("^[\\p{L}\\s\\-']+$");
	}

	/**
	 * @brief Valida una data di pubblicazione
	 * 
	 * Controlla che la data non sia null e non sia nel futuro.
	 * 
	 * @param data La data da validare
	 * 
	 * @return true se data valida, false altrimenti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: data != null && data <= oggi
	 *   - se false: data è null o nel futuro
	 */
	public static boolean controlloData(LocalDate data) {
		return data != null && !data.isAfter(LocalDate.now());
	}

	/**
	 * @brief Valida il numero di copie disponibili
	 * 
	 * Controlla che il numero di copie sia un intero positivo.
	 * 
	 * @param copieString Il numero di copie come stringa
	 * 
	 * @return true se numero di copie valido, false altrimenti
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: copieString rappresenta un numero intero positivo
	 *   - se false: copieString è null, vuoto, non numerico, o <= 0
	 */
	public static boolean controlloCopie(String copieString) {
		if (copieString == null || copieString.trim().isEmpty()) {
			return false;
		}
		if (!copieString.matches("^\\d+$")) {
			return false;
		}
		return Integer.parseInt(copieString) > 0;
	}

	/**
	 * @brief Valida il numero massimo di copie rispetto a quelle in prestito
	 * 
	 * Controlla che il nuovo numero massimo di copie sia positivo e non minore
	 * delle copie già in prestito.
	 * 
	 * @param nuovoMax Il nuovo numero massimo di copie
	 * @param inPrestito Il numero di copie attualmente in prestito
	 * 
	 * @return true se validazione supera, false altrimenti
	 * 
	 * @pre
	 *   - inPrestito >= 0 (numero copie in prestito non negativo)
	 * 
	 * @post
	 *   - ritorno è un booleano valido
	 *   - se true: nuovoMax > 0 && nuovoMax >= inPrestito
	 *   - se false: nuovoMax <= 0 || nuovoMax < inPrestito
	 */
	public static boolean controlloCopieMax(int nuovoMax, int inPrestito) {
		if (nuovoMax <= 0) {
			return false;         // niente 0 o negativi
		}
		return nuovoMax >= inPrestito;           // non meno delle copie già in prestito
	}

}
