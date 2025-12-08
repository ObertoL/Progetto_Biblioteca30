package gestionePrestiti;

import java.util.ArrayList;
/**
 * Questa classe, che rappresenta l'insieme dei prestiti registrati, lavora con la classe {@link Prestito} che contiene tutte le informazioni relative al singolo prestito.
 * Principalmente gestisce le operazioni sulla lista contenente i prestiti attivi.
 */
public class Prestiti {
    
    /** Lista contenente tutti i prestiti attivi */
    private ArrayList<Prestito> prestiti;

    /**
     * @brief Costruttore per prestiti
     */
    public Prestiti(){
        this.prestiti = new ArrayList<>();
    }

    /**
     * @brief Registra un prestito
     * 
     * Aggiunge un prestito alla lista dei prestiti attivi
     * 
     * @pre Lo studente deve essere registrato cioè deve essere presente nella lsita degli studenti registrati
     * @pre Il libro deve essere registrato cioè deve essere presente nella lsita dei libri custoditi in biblioteca
     * @pre Le copie disonibili del libro da prestare devono essere maggiori di 0
     * @pre Lo studente non deve avere piu di 3 prestiti attivi
     * 
     * @post Il prestito viene registrato nel sistema e aggiunto alla lista dei prestiti attivi
     * 
     * @param[in] p Il prestito da registrare sotto forma di classe Prestito
     */
    //Aggiornare anche HashMap di Studente
    public void registraPrestito(Prestito p){;}
    /**
     * @brief Elimina un prestito
     * 
     * Rimuove il prestito dalla lista dei prestiti attivi
     * 
     * @pre Deve esistere il prestito attivo che si intende eliminare
     * 
     * @post Il numero di copie idsponibili del libro restituito viene aumentato di 1
     * @post Lo studente non risulta più assegnatario del prestito eliminato
     * 
     * @param[in] p Il prestito da eliminare sotto forma di classe Prestito
     */
    public void eliminaPrestito(Prestito p){;}

    /**
     * @brief Stampa sul file tutti i prestiti
     * 
     * @param[in] nomeFile Il nome del file su cui sono registrati i prestiti
     */
    public void stampaSuFile(String nomeFile){;}

    /**
     * @brief Legge da file i prestiti attivi
     * 
     * Accede al file dove sono registrati i prestiti attivi e li copia sull'ArrayList prestiti in modo da poter essere modificabile.
     * 
     * @param[in] nomeFile Il nome del file su cui sono registrati i prestiti
     */
    public void leggiDaFile(String nomeFile){;}
}
