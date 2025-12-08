package gestioneStudenti;
import java.util.Collections;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
/**
 * Classe che gestisce la lista di studenti registrati nel sistema. Utilizza la classe @{link Studente} che si occupa di organizzare i dati degli studenti registrati in classi Studente
 */
public class Elenco {
	
	private ArrayList<Studente> elenco;

	/**
 	 * @brief Costruttore dell'elenco che conterrà tutti i dati dei singoli studenti 
	 */
	public Elenco(){
		this.elenco =  new ArrayList<>();
	}

	/**
	 * @brief Registra uno studente nel sistema
	 * 
	 * Lo studente passato come parametro in input viene aggiunto all'ArrayList che contiene tutti gli studenti registrati
	 * 
	 * @pre La matricola dello studente da registrare non è presente nel sistema, cioè la matricola deve identificare univocamente un solo utente
	 * 
	 * @post Lo studente viene registrato nel sistema
	 * 
	 * @param[in] studente Oggetto della classe Studente che bisogna aggiungere
	 */
	public void registraStudente(Studente studente){;}
	/**
	 * @brief Elimina i dati di uno studente dal sistema
	 * 
	 * Lo studente passato come parametro in input viene rimosso dall'ArrayList che contiene tutti gli studenti registrati
	 * 
	 * @pre Lo studente non deve avere prestiti attivi
	 * @pre Lo studente deve essere registrato nel sistema
	 * 
	 * @post I dati dello studente vengono rimossi dal sistema
	 * 
	 * @param[in] studente Oggetto della classe Studente che bisogna rimuovere
	 */
	public void eliminaStudente(Studente studente){;}

	/**
	 * @brief Modifica i dati di uno studente registrato nel sistema
	 * 
	 * Accede all'ArrayList contenente tutti gli studenti e modifica i dati di uno studente.
	 * 
	 * @pre Lo studente, di cui si vogliono modificare le informazioni, deve essere registrato nel sistema
	 * 
	 * @post I dati dello studente vengono aggiornati
	 * 
	 * @param[in] studenteNuovo Oggetto della classe studente che contiene le informazioni che sovrascriveranno le vecchie informazioni
	 * @param[in] studenteVecchio Oggetto della classe studente che contiene le vecchie informazioni che verranno sovrascritte
	 */
	public void modificaStudente(Studente studenteNuovo, Studente studenteVecchio){;}

	/**
	 * @brief Funzione che traduce le informazioni degli studenti in String
	 */
	@Override
	//cambiare metodo
	public String toString(){;}
	/**
	 * @brief Stampa su file l'elenco degli studenti
	 * 
	 * @param[in] nomeFile il nome del file su cui verranno salvati i dati degli studenti registrati 
	 */
	public void stampaSuFile(String nomeFile){;}
	/**
	 * @brief Legge il file su cui sono salvati gli studenti registrati
	 * 
	 * Accede al file dove sono conservati i dati delgi studenti registrati e li organizza in modo da poterli salvare nell'ArrayList elenco
	 * 
	 * @param[in] nomeFile Stringa che contiene il nome del file dove sono salvati i dati degli studenti registrati
	 */
	public void leggiDaFile(String nomeFile){;}
}
