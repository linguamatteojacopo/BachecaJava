package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Set;
import Dominio.*;

/**
 * Test di unità per la classe {@link AnnuncioVendita}.
 * 
 * <p>Verifica il corretto funzionamento del costruttore e dei metodi 
 * della classe {@code AnnuncioVendita}.
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */
class AnnuncioVenditaTest {

    /**
     * Test che verifica la corretta creazione di un {@link AnnuncioVendita}
     * e il corretto valore del nome.
     */
    @Test
    void testCostruttoreAnnuncioVendita() {
        Utente u = new Utente("Utente", "utente@gmail.com");
        AnnuncioVendita a = new AnnuncioVendita(
            "Airpods",
            200.20,
            Set.of("cuffie", "headphones"),
            LocalDate.now(),
            u
        );

        assertEquals("Airpods", a.getNome());
    }

}