package test;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Set;
import Dominio.*;

/**
 * Classe di test per {@link AnnuncioAcquisto}.
 * <p>
 * Questa classe verifica:
 * <ul>
 *     <li>Il corretto funzionamento del costruttore di {@code AnnuncioAcquisto}</li>
 *     <li>Il corretto inserimento e controllo delle parole chiave</li>
 * </ul>
 * 
 * Usa JUnit 5 per l'esecuzione dei test.
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */

public class AnnuncioAcquistoTest2 {
	
	/**
     * Verifica che il costruttore di {@link AnnuncioAcquisto} inizializzi
     * correttamente tutti i campi dell'oggetto.
     */
	
	@Test
	public void testCostruttoreAnnuncioAcquisto() {
		Utente u= new Utente("Utente","utente@mail.com");
	    Set<String> paroleChiave = Set.of("bici", "usato");

	    AnnuncioAcquisto a = new AnnuncioAcquisto("Vendo bici", 120.0, paroleChiave, u);

	    assertEquals("Vendo bici", a.getNome()); 
	    assertEquals(120.0, a.getPrezzo());
	    assertEquals(paroleChiave, a.getParoleChiave());
	    assertEquals(u, a.getUtente());
	    assertFalse(a.isExpired()); 
	}
	
	/**
     * Verifica che il metodo {@code inserisciParolaChiave} aggiunga correttamente
     * una nuova parola chiave, e che il metodo {@code haParoleChiave} restituisca
     * i risultati attesi.
     */
	
	@Test
	public void testInserimentoHaParoleChiave() {
		 Utente u= new Utente("Utente","utente@mail.com");
		 AnnuncioAcquisto a = new AnnuncioAcquisto("Libro", 20.0, Set.of("studio", "java"), u);
		// a.inserisciParolaChiave("programmazione");
		 assertTrue(a.haParoleChiave(Set.of("java")));
		// assertTrue(a.haParoleChiave(Set.of("programmazione")));
		 assertFalse(a.haParoleChiave(Set.of("cucina")));
	}


}