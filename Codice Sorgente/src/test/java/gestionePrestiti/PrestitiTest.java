package gestionePrestiti;

import java.util.Collections;
import gestioneCatalogo.Catalogo;
import gestioneCatalogo.Libro;
import gestioneStudenti.Elenco;
import gestioneStudenti.Studente;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths; 
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author giorg
 */
/**
 * Test completo per la classe Prestiti.
 */
public class PrestitiTest {

    private Prestiti gestionePrestiti;
    private Studente studente1;
    private Libro libro1;
    private Prestito prestito1;
    private Elenco elenco;
    private Catalogo catalogo;
    private final String TEST_FILENAME = "prestitiTest.csv";

    @BeforeEach
    public void setUp() {
        gestionePrestiti = new Prestiti();
        
        // Setup Studenti e Catalogo (necessari per leggiDaFile)
        elenco = new Elenco();
        catalogo= new Catalogo();
        studente1 = new Studente("M001", "Luca", "Bello", "l.bello@uni.it");
        elenco.registraStudente(studente1);
        
        libro1 = new Libro("111", "Il Libro di Luca", Collections.emptyList(), LocalDate.now(), 1, 1);
        catalogo.aggiungiLibro(libro1);
        
        // Prestito di riferimento (scadenza tra 10 giorni)
        prestito1 = new Prestito(studente1, libro1, LocalDate.now().plusDays(10));
        gestionePrestiti.registraPrestito(prestito1);
    }

    @AfterEach
    public void tearDown() {
        gestionePrestiti = null;
        // Pulisce il file di test
        File file = new File(TEST_FILENAME);
        if (file.exists()) {
            file.delete();
        }
    }

    // --- Test Funzionalità di base ---
    @Test
    public void testRegistraPrestito() {
        //verifica l'aggiunta di un nuovo prestito
        Studente studente2 = new Studente("M002", "Anna", "Neri", "a.neri@uni.it");
        Libro libro2 = new Libro("222", "Altro Libro", Collections.emptyList(), LocalDate.now(), 1, 1);
        Prestito prestito2 = new Prestito(studente2, libro2, LocalDate.now().plusDays(5));
        
        gestionePrestiti.registraPrestito(prestito2);
        
        assertEquals(2, gestionePrestiti.getPrestiti().size());
        assertTrue(gestionePrestiti.getPrestiti().contains(prestito2));
    }

    @Test
    public void testModificaDatiPrestito() {
        // Verifica la sostituzione di un oggetto Prestito (simulando una proroga).
        LocalDate nuovaData = LocalDate.now().plusDays(20);
        Prestito prestitoNuovo = new Prestito(studente1, libro1, nuovaData);
        
        gestionePrestiti.modificaDatiPrestito(prestito1, prestitoNuovo);

        assertEquals(1, gestionePrestiti.getPrestiti().size());
        assertFalse(gestionePrestiti.getPrestiti().contains(prestito1));
        assertTrue(gestionePrestiti.getPrestiti().contains(prestitoNuovo));
        assertEquals(nuovaData, gestionePrestiti.getPrestiti().get(0).getDataPrevistaRestituzione());
    }

    // --- Test I/O e ToString (ordinamento) ---
    @Test
    public void testToString_OrdineAlfabetico() {
        // Verifica che la lista prestiti sia ordinata per data di restituzione più vicina (Prestito.compareTo()).
        // implementazione di Prestito.java ordina per data di restituzione.
        Studente studente2 = new Studente("M002", "Anna", "Neri", "a.neri@uni.it");
        Libro libro2 = new Libro("222", "Altro Libro", Collections.emptyList(), LocalDate.now(), 1, 1);
        // Questo prestito scade prima (5 giorni)
        Prestito prestito2 = new Prestito(studente2, libro2, LocalDate.now().plusDays(5));
        
        gestionePrestiti.registraPrestito(prestito2); // Ora ci sono prestito1 (10 giorni) e prestito2 (5 giorni)
        
        String output = gestionePrestiti.toString();
        // Ordine atteso: prestito2 (5 giorni) prima di prestito1 (10 giorni)
        // Si usa indexOf per verificare l'ordine di apparizione delle matricole nella stringa finale.
        assertTrue(output.indexOf("M002") < output.indexOf("M001"));
    }

    @Test
    public void testStampaSuFile() throws IOException {
        // Verifica la creazione fisica del file dopo la stampa.
        gestionePrestiti.stampaSuFile(TEST_FILENAME);
        File file = new File(TEST_FILENAME);
        assertTrue(file.exists());
    }

    @Test
    public void testLeggiDaFile() throws IOException {
        // Testa la capacità di leggere e ricostruire gli oggetti Prestito, risolvendo i riferimenti Studente/Libro.
        // Aggiungo un secondo studente e libro per rendere il test più realistico
        Studente studente2 = new Studente("M002", "Anna", "Neri", "a.neri@uni.it");
        Libro libro2 = new Libro("222", "Altro Titolo", Collections.emptyList(), LocalDate.now(), 1, 1);
        elenco.registraStudente(studente2);
        catalogo.aggiungiLibro(libro2);

        // 1. Prepara il file
        String data1 = LocalDate.now().plusDays(10).toString();
        String content = "MATRICOLA;ISBN;DATA PREVISTA DI RESTITUZIONE\n"
                       + "M002;222;" + data1 + "\n"; // Aggiungiamo un prestito
        Files.write(Paths.get(TEST_FILENAME), content.getBytes());
        
        // 2. Leggi da file (su un nuovo gestore)
        Prestiti nuoviPrestiti = new Prestiti();
        nuoviPrestiti.leggiDaFile(TEST_FILENAME, elenco, catalogo);

        // 3. Verifica i risultati
        assertEquals(1, nuoviPrestiti.getPrestiti().size());
        assertEquals(libro2.getISBN(), nuoviPrestiti.getPrestiti().get(0).getLibro().getISBN());
    }
}