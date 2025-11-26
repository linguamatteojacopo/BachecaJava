package Dominio;

import java.util.Set;

/**
 * La classe {@code AnnuncioAcquisto} rappresenta un annuncio di acquisto.
 * Estende la classe astratta {@link Annuncio} e implementa il metodo
 * {@code isExpired()} restituendo sempre {@code false}, poiché
 * un annuncio di acquisto non ha scadenza.
 * 
 * <p>Contiene informazioni come il nome dell'articolo, il prezzo offerto,
 * le parole chiave per la ricerca e l'utente che ha creato l'annuncio.</p>
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */
public class AnnuncioAcquisto extends Annuncio {
    private static final long serialVersionUID = 1L;

    /**
     * Costruisce un nuovo {@code AnnuncioAcquisto} con i dettagli specificati.
     *
     * @param nomeArticolo nome dell'articolo richiesto
     * @param prezzo       prezzo offerto per l'articolo
     * @param paroleChiave parole chiave associate all'articolo
     * @param utente       utente che ha creato l'annuncio
     */
    public AnnuncioAcquisto(String nomeArticolo, double prezzo, Set<String> paroleChiave, Utente utente) {
        super(nomeArticolo, prezzo, paroleChiave, utente);
    }

    /**
     * Indica che un annuncio di acquisto non scade mai.
     *
     * @return sempre {@code false}
     */
    @Override
    public boolean isExpired() {
        return false;
    }

    /**
     * Il metodo restituisce una rappresentazione testuale dell'annuncio di acquisto,
     * contenente ID, nome dell'articolo, prezzo, parole chiave e nome utente.
     *
     * @return stringa descrittiva dell'annuncio
     */
    @Override
    public String toString() {
        return "Acquisto - ID: " + getId() +
               ", Articolo: " + getNome() +
               ", Prezzo: " + getPrezzo() +
               ", Parole Chiave: " + getParoleChiave() +
               ", Utente: " + getUtente().getNome();
    }
}
