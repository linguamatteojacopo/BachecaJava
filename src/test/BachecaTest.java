package test;

import Dominio.*;
import eccezioni.*;
import org.junit.jupiter.api.*;

import java.io.File;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test di unità per la classe {@link Bacheca}.
 * 
 * <p>Verifica il corretto funzionamento delle operazioni principali della bacheca:
 * <ul>
 *     <li>Inserimento annunci</li>
 *     <li>Rimozione annunci (autorizzato e non autorizzato)</li>
 *     <li>Aggiunta parole chiave</li>
 *     <li>Pulizia degli annunci scaduti</li>
 *     <li>Ricerca per parole chiave</li>
 *     <li>Persistenza tramite serializzazione e deserializzazione</li>
 * </ul>
 * 
 * @author [TUO NOME]
 * @version 1.0
 */
class BachecaTest {

    private Bacheca bacheca;
    private Utente utente;

    /**
     * Setup eseguito prima di ogni test: crea una nuova {@link Bacheca} e un {@link Utente} di test.
     */
    @BeforeEach
    void setUp() {
        bacheca = new Bacheca();
        utente = new Utente("Mario Rossi", "mario@example.com");
    }

    /**
     * Verifica che l'inserimento di un annuncio funzioni correttamente.
     */
    @Test
    void testInserisciAnnuncio() {
        AnnuncioVendita a = new AnnuncioVendita("Libro", 10.0, Set.of("studio"), LocalDate.now().plusDays(3), utente);
        bacheca.inserisciAnnuncio(a);
        assertTrue(bacheca.iterator().hasNext());
    }

    /**
     * Verifica che un utente autorizzato possa rimuovere un proprio annuncio.
     */
    @Test
    void testRimuoviAnnuncioAutorizzato() throws Exception {
        AnnuncioVendita a = new AnnuncioVendita("Penna", 2.0, Set.of("scuola"), LocalDate.now().plusDays(1), utente);
        bacheca.inserisciAnnuncio(a);
        bacheca.rimuoviAnnuncio(a.getId(), utente);
        assertFalse(bacheca.iterator().hasNext());
    }

    /**
     * Verifica che un utente non autorizzato non possa rimuovere annunci di altri utenti.
     */
    @Test
    void testRimuoviAnnuncioNonAutorizzato() {
        AnnuncioVendita a = new AnnuncioVendita("TV", 2.0, Set.of("elettrodomestici"), LocalDate.now().plusDays(1), utente);
        bacheca.inserisciAnnuncio(a);
        Utente altro = new Utente("Giulia Bianchi", "giulia@example.com");

        assertThrows(AutorizzazioneNegataException.class, () -> bacheca.rimuoviAnnuncio(a.getId(), altro));
    }

    /**
     * Verifica che sia possibile aggiungere una nuova parola chiave ad un annuncio.
     */
    @Test
    void testInserisciParolaChiave() throws Exception {
        AnnuncioVendita a = new AnnuncioVendita("PC", 500.0, new HashSet<>(Set.of("informatica")), LocalDate.now().plusDays(10), utente);
        bacheca.inserisciAnnuncio(a);
        bacheca.inserisciParolaChiave(a.getId(), utente, "tecnologia");
        assertTrue(a.getParoleChiave().contains("tecnologia"));
    }

    /**
     * Verifica che la pulizia della bacheca rimuova correttamente gli annunci scaduti.
     */
    @Test
    void testPulisciBacheca() {
        AnnuncioVendita scaduto = new AnnuncioVendita("Mouse", 15.0, Set.of("accessorio"), LocalDate.now().minusDays(1), utente);
        bacheca.inserisciAnnuncio(scaduto);
        bacheca.pulisciBacheca();
        assertFalse(bacheca.iterator().hasNext());
    }

    /**
     * Verifica la ricerca di annunci in base a parole chiave.
     */
    @Test
    void testCercaPerParoleChiave() {
        AnnuncioVendita a = new AnnuncioVendita("Tablet", 200.0, Set.of("elettronica", "android"), LocalDate.now().plusDays(5), utente);
        bacheca.inserisciAnnuncio(a);
        List<Annuncio> risultati = bacheca.cercaPerParoleChiave(Set.of("android"));
        assertEquals(1, risultati.size());
    }

    /**
     * Verifica il corretto funzionamento della serializzazione e deserializzazione della bacheca.
     */
    @Test
    void testSerializzazione() throws Exception {
        AnnuncioVendita a = new AnnuncioVendita("Libro", 15.0, Set.of("lettura"), LocalDate.now().plusDays(2), utente);
        bacheca.inserisciAnnuncio(a);
        bacheca.salvaBacheca("bacheca_test.dat");

        Bacheca caricata = Bacheca.caricaBacheca("bacheca_test.dat");
        assertTrue(caricata.iterator().hasNext());

        new File("bacheca_test.dat").delete(); // cleanup del file temporaneo
    }
}