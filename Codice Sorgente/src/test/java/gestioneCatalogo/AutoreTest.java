package gestioneCatalogo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author giorg
 */
/**
 * Test completo per la classe Autore.
 */
public class AutoreTest {

    private Autore autore;

    @BeforeEach
    public void setUp() {
        // Inizializzazione comune per ogni test
        autore = new Autore("Mario", "Rossi");
    }

    @AfterEach
    public void tearDown() {
        //pulizia dopo ogni test
        autore = null;
    }

    // --- Test Getter/Setter ---
    @Test
    public void testGetNomi() {
        //verifica che il getter recuperi correttamente il nome impostato nel setUp
        assertEquals("Mario", autore.getNomi());
    }

    @Test
    public void testGetCognome() {
        //idem del metodo di sopra
        assertEquals("Rossi", autore.getCognome());
    }

    @Test
    public void testSetNomi() {
        //Test per capire se si è in grado di modificare il nome
        autore.setNomi("Luigi");
        assertEquals("Luigi", autore.getNomi());
    }

    @Test
    public void testSetCognome() {
        //idem per la versione del Cognome
        autore.setCognome("Verdi");
        assertEquals("Verdi", autore.getCognome());
    }

    // --- Test Metodi Override ---
    @Test
    public void testToString() {
        // Verifica che il formato atteso sia "nomi,cognome"
        assertEquals("Mario,Rossi", autore.toString());
    }

    @Test
    public void testEquals_SameObject() {
        assertTrue(autore.equals(autore));
    }

    @Test
    public void testEquals_EqualObjects() {
        Autore altroAutore = new Autore("Mario", "Rossi");
        assertTrue(autore.equals(altroAutore));
    }

    @Test
    public void testEquals_DifferentNomi() {
        Autore altroAutore = new Autore("Luigi", "Rossi");
        assertFalse(autore.equals(altroAutore));
    }

    @Test
    public void testEquals_DifferentCognome() {
        Autore altroAutore = new Autore("Mario", "Verdi");
        assertFalse(autore.equals(altroAutore));
    }
    
    @Test
    public void testEquals_NullObject() {
        //verifica che l'oggetto NON sia uguale a null
        assertFalse(autore.equals(null));
    }

    @Test
    public void testHashCode_EqualObjects() {
        //oggetti uguali (equals==true) devono avere lo stesso hashcode
        Autore altroAutore = new Autore("Mario", "Rossi");
        assertEquals(autore.hashCode(), altroAutore.hashCode());
    }
    
    @Test
    public void testHashCode_DifferentObjects() {
        //il contrario di EqualObjects
        Autore altroAutore = new Autore("Luigi", "Verdi");
        assertNotEquals(autore.hashCode(), altroAutore.hashCode());
    }
}