package gestioneCatalogo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths; 
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays; 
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
 * Test completo per la classe Catalogo.
 */
public class CatalogoTest {

    private Catalogo catalogo;
    private Libro libro1;
    private Libro libro2;
    private final String TEST_FILENAME = "catalogoTest.csv";

    @BeforeEach
    public void setUp() {
        catalogo = new Catalogo();
        List<Autore> autori1 = Arrays.asList(new Autore("Dante", "Alighieri"));
        List<Autore> autori2 = Arrays.asList(new Autore("Italo", "Calvino"));
        
        libro1 = new Libro("9788809769396", "La Divina Commedia", autori1, LocalDate.of(2002, 1, 1), 3, 5); // D
        libro2 = new Libro("9788804604925", "Il Barone Rampante", autori2, LocalDate.of(1995, 1, 1), 2, 4); // B
        
        catalogo.aggiungiLibro(libro1);
        catalogo.aggiungiLibro(libro2);
    }

    @AfterEach
    public void tearDown() {
        catalogo = null;
        // Pulisce il file di test dopo ogni esecuzione
        File file = new File(TEST_FILENAME);
        if (file.exists()) {
            file.delete();
        }
    }

    // --- Test Funzionalità di base ---
    @Test
    public void testAggiungiLibro() {
        // Verifica che un nuovo libro venga aggiunto e il conteggio sia aggiornato.
        List<Autore> autori3 = Arrays.asList(new Autore("Luigi", "Pirandello"));
        Libro libro3 = new Libro("9788804705509", "Il Fu Mattia Pascal", autori3, LocalDate.of(1904, 1, 1), 1, 1);
        
        catalogo.aggiungiLibro(libro3);
        
        assertEquals(3, catalogo.getCatalogo().size());
        assertTrue(catalogo.getCatalogo().contains(libro3));
    }
    
    @Test
    public void testTrovaLibro_Esistente() {
        // Cerca un libro tramite il suo ISBN.
        Libro trovato = catalogo.trovaLibro("9788804604925");
        assertNotNull(trovato);
        assertEquals("Il Barone Rampante", trovato.getTitolo());
    }
    
    @Test
    public void testTrovaLibro_NonEsistente() {
        // Cerca un ISBN inesistente e verifica che ritorni null.
        Libro trovato = catalogo.trovaLibro("0000000000000");
        assertNull(trovato);
    }
    
    // --- Test I/O ---
    @Test
    public void testStampaSuFile() throws IOException {
        // Verifica che il metodo di scrittura crei effettivamente il file.
        catalogo.stampaSuFile(TEST_FILENAME);
        File file = new File(TEST_FILENAME);
        assertTrue(file.exists());
    }
    
    @Test
    public void testLeggiDaFile() throws IOException {
        // 1. Prepara il file simulando l'output di stampaSuFile (CORREZIONE JDK 8: Files.write().getBytes())
        // Testa la capacità del Catalogo di leggere e ricostruire gli oggetti Libro da un file CSV.
        String content = "ISBN;Titolo;Autori;Anno di pubblicazione;Numero di copie Disponibili;Numero massimo di copie in biblioteca\n"
                       + "'9781234567890';Promessi Sposi;Alessandro, Manzoni;1950-01-01;5;10\n";
        
        Files.write(Paths.get(TEST_FILENAME), content.getBytes());
        
        // 2. Leggi da file in un nuovo catalogo vuoto
        Catalogo nuovoCatalogo = new Catalogo();
        nuovoCatalogo.leggiDaFile(TEST_FILENAME);

        // 3. Verifica i risultati
        assertEquals(1, nuovoCatalogo.getCatalogo().size());
        Libro letto = nuovoCatalogo.trovaLibro("9781234567890");
        assertNotNull(letto);
        assertEquals("Promessi Sposi", letto.getTitolo());
    }
    
    // --- Test ToString (ordinamento) ---
    @Test
    public void testToString_OrdineAlfabetico() {
        // Il  Catalogo.toString() ordina i libri (Libro implementa Comparable per titolo).
        String output = catalogo.toString();
        // Ordine atteso: Il Barone Rampante (B) prima di La Divina Commedia (D)
        assertTrue(output.indexOf("Il Barone Rampante") < output.indexOf("La Divina Commedia"));
    }
}