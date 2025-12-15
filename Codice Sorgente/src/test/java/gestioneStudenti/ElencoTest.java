package gestioneStudenti;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths; 
import java.util.ArrayList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author giorg
 */
/**
 * Test completo per la classe Elenco.
 */
public class ElencoTest {

    private Elenco elenco;
    private Studente studente1;
    private Studente studente2;
    private final String TEST_FILENAME = "elencoStudentiTest.csv";

    @BeforeEach
    public void setUp() {
        elenco = new Elenco();
        // Studenti per il test di ordinamento (Cognome poi Nome)
        studente1 = new Studente("M1001", "Giacomo", "Rossi", "g.rossi@uni.it");
        studente2 = new Studente("M1002", "Anna", "Verdi", "a.verdi@uni.it");
        elenco.registraStudente(studente1);
        elenco.registraStudente(studente2);
    }

    @AfterEach
    public void tearDown() {
        elenco = null;
        // Pulisce il file di test dopo ogni esecuzione
        File file = new File(TEST_FILENAME);
        if (file.exists()) {
            file.delete();
        }
    }

    // --- Test Funzionalità di base ---
    @Test
    public void testRegistraStudente() {
        // Verifica la capacità di aggiungere un nuovo studente.
        Studente s3 = new Studente("M1003", "Mario", "Neri", "m.neri@uni.it");
        elenco.registraStudente(s3);
        assertEquals(3, elenco.getElenco().size());
        assertTrue(elenco.getElenco().contains(s3));
    }
    
    @Test
    public void testTrovaStudente_Esistente() {
        // Cerca uno studente tramite la sua matricola (chiave di ricerca).
        Studente trovato = elenco.trovaStudente("M1001");
        assertNotNull(trovato);
        assertEquals("Rossi", trovato.getCognome());
    }
    
    @Test
    public void testTrovaStudente_NonEsistente() {
        //Cerca una matricola inesistente
        Studente trovato = elenco.trovaStudente("M99999");
        assertNull(trovato);
    }

    @Test
    public void testModificaDatiStudente() {
        // Simula la modifica sostituendo l'oggetto vecchio (studente1) con quello nuovo (studenteNuovo).
        Studente studenteNuovo = new Studente("M1001", "Giuseppe", "Bianchi", "g.bianchi@uni.it");
        
        elenco.modificaDatiStudente(studente1, studenteNuovo);

        // La lista dovrebbe essere ancora di dimensione 2
        assertEquals(2, elenco.getElenco().size());
        // L'oggetto originale non esiste più e quello nuovo deve essere trovato
        Studente modificato = elenco.trovaStudente("M1001");
        assertEquals("Bianchi", modificato.getCognome());
        assertEquals("Giuseppe", modificato.getNome());
    }

    // --- Test I/O ---
    @Test
    public void testStampaSuFile() throws IOException {
        //Verifica la creazione fisica del file
        elenco.stampaSuFile(TEST_FILENAME);
        File file = new File(TEST_FILENAME);
        assertTrue(file.exists());
    }

    @Test
    public void testLeggiDaFile() throws IOException {
        // Testa la capacità di leggere e ricostruire gli oggetti Studente da un file CSV.

        // 1. Prepara il file (CORREZIONE JDK 8: Files.write
        String content = "MATRICOLA;NOME;COGNOME;EMAIL\n"
                       + "M2001;Marco;Gialli;m.gialli@uni.it\n";
        Files.write(Paths.get(TEST_FILENAME), content.getBytes());
        /*
        La chiamata content.getBytes() converte la stringa di testo (content) in una sequenza di byte.
        */
        
        
        // 2. Leggi in un nuovo elenco vuoto
        Elenco nuovoElenco = new Elenco();
        nuovoElenco.leggiDaFile(TEST_FILENAME);

        // 3. Verifica
        assertEquals(1, nuovoElenco.getElenco().size());
        Studente letto = nuovoElenco.trovaStudente("M2001");
        assertNotNull(letto);
        assertEquals("Marco", letto.getNome());
    }

    // --- Test ToString (ordinamento) ---
    @Test
    public void testToString_OrdineAlfabetico() {
        // L'implementazione di toString in Elenco.java ordina per cognome e poi nome.
        String output = elenco.toString();
        // Ordine atteso: Rossi (Giacomo) poi Verdi (Anna)
        assertTrue(output.indexOf("Rossi") < output.indexOf("Verdi")); 
    }
}