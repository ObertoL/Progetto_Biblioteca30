package gestionePrestiti;

import java.util.Collections;
import gestioneStudenti.Studente;
import gestioneCatalogo.Libro;
import java.time.LocalDate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author giorg
 */
/**
 * Test completo per la classe Prestito.
 */
public class PrestitoTest {

    private Studente studente;
    private Libro libro;
    private LocalDate dataRestituzione;
    private Prestito prestito;

    @BeforeEach
    public void setUp() {
        studente = new Studente("M54321", "Laura", "Neri", "l.neri@uni.it");
        
        libro = new Libro("1111111111111", "Il Piccolo Principe", Collections.emptyList(), LocalDate.of(1943, 1, 1), 1, 1);
        // Data di restituzione di riferimento: tra due settimane
        dataRestituzione = LocalDate.now().plusWeeks(2);
        prestito = new Prestito(studente, libro, dataRestituzione);
    }

    @AfterEach
    public void tearDown() {
        prestito = null;
    }

    // --- Test Getter/Setter ---
    @Test
    public void testGetStudente() {
        // Verifica che l'oggetto Studente sia associato correttamente.
        assertEquals(studente, prestito.getStudente());
    }

    @Test
    public void testGetLibro() {
        // Verifica che l'oggetto Libro sia associato correttamente.
        assertEquals(libro, prestito.getLibro());
    }

    @Test
    public void testGetDataPrevistaRestituzione() {
        // Verifica che la data sia impostata correttamente.
        assertEquals(dataRestituzione, prestito.getDataPrevistaRestituzione());
    }
    
    @Test
    public void testSetDataPrevistaRestituzione() {
        // Verifica la capacità di modificare la data di restituzione.
        LocalDate nuovaData = LocalDate.now().plusWeeks(3);
        prestito.setDataPrevistaRestituzione(nuovaData);
        assertEquals(nuovaData, prestito.getDataPrevistaRestituzione());
    }

    // --- Test Comparazione (compareTo) ---
    @Test
    public void testCompareTo_Before() {
        // PrestitoPassato scade un giorno prima del riferimento.
        Prestito prestitoPassato = new Prestito(studente, libro, dataRestituzione.minusDays(1));
        // Il mio prestito ha data di restituzione successiva, quindi è "maggiore" (positivo)
        assertTrue(prestito.compareTo(prestitoPassato) > 0); 
    }

    @Test
    public void testCompareTo_After() {
        Prestito prestitoFuturo = new Prestito(studente, libro, dataRestituzione.plusDays(1));
        // Il mio prestito ha data di restituzione precedente, quindi è "minore" (negativo)
        assertTrue(prestito.compareTo(prestitoFuturo) < 0);
    }
    
    @Test
    public void testCompareTo_Equal() {
        // Verifica che prestiti con la stessa data di scadenza siano equivalenti nell'ordinamento.
        Prestito prestitoUguale = new Prestito(studente, libro, dataRestituzione);
        assertEquals(0, prestito.compareTo(prestitoUguale));
    }
}