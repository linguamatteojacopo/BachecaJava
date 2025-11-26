package Dominio;

import java.util.Set;

/**
 * L'interfaccia {@code Filtrable} definisce un contratto per gli oggetti
 * che possono essere filtrati tramite parole chiave.
 *
 * <p>È pensata per essere implementata da classi come {@link Annuncio},
 * che offrono un insieme di parole chiave e permettono di verificare
 * se vi è una corrispondenza con parole chiave cercate.</p>
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */
public interface Filtrable {

    /**
     * Verifica se l'oggetto contiene almeno una delle parole chiave specificate.
     *
     * @param paroleChiave insieme di parole chiave da verificare
     * @return {@code true} se almeno una parola chiave è presente, altrimenti {@code false}
     */
    boolean haParoleChiave(Set<String> paroleChiave);
}
