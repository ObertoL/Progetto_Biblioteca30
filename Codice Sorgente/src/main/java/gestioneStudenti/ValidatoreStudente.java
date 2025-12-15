package gestioneStudenti;

//Classe che contiene le funzioni per il controllo della correttezza degli attributi dello studente (matricola, nome, cognome ed email)
public class ValidatoreStudente {
	/**
	 * @brief Controlla se la matricola dello studente è corretta
	 * 
	 * @pre Matricola non deve essere null o vuota dopo trim()
	 * 
	 * @post il valore di ritorno è sempre un booleano valido
	 * (FALSE o TRUE)
	 * @post se true, la matricola contien eesattamente 8 cifre
	 * numerate
	 * @post se false, la matricola non rispetta il formato
	 * 
	 * @param matricola
	 * 
	 * @return TRUE se è corretta, FALSE se la matricola non è corretta
	 */
	public static boolean controlloMatricola(String matricola){
		if(matricola == null || matricola.trim().isEmpty()){
			return false;
		}
		return matricola.matches("^[0-9]{8}");
	}
	/**
	 * @brief Controlla se il nome dello studente è corretto
	 * 
	 * @pre nome non deve essere null e non deve contenere una
	 * tstirnga vuota dopo trim()
	 * 
	 * @post il valore di ritorno è sempre un booleano valido
	 * (FALSE o TRUE)
	 * @post se true, il nome contiene solo lettere unicode, spazi
	 * o trattini
	 * @post se false, il nome non rispetta il formato
	 * 
	 * @param nome
	 * 
	 * @return TRUE se è corretto, FALSE se non è corretto
	 */
	public static boolean controlloNome(String nome){
		if(nome == null || nome.trim().isEmpty()){
			return false;
		}
		return nome.matches( "[\\p{L}\\s\\-]+$");
	}
	/**
	 * @brief Controlla se il cognome dellos tudente è corretto
	 * 
	 * @pre cognome non deve essere null e non deve contenere una
	 * tstirnga vuota dopo trim()
	 * 
	 * @post il valore di ritorno è sempre un booleano valido
	 * (FALSE o TRUE)
	 * @post se true, il cognome contiene solo lettere unicode,
	 * spazi o trattini
	 * @post se false, il cognome non rispetta il formato
	 * 
	 * @param cognome
	 * 
	 * @return TRUE se è corretto, FALSE se non è corretto
	 */
	public static boolean controlloCognome(String cognome){
		if(cognome == null || cognome.trim().isEmpty()){
			return false;
		}
		return cognome.matches( "[\\p{L}\\s\\-]+$");
	}
	/**
	 * @brief Controlla se l 'email dello studente è corretta
	 * 
	 * @pre email non deve essere null e non deve contenere una
	 * tstirnga vuota dopo trim()
	 * 
	 * @post il valore di ritorno è sempre un booleano valido
	 * (FALSE o TRUE)
	 * @post se true, l 'email rispetta il formato (nome@indirizzo.dominio)
	 * @post se false, l 'email non rispetta il formato
	 * 
	 * @param email
	 * 
	 * @return TRUE se è corretto, FALSE se non è corretto
	 */
	public static boolean controlloEmail(String email){
		if(email == null || email.trim().isEmpty()){
			return false;
		}
		return email.trim().matches("^[A-Za-z0-9\\.\\-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
	}
}
