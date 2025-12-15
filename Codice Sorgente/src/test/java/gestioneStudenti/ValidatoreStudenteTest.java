package gestioneStudenti;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author giorg
 */
/**
 * Test completo per la classe ValidatoreStudente (metodi statici).
 * Verifica la correttezza della validazione per matricola, nome, cognome ed email.
 */
public class ValidatoreStudenteTest {

    // --- Validazione Matricola (controlloMatricola) ---

    @Test
    public void testControlloMatricola_Valida() {
        assertTrue(ValidatoreStudente.controlloMatricola("12345678"), "La matricola 8 cifre numeriche deve essere valida.");
    }
    
    @Test
    public void testControlloMatricola_InvalidaTroppoCorta() {
        assertFalse(ValidatoreStudente.controlloMatricola("1234"), "La matricola troppo corta non deve essere valida.");
    }
    
    @Test
    public void testControlloMatricola_InvalidaTroppoLunga() {
        assertFalse(ValidatoreStudente.controlloMatricola("123456789"), "La matricola troppo lunga non deve essere valida.");
    }
    
    @Test
    public void testControlloMatricola_InvalidaNonNumerica() {
        assertFalse(ValidatoreStudente.controlloMatricola("M1234567"), "La matricola contenente caratteri non numerici non deve essere valida.");
    }
    
    @Test
    public void testControlloMatricola_Nullo() {
        assertFalse(ValidatoreStudente.controlloMatricola(null), "La matricola NULL non deve essere valida.");
    }
    
    @Test
    public void testControlloMatricola_Vuota() {
        assertFalse(ValidatoreStudente.controlloMatricola(""), "La matricola vuota non deve essere valida.");
    }
    

    // --- Validazione Nome (controlloNome) ---

    @Test
    public void testControlloNome_ValidoSingolo() {
        assertTrue(ValidatoreStudente.controlloNome("Giovanni"), "Nome singolo valido.");
    }
    
    @Test
    public void testControlloNome_ValidoCompostoConSpazi() {
        // Test per nomi composti con spazi
        assertTrue(ValidatoreStudente.controlloNome("Maria Giovanna"), "Nome composto con spazi valido.");
    }
    
    @Test
    public void testControlloNome_ValidoConAccentiETipoL() {
         // Test con lettere accentate (assicura che \p{L} funzioni correttamente)
        assertTrue(ValidatoreStudente.controlloNome("Noè"), "Nome con accenti valido.");
    }
    
    @Test
    public void testControlloNome_InvalidoConNumeri() {
        assertFalse(ValidatoreStudente.controlloNome("Paolo3"), "Nome con numeri non valido.");
    }

    @Test
    public void testControlloNome_InvalidoConSimboli() {
        assertFalse(ValidatoreStudente.controlloNome("Paolo!"), "Nome con simboli non valido.");
    }
    
    @Test
    public void testControlloNome_Nullo() {
        assertFalse(ValidatoreStudente.controlloNome(null), "Nome NULL non valido.");
    }
    
    @Test
    public void testControlloNome_Vuoto() {
        assertFalse(ValidatoreStudente.controlloNome(""), "Nome vuoto non valido.");
    }
    
    // --- Validazione Cognome (controlloCognome) ---

    @Test
    public void testControlloCognome_ValidoSingolo() {
        assertTrue(ValidatoreStudente.controlloCognome("Pittaluga"), "Cognome singolo valido.");
    }
    
    @Test
    public void testControlloCognome_ValidoCompostoConTrattino() {
        // Trattino permesso nel cognome secondo la tua RegEx
        assertTrue(ValidatoreStudente.controlloCognome("Rossi-Bianchi"), "Cognome composto con trattino valido.");
    }
    
    @Test
    public void testControlloCognome_ValidoConSpazi() {
         // Spazi permessi nel cognome secondo la tua RegEx
        assertTrue(ValidatoreStudente.controlloCognome("Della Noce"), "Cognome composto con spazi valido.");
    }
    
    @Test
    public void testControlloCognome_InvalidoConSimboli() {
        // Simboli (diversi da trattino) non permessi
        assertFalse(ValidatoreStudente.controlloCognome("Cognome$"), "Cognome con simboli non valido.");
    }
    
    @Test
    public void testControlloCognome_InvalidoConNumeri() {
        assertFalse(ValidatoreStudente.controlloCognome("Cognome1"), "Cognome con numeri non valido.");
    }
    
    @Test
    public void testControlloCognome_Nullo() {
        assertFalse(ValidatoreStudente.controlloCognome(null), "Cognome NULL non valido.");
    }

    // --- Validazione Email (controlloEmail) ---

    @Test
    public void testControlloEmail_ValidaStandard() {
        assertTrue(ValidatoreStudente.controlloEmail("mario.rossi@universita.it"), "Email standard valida.");
    }

    @Test
    public void testControlloEmail_ValidaConTrattiniELettereMaiuscole() {
        assertTrue(ValidatoreStudente.controlloEmail("giu-verdi@Mail.com"), "Email con trattini e maiuscole valida.");
    }

    @Test
    public void testControlloEmail_InvalidaSenzaChiocciola() {
        assertFalse(ValidatoreStudente.controlloEmail("email.dominio.it"), "Email senza @ non valida.");
    }

    @Test
    public void testControlloEmail_InvalidaDominioIncompleto() {
        assertFalse(ValidatoreStudente.controlloEmail("email@dominio"), "Email con dominio incompleto non valida.");
    }
    
    @Test
    public void testControlloEmail_InvalidaCaratteriSpecialiNelNome() {
        assertFalse(ValidatoreStudente.controlloEmail("emai&l@dominio.it"), "Email con caratteri speciali (&) nel nome non valida.");
    }
    
    @Test
    public void testControlloEmail_Nullo() {
        assertFalse(ValidatoreStudente.controlloEmail(null), "Email NULL non valida.");
    }
    
    @Test
    public void testControlloEmail_Vuota() {
        assertFalse(ValidatoreStudente.controlloEmail(""), "Email vuota non valida.");
    }
}