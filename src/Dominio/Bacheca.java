package Dominio;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.Iterator;
import java.time.LocalDate;
import eccezioni.AnnuncioNonTrovatoException;
import eccezioni.AutorizzazioneNegataException;

/**
 * La classe {@code Bacheca} rappresenta una collezione di annunci (vendita e acquisto),
 * permettendo all' utente di inserire, rimuovere, cercare e salvare gli annunci.
 * 
 * <p>Offre funzionalità di:
 * <ul>
 *   <li>Inserimento di annunci con assegnazione di ID univoco</li>
 *   <li>Rimozione di annunci con controllo di autorizzazione</li>
 *   <li>Ricerca di annunci per parole chiave</li>
 *   <li>Pulizia automatica degli annunci di vendita scaduti</li>
 *   <li>Persistenza su file tramite serializzazione</li>
 * </ul>
 * 
 * <p>Questa classe implementa {@code Iterable<Annuncio>} per consentire la lettura degli annunci.
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */

public class Bacheca implements Iterable<Annuncio>, Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Crea una lista di {@code Annuncio}}
     */
    private List<Annuncio> Annunci;
    /**
     * <p>Id dell' annuncio creato, viene gestita la creazione di annuncio dalla classe bacheca tramite il metodo setId()
     * per poter inizialmente gli annunci salvati su file e poi recuperarli
     */
    private int prossimoId = 1;

    /**
     * Crea una nuova istanza di {@code Bacheca} vuota.
     */
    public Bacheca() {
        this.Annunci = new ArrayList<>();
    }

    /**
     * Inserisce un nuovo annuncio (di qualsiasi tipo) nella bacheca
     * e assegna un ID univoco all'annuncio.
     *
     * @param annuncio l'annuncio da inserire
     */
    public void inserisciAnnuncio(Annuncio annuncio) {
        annuncio.setId(prossimoId++);
        Annunci.add(annuncio);
    }

    /**
     * Inserisce un nuovo {@code AnnuncioAcquisto} e restituisce
     * la lista di annunci attualmente in bacheca che contengono
     * almeno una parola chiave in comune con l'annuncio inserito.
     *
     * @param annuncio l'annuncio di acquisto da inserire
     * @return lista di annunci corrispondenti per parole chiave
     */
    public List<Annuncio> inserisciAnnuncioAcquisto(AnnuncioAcquisto annuncio) {
    	annuncio.setId(prossimoId++);
        Annunci.add(annuncio);
        return cercaPerParoleChiave(annuncio.getParoleChiave());
    }

    /**
     * Inserisce una nuova parola chiave in un annuncio esistente,
     * solo se richiesta dall'autore dell'annuncio.
     *
     * @param idAnnuncio ID dell'annuncio da aggiornare
     * @param richiedente utente che richiede l'inserimento
     * @param nuovaParola la parola chiave da aggiungere
     * @throws AnnuncioNonTrovatoException se l'annuncio non esiste
     * @throws AutorizzazioneNegataException se l'utente non è autorizzato
     */
    public void inserisciParolaChiave(int idAnnuncio, Utente richiedente, String nuovaParola)
            throws AnnuncioNonTrovatoException, AutorizzazioneNegataException {
        Annuncio a = getAnnuncioById(idAnnuncio);
        if (!a.getUtente().equals(richiedente)) {
            throw new AutorizzazioneNegataException("Non sei autorizzato a modificare un annuncio che non hai creato");
        }
        a.inserisciParolaChiave(nuovaParola);
    }

    /**
     * Rimuove un annuncio se l'utente è autorizzato.
     *
     * @param id ID dell'annuncio da rimuovere
     * @param utente utente che richiede la rimozione
     * @throws AnnuncioNonTrovatoException se l'annuncio non esiste
     * @throws AutorizzazioneNegataException se l'utente non è autorizzato
     */
    public void rimuoviAnnuncio(int id, Utente utente)
            throws AnnuncioNonTrovatoException, AutorizzazioneNegataException {
        Annuncio annuncio = getAnnuncioById(id);
        if (!annuncio.getUtente().equals(utente)) {
            throw new AutorizzazioneNegataException("Non sei autorizzato a rimuovere l'annuncio");
        }
        Annunci.remove(annuncio);
    }

    /**
     * Rimuove dalla bacheca gli annunci di vendita scaduti se richiesto dall' utente.
     */
    public void pulisciBacheca() {
        LocalDate oggi = LocalDate.now();
        Annunci.removeIf(a -> a instanceof AnnuncioVendita
                && ((AnnuncioVendita) a).getDataScadenza().isBefore(oggi));
    }

    /**
     * Cerca e restituisce gli annunci che contengono almeno una parola chiave specificata.
     *
     * @param paroleChiave l'insieme delle parole chiave da cercare
     * @return lista di annunci trovati
     */
    public List<Annuncio> cercaPerParoleChiave(Set<String> paroleChiave) {
        List<Annuncio> trovati = new ArrayList<>();
        for (Annuncio a : Annunci) {
            if (a.haParoleChiave(paroleChiave)) {
                trovati.add(a);
            }
        }
        return trovati;
    }


    /**
     * Aggiorna il valore del prossimo ID, utile dopo aver caricato una bacheca da file.
     */
    public void aggiornaProssimoId() {
        int max = 0;
        for (Annuncio a : Annunci) {
            if (a.getId() > max) {
                max = a.getId();
            }
        }
        prossimoId = max + 1;
    }

    /**
     * Restituisce un {@code Iterator} di sola lettura sugli annunci della bacheca.
     * Qualsiasi tentativo di modifica tramite l'iterator causerà un'eccezione
     * {@code UnsupportedOperationException}.
     *
     * @return un {@code Iterator<Annuncio>} non modificabile
     */
    @Override
    public Iterator<Annuncio> iterator() {
        return Collections.unmodifiableList(Annunci).iterator();
    }

    /**
     * Salva la bacheca su un file.
     *
     * @param percorsoFile il percorso del file dove salvare la bacheca
     * @throws IOException se si verifica un errore di scrittura
     */
    public void salvaBacheca(String percorsoFile) throws IOException {
        try (ObjectOutputStream fBinarioOut = new ObjectOutputStream(new FileOutputStream(percorsoFile))) {
            fBinarioOut.writeObject(this);
        }
    }

    /**
     * Carica una bacheca da file.
     *
     * @param percorsoFile il percorso del file da cui caricare la bacheca
     * @return la bacheca caricata
     * @throws IOException se si verifica un errore di lettura
     * @throws ClassNotFoundException se la classe {@code Bacheca} non è trovata
     */
    public static Bacheca caricaBacheca(String percorsoFile) throws IOException, ClassNotFoundException {
        try (ObjectInputStream fBinarioIn = new ObjectInputStream(new FileInputStream(percorsoFile))) {
            return (Bacheca) fBinarioIn.readObject();
        }
    }

    /**
     * Restituisce l'annuncio con l'ID specificato.
     *
     * @param id l'ID dell'annuncio da cercare
     * @return l'annuncio trovato
     * @throws AnnuncioNonTrovatoException se l'annuncio non esiste
     */
    private Annuncio getAnnuncioById(int id) throws AnnuncioNonTrovatoException {
        for (Annuncio a : Annunci) {
            if (a.getId() == id) {
                return a;
            }
        }
        throw new AnnuncioNonTrovatoException("Annuncio con id: " + id + " non trovato");
    }
}