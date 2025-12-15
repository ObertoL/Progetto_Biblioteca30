/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneCatalogo;
/**
 * @brief Rappresenta un autore di libri
 * 
 * Modella un autore con nomi e cognome. Implementa equals e hashCode
 * basati su nomi e cognome per il confronto tra autori.
 */
import java.util.Objects;
public class Autore {
	private String nomi;
	private String cognome;

	/**
	 * @brief Crea un nuovo autore
	 * 
	 * Inizializza un autore con i nomi e il cognome specificati.
	 * 
	 * @param nomi I nomi dell'autore
	 * @param cognome Il cognome dell'autore
	 * 
	 * @pre
	 *   - nomi != null (può essere vuoto per autori con solo cognome)
	 *   - cognome != null e non vuoto
	 * 
	 * @post
	 *   - this.nomi == nomi
	 *   - this.cognome == cognome
	 */
	public Autore (String nomi, String cognome){
		this.nomi = nomi;
		this.cognome = cognome;
	}

	/**
	 * @brief Ritorna i nomi dell'autore
	 * 
	 * @return I nomi dell'autore
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno non è modificato durante l'esecuzione
	 */
	public String getNomi(){
		return this.nomi;
	}
	/**
	 * @brief Ritorna il cognome dell'autore
	 * 
	 * @return Il cognome dell'autore
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null e non vuoto
	 */
	public String getCognome(){
		return this.cognome;
	}

	//SETTER
	/**
	 * @brief Modifica i nomi dell'autore
	 * 
	 * @param nomi I nuovi nomi
	 * 
	 * @pre
	 *   - nomi != null
	 * 
	 * @post
	 *   - this.nomi == nomi
	 */
	public void setNomi(String nomi){
		this.nomi = nomi;
	}
	/**
	 * @brief Modifica il cognome dell'autore
	 * 
	 * @param cognome Il nuovo cognome
	 * 
	 * @pre
	 *   - cognome != null e non vuoto
	 * 
	 * @post
	 *   - this.cognome == cognome
	 */
	public void setCognome(String cognome){
		this.cognome = cognome;
	}

	/**
	 * @brief Converte l'autore in una stringa leggibile
	 * 
	 * Formato: "nomi,cognome"
	 * 
	 * @return Stringa rappresentativa dell'autore
	 * 
	 * @pre Nessuna precondizione
	 * 
	 * @post
	 *   - ritorno != null
	 *   - ritorno contiene nomi e cognome
	 *   - stato dell'oggetto non modificato
	 */
	@Override
	public String toString(){
		return nomi + "," + cognome;
	}
	//Da rivedere dopo refactoring
	@Override
	public boolean equals(Object obj){
		if(this==obj){return true;}
		if (obj==null || obj.getClass()!=this.getClass()){return false;}
		Autore autore = (Autore) obj;
		return Objects.equals(this.nomi, autore.nomi) && Objects.equals(this.cognome, autore.cognome);
	}
	//Da rivedere dopo refactoring
	@Override
	public int hashCode(){
		return Objects.hash(this.nomi, this.cognome);
	}
}
