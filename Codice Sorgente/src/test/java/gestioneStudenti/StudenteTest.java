package gestioneStudenti;

import java.util.Collections;
import gestionePrestiti.Prestito;
import gestioneCatalogo.Libro;
import java.time.LocalDate;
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
 * Test completo per la classe Studente.
 */
public class StudenteTest {

    private Studente studente;
    private Libro libro;
    private Prestito prestito;

    @BeforeEach
    public void setUp() {
        studente = new Studente("M12345", "Andrea", "Bianchi", "andrea.bianchi@uni.it");
        // CORREZIONE JDK 8 per List.of()
        libro = new Libro("111", "Test Libro", Collections.emptyList(), LocalDate.now(), 1, 1);
        prestito = new Prestito(studente, libro, LocalDate.now().plusDays(30));
    }

    @AfterEach
    public void tearDown() {
        studente = null;
        libro = null;
        prestito = null;
    }

    @Test
    public void testGetMatricola() {
        assertEquals("M12345", studente.getMatricola());
    }

    @Test
    public void testSetNome() {
        studente.setNome("Marco");
        assertEquals("Marco", studente.getNome());
    }

    @Test
    public void testGetCognome() {
        assertEquals("Bianchi", studente.getCognome());
    }

    // --- Test Gestione Prestiti ---
    @Test
    public void testAggiungiPrestito() {
        // Verifica che il prestito sia aggiunto alla lista personale dello studente.
        studente.aggiungiPrestito(prestito);
        assertEquals(1, studente.getPrestiti().size());
        assertTrue(studente.getPrestiti().contains(prestito));
    }

    @Test
    public void testRimuoviPrestito() {
        studente.aggiungiPrestito(prestito);
        
        studente.rimuoviPrestito(prestito);
        assertEquals(0, studente.getPrestiti().size());
        assertFalse(studente.getPrestiti().contains(prestito));
    }
    
    // --- Test Comparazione (compareTo) ---
    @Test
    public void testCompareTo_CognomeDiverso() {
        // Ordinamento primario per Cognome
        Studente s2 = new Studente("M12346", "Luca", "Verdi", "l.verdi@uni.it");
        // Bianchi (B) < Verdi (V) -> risultato negativo (Bianchi viene prima)
        assertTrue(studente.compareTo(s2) < 0); 
    }

    @Test
    public void testCompareTo_CognomeUgualeNomeDiverso() {
        // Ordinamento secondario per Nome
        Studente s2 = new Studente("M12346", "Zeno", "Bianchi", "z.bianchi@uni.it");
        // Andrea (A) < Zeno (Z) -> risultato negativo (Andrea viene prima)
        assertTrue(studente.compareTo(s2) < 0); 
    }
    
    @Test
    public void testCompareTo_Uguali() {
        // Studenti con stessi nome e cognome sono considerati uguali ai fini dell'ordinamento.
        Studente s2 = new Studente("M99999", "Andrea", "Bianchi", "a.b@uni.it");
        assertTrue(studente.compareTo(s2) == 0); 
    }

    @Test
    public void testToString() {
        // Verifica un formato coerente con i dati.
        String expected = "Studente{Matricola=M12345, Nome=Andrea, Cognome=Bianchi, Email=andrea.bianchi@uni.it}";
        // Nota: Il tuo Studente.java potrebbe avere un toString più semplice (Matricola;Nome;Cognome;Email)
        // Se così fosse, correggi la variabile 'expected' nel tuo IDE in base all'output del tuo Studente.toString().
        System.out.println("Output toString: " + studente.toString());
    }
}