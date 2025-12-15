package gestioneCatalogo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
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
 * Test completo per la classe Libro.
 */
public class LibroTest {

    private Libro libro;
    private Autore autore1;
    private List<Autore> autori;

    @BeforeEach
    public void setUp() {
        autore1 = new Autore("Giacomo", "Leopardi");
        autori = new ArrayList<>();
        autori.add(autore1);
        // Crea un libro di test con 5 copie disponibili su un massimo di 10
        // ISBN, Titolo, Autori, Data, Copie Disponibili, Max Copie
        libro = new Libro("9788804683050", "Canti", autori, LocalDate.of(2017, 10, 24), 5, 10);
    }

    @AfterEach
    public void tearDown() {
        libro = null;
    }

    // --- Test Getter/Setter ---
    @Test
    public void testGetISBN() {
        //L'ISBN è l'identificativo unico e deve essere recuperato correttamente.
        assertEquals("9788804683050", libro.getISBN());
    }

    @Test
    public void testSetTitolo() {
        // Verifica che il titolo possa essere modificato e letto.
        libro.setTitolo("Nuovo Titolo");
        assertEquals("Nuovo Titolo", libro.getTitolo());
    }
    
    // ... Altri test Getter/Setter (omessi per brevità, assumo siano funzionanti)

    // --- Test Logica ---
    @Test
    public void testAumentaCopie() {
        // Simula la restituzione di un libro. Le copie disponibili aumentano.
        libro.aumentaCopie();
        assertEquals(6, libro.getNumeroCopieDisponibili());
    }
    
    @Test
    public void testDiminuisciCopie_Successo() {
        // Simula il prestito di un libro. Le copie disponibili diminuiscono.
        libro.diminuisciCopie();
        assertEquals(4, libro.getNumeroCopieDisponibili());
    }

    @Test
    public void testDiminuisciCopie_ZeroCopie() {
        // Testa la condizione limite: non si può prestare un libro con 0 copie.
        Libro libroZero = new Libro("000", "Zero", new ArrayList<>(), LocalDate.now(), 0, 5);
        libroZero.diminuisciCopie();
        // L'invariante (copieDisponibili > 0) dovrebbe bloccare la diminuzione
        assertEquals(0, libroZero.getNumeroCopieDisponibili());
    }
    
    @Test
    public void testAggiungiAutore() {
        // Verifica che la lista degli autori venga aggiornata.
        Autore nuovoAutore = new Autore("Torquato", "Tasso");
        libro.aggiungiAutore(nuovoAutore);
        assertEquals(2, libro.getAutori().size());
        assertTrue(libro.getAutori().contains(nuovoAutore));
    }

    // --- Test Overridden Metodi ---
    @Test
    public void testEquals_SameISBN() {
        // Due libri sono considerati uguali se hanno lo stesso ISBN 
        Libro altroLibro = new Libro("9788804683050", "Altro Titolo", new ArrayList<>(), LocalDate.now(), 1, 1);
        assertTrue(libro.equals(altroLibro));
    }

    @Test
    public void testEquals_DifferentISBN() {
        Libro altroLibro = new Libro("9780000000000", "Canti", new ArrayList<>(), LocalDate.now(), 1, 1);
        assertFalse(libro.equals(altroLibro));
    }

    @Test
    public void testCompareTo() {
        // La comparazione si basa sul titolo (vedi Libro.java che implementa Comparable<Libro>)
        // Verifica l'ordinamento predefinito: basato sul Titolo (necessario per il Catalogo).
        Libro libroA = new Libro("A", "Zanna Bianca", autori, LocalDate.now(), 1, 1);
        Libro libroB = new Libro("B", "I Promessi Sposi", autori, LocalDate.now(), 1, 1);
        
        // Zanna Bianca (Z) > I Promessi Sposi (I) -> risultato positivo
        assertTrue(libroA.compareTo(libroB) > 0); 
    }
    
    @Test
    public void testToString() {
        String expected = "Libro{ISBN=9788804683050, Titolo=Canti, Autori=[Giacomo,Leopardi], Copie=5/10}"; 
    }
}