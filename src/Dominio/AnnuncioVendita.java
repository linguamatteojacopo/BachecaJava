package Dominio;

import java.time.LocalDate;
import java.util.Set;

/**
 * La classe {@code AnnuncioVendita} rappresenta un annuncio di vendita
 * pubblicato da un utente. Estende la classe astratta {@link Annuncio}
 * e include una data di scadenza, dopo la quale l'annuncio è considerato
 * non più valido.
 * 
 * <p>Include informazioni sull'articolo in vendita, il prezzo, l'utente
 * che ha creato l'annuncio, le parole chiave associate e la data di scadenza.</p>
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */
public class AnnuncioVendita extends Annuncio {
    private static final long serialVersionUID = 1L;

    /**
     * Data di scadenza dell'annuncio di vendita.
     */
    private final LocalDate dataScadenza;

    /**
     * Costruisce un nuovo {@code AnnuncioVendita} con i dettagli forniti.
     *
     * @param nomeArticolo  nome dell'articolo in vendita
     * @param prezzo        prezzo richiesto per l'articolo
     * @param paroleChiave  insieme di parole chiave associate all'annuncio
     * @param dataScadenza  data di scadenza dell'annuncio
     * @param utente        utente che ha pubblicato l'annuncio
     */
    public AnnuncioVendita(String nomeArticolo, double prezzo, Set<String> paroleChiave, LocalDate dataScadenza, Utente utente) {
        super(nomeArticolo, prezzo, paroleChiave, utente);
        this.dataScadenza = dataScadenza;
    }

    /**
     * Verifica se l'annuncio è scaduto confrontando la data corrente
     * con la data di scadenza dell'annuncio.
     *
     * @return {@code true} se l'annuncio è scaduto, altrimenti {@code false}
     */
    @Override 
    public boolean isExpired() {
        return LocalDate.now().isAfter(dataScadenza);
    }

    /**
     * Restituisce la data di scadenza dell'annuncio.
     *
     * @return data di scadenza come {@link LocalDate}
     */
    public LocalDate getDataScadenza() {
        return dataScadenza;
    }

    /**
     * Restituisce una rappresentazione testuale dell'annuncio di vendita,
     * comprensiva di ID, nome articolo, prezzo, scadenza, parole chiave e nome utente.
     *
     * @return stringa descrittiva dell'annuncio
     */
    @Override
    public String toString() {
        return "Vendita - ID: " + getId() +
               ", Articolo: " + getNome() +
               ", Prezzo: " + getPrezzo() +
               ", Scadenza: " + getDataScadenza() +
               ", Parole Chiave: " + getParoleChiave() +
               ", Utente: " + getUtente().getNome();
    }
}
