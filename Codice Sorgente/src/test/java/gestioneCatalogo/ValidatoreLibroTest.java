package gestioneCatalogo;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author giorg
 */
/**
 * Test completo per la classe ValidatoreLibro (metodi statici).
 */
public class ValidatoreLibroTest {

    // --- Validazione ISBN (controlloISBN) ---
    @Test
    public void testControlloISBN_Valido978() {
        // Verifica un ISBN standard valido (13 cifre, con prefisso 978).
        assertTrue(ValidatoreLibro.controlloISBN("9781234567890"));
    }

    @Test
    public void testControlloISBN_ValidoConTrattiniEOspazi() {
        // Verifica che il validatore gestisca correttamente la pulizia e validazione di formattazione non numerica.
        assertTrue(ValidatoreLibro.controlloISBN("978-1-23456-789-0"));
    }

    @Test
    public void testControlloISBN_InvalidoLunghezza() {
        // Verifica il fallimento per lunghezza errata (deve essere 13 cifre).
        assertFalse(ValidatoreLibro.controlloISBN("978123456789")); // 12 cifre dopo 978/979
    }

    @Test
    public void testControlloISBN_InvalidoPrefisso() {
        // Verifica il fallimento se il prefisso non è 978 o 979.
        assertFalse(ValidatoreLibro.controlloISBN("1231234567890")); // Prefisso non 978 o 979
    }

    @Test
    public void testControlloISBN_Nullo() {
        // Gestione di un input nullo.
        assertFalse(ValidatoreLibro.controlloISBN(null));
    }

    // --- Validazione Titolo (controlloTitolo) ---
    @Test
    public void testControlloTitolo_Valido() {
        // Verifica la validità di un titolo standard.
        assertTrue(ValidatoreLibro.controlloTitolo("Il Titolo del Libro"));
    }
    
    @Test
    public void testControlloTitolo_Vuoto() {
        // Un titolo non può essere una stringa vuota.
        assertFalse(ValidatoreLibro.controlloTitolo(""));
    }

    // --- Validazione Autori (controlloNome / controlloCognome) ---
    @Test
    public void testControlloNome_Valido() {
        // Verifica la validità di nomi composti (spazi permessi).
        assertTrue(ValidatoreLibro.controlloNome("Giulio Cesare"));
    }
    
    @Test
    public void testControlloCognome_Valido() {
        // Verifica la validità di cognomi contenenti caratteri speciali permessi (e.g., il trattino).
        assertTrue(ValidatoreLibro.controlloCognome("Pittaluga-Rossi"));
    }

    @Test
    public void testControlloCognome_InvalidoConSimboli() {
        // Verifica il rifiuto di caratteri speciali non permessi (e.g., punto interrogativo).
        assertFalse(ValidatoreLibro.controlloCognome("Cognome?"));
    }

    // --- Validazione Data (controlloData) ---
    @Test
    public void testControlloData_DataPassata() {
        // La data di pubblicazione deve essere nel passato.
        assertTrue(ValidatoreLibro.controlloData(LocalDate.of(2000, 1, 1)));
    }

    @Test
    public void testControlloData_DataFutura() {
        // Rifiuta le date nel futuro.
        assertFalse(ValidatoreLibro.controlloData(LocalDate.now().plusDays(1)));
    }

    // --- Validazione Copie (controlloCopie) ---
    @Test
    public void testControlloCopie_Valido() {
        // Le copie devono essere un numero intero positivo.
        assertTrue(ValidatoreLibro.controlloCopie("10"));
    }

    @Test
    public void testControlloCopie_InvalidoZero() {
        // Impedisce l'inserimento di "0" copie per la creazione.
        assertFalse(ValidatoreLibro.controlloCopie("0")); // La tua logica in ValidatoreLibro impedisce lo zero
    }
    
    @Test
    public void testControlloCopie_InvalidoNonNumerico() {
        assertFalse(ValidatoreLibro.controlloCopie("dieci"));
    }

    // --- Validazione Copie Max (controlloCopieMax) ---
    @Test
    public void testControlloCopieMax_Valido() {
        // nuovoMax = 10, inPrestito = 5. OK.
        assertTrue(ValidatoreLibro.controlloCopieMax(10, 5)); 
    }
    
    @Test
    public void testControlloCopieMax_InvalidoMinorePrestito() {
        // nuovoMax = 4, inPrestito = 5. FALLISCE.
        assertFalse(ValidatoreLibro.controlloCopieMax(4, 5)); 
    }
}