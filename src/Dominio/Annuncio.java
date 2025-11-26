package Dominio;
import java.io.Serializable;
import java.util.Set;
/**
 * La classe astratta {@code Annuncio} rappresenta un annuncio generico, che può essere
 * un annuncio di vendita o di acquisto. Ogni annuncio è associato a un {@link Utente},
 * contiene informazioni sul nome dell'articolo, il prezzo, e un insieme di parole chiave
 * che aiutano nella ricerca e nel filtraggio.
 *
 * <p>Questa classe implementa l'interfaccia {@code Filtrable} e {@code Serializable}.
 * Le sottoclassi {@code AnnuncioVendita} e {@code AnnuncioAcquisto} devono estendere questa
 * classe e, nel caso di {@code AnnuncioVendita}, implementare anche il metodo astratto
 * {@code isExpired()}.</p>
 *
 * @author [Francesca, Matteo]
 * @version 1.0
 */
public abstract class Annuncio implements Filtrable,Serializable {
	private static final long serialVersionUID=1L;
	/**
	 * Identificatore univoco dell' annuncio
	 */
	private int id;
	/**
	 * Utente che ha pubblicato l'annuncio
	 */
	private final Utente utente;
	/**
	 * Nome dell' articolo oggetto dell' annuncio
	 */
	private String nomeArticolo;
	/**
	 * Prezzo dell' articolo
	 */
	private double prezzo;
	/**
	 * Insieme di parole chiave associate a quell' annuncio
	 */
	private Set<String> paroleChiave;
	
	/**
	 * 
	 * @param nomeArticolo nome dell' articolo
	 * @param prezzo prezzo dell' articolo
	 * @param paroleChiave insieme di parole chiave associate all' articolo
	 * @param utente utente che ha inserito l' annuncio
	 */
	
	public Annuncio(String nomeArticolo,double prezzo, Set<String> paroleChiave, Utente utente) {
		
		this.nomeArticolo=nomeArticolo;
		this.prezzo=prezzo;
		this.paroleChiave=paroleChiave;
		this.utente= utente;
	}
	/**
	 * Metodo Astratto che indica se l' annuncio è scaduto.
	 * Deve essere implementato dalle sottoclassi che lo richiedono (es. vendita)
	 * @return {@code true} se l' annuncio è scaduto altrimenti {@code false}
	 */
	public abstract boolean isExpired();
	/**
	 * Restituisce l' identificatore univoco dell' annuncio
	 * 
	 * @return id dell' annuncio
	 */
	public int getId() {
		return id;
	}
	/**
	 * Imposta l' identificatore univoco dell' annuncio
	 * @param nuovo id da assegnare
	 */
	public void setId(int id) {
		this.id=id;
	}
	/**
	 * Restituisce il nome dell' Articolo
	 *
	 * @return nome dell' articolo
	 */
	public String getNome() {
		return nomeArticolo;
	}
	/**
	 * Restituisce il prezzo dell' articolo
	 * @return prezzo dell' articolo
	 */
	public double getPrezzo() {
		return prezzo;
	}
	/**
	 * Restituisce l' insieme delle parole chiave associate all' annuncio
	 * @return set di parole chiave
	 */
	public Set<String> getParoleChiave(){
		return paroleChiave;
	}
	/**
	 * Restituisce l' utente che ha pubblicato l' annuncio.
	 * @return utente associato
	 */
	public Utente getUtente() {
    	return utente;
    }
	/**
     * Verifica se l'annuncio contiene almeno una delle parole chiave specificate.
     *
     * @param Parole set di parole da verificare
     * @return {@code true} se almeno una parola è presente, altrimenti {@code false}
     */
	public boolean haParoleChiave(Set<String> Parole) {
		for(String parola:Parole)
			if(paroleChiave.contains(parola)) {
				return true;
			}
		return false;
	}
	/**
     * Aggiunge una nuova parola chiave all'annuncio.
     *
     * @param parola nuova parola chiave da inserire
     */
	public void inserisciParolaChiave(String parola) {
		paroleChiave.add(parola);
	}
}
