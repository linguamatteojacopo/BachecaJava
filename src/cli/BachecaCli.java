package cli;
import jbook.util.Input;
import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.time.LocalDate;
import java.io.IOException;
import Dominio.*;
/**
 * La classe {@code CLI} rappresenta l'interfaccia a riga di comando con cui l' utente interagisce con il sistema.
 * 
 * <p> L' interfaccia a riga di comando permette di interfacciarsi in modo intuitivo al sistema
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */
public class BachecaCli {
	/**
	 * Bacheca principale contenente tutti gli annunci
	 */
	private static Bacheca bacheca= new Bacheca();
	/**
	 * Utente attualmente autenticato nel sistema
	 */
	private static Utente utenteAttivo;
	
	/**
	 * Metodo principale main eseguito all' avvio del programma
	 * Inizializza la bacheca, gestisce il login tramite invocazione di funzioni e mostra il menu principale
	 * 
	 */
	public static void main(String Args[]) {
		bacheca=inizializzaBacheca();
		bacheca.aggiornaProssimoId();
		loginUtente();
		boolean on=true;
		while(on) {
			visualizzaMenu();
			String scelta=Input.readString("Inserire la scelta:");
			switch(scelta){
			case "1"-> inserisciParolaChiave();
			case "2"-> inserisciAnnuncio();
			case "3"-> rimuoviAnnucio();
			case "4"-> cercaPerParoleChiave();
			case "5" -> {
				bacheca.pulisciBacheca();
				System.out.println("Annunci scaduti rimossi");
			}
			case "6" -> visualizzAnnunci();
			case "7"-> {
				salvaBachecaSuRichiesta();
				on=false;
			}
			}
		}
		
	}
	/**
	 * Gestisce l' autenticazione dell' utente richiedendo nome ed email
	 */
	public static void loginUtente() {
		String nome=Input.readString("Inserisci il nome: ");
		String email=Input.readString("Inserisci la tua email:");
		utenteAttivo=new Utente(nome,email);
	}
	/**
	 Chiede all'utente se vuole caricare una bacheca esistente da file
     * o crearne una nuova vuota.
     *
     * @return una bacheca caricata da file o una nuova istanza vuota
	 */
	private static Bacheca inizializzaBacheca() {
		String sc=Input.readString("Vuoi caricare la bacheca da file? s/n").toLowerCase();
		if(sc.equals("s")) {
			String percorso= Input.readString("Inserisci percorso del file: ");
			try {
				 return Bacheca.caricaBacheca(percorso);
			}catch (Exception e) {
				System.out.println("Errore nel caricamento: "+e.getMessage());
				System.out.println("Verrà usata una bacheca vuota");
			}
		}
		return new Bacheca();
	}
	/**
	 * Metodo che permette di mostrare il menu con le azioni disponibili all' utente
	 */
	private static void visualizzaMenu() {
		System.out.println("""
		 \n---Menu Bacheca---
		 1. Inserisci parola chiave
		 2. Inserisci annuncio
		 3. Rimuovi annuncio
		 4. Cerca articoli per parola chiave
		 5. Pulisci bacheca (annunci scaduti)
		 6. Visualizza Annunci 
		 7. Salva ed esci
		 Scelta:
				""");
	}
	/**
	 * Permette all' utente di aggiungere una nuova parola chiave interfacciandosi con la funzione presente nella bacheca
	 */
	private static void inserisciParolaChiave() {
		  try {
			  	int id = Input.readInt("ID annuncio da modificare: ");
		        System.out.print("Nuova parola chiave: ");
		        String parola = Input.readString().trim();

		        bacheca.inserisciParolaChiave(id, utenteAttivo, parola);
		        System.out.println("Parola chiave aggiunta.");
		    } catch (Exception e) {
		        System.out.println("Errore: " + e.getMessage());
		    }
	}
	/**
	 * Consente all'utente di inserire un nuovo annuncio, specificando il tipo (vendita o acquisto).
	 */
	private static void inserisciAnnuncio() {
		String Tipo= Input.readString("Inserisci tipo di Annuncio: ").trim().toLowerCase();
		String Nome= Input.readString("Inserisci il nome dell' articolo: ");
		Double Prezzo=Input.readDouble("Inserisci il prezzo dell' articolo: ");
		Set<String> ParoleChiave= new HashSet<>(Arrays.asList(Input.readString("Inserisci parole chiave: ").split("\\s*,\\s*")));
		if(Tipo.equals("vendita")) {
			System.out.print("Data di scadenza (YYYY-MM-DD): ");
			LocalDate DataScadenza = LocalDate.parse(Input.readString());
			AnnuncioVendita a= new AnnuncioVendita(Nome, Prezzo, ParoleChiave,DataScadenza, utenteAttivo);
			bacheca.inserisciAnnuncio(a);
			System.out.println("Annuncio di vendita generato con ID: "+a.getId());
		}else if(Tipo.equals("acquisto")) {
			AnnuncioAcquisto a= new AnnuncioAcquisto(Nome, Prezzo, ParoleChiave, utenteAttivo);
			List<Annuncio> risultati=bacheca.inserisciAnnuncioAcquisto(a);
			System.out.println("Annuncio di acquisto generato con ID:"+a.getId());
			System.out.println("Sono presenti i seguenti articoli compatibili: ");
			for(Annuncio match: risultati)
				System.out.println(match);
		}else
				System.out.println("Tipo non valido");
	}
	/**
	 * Rimuove un articolo dalla bacheca, se l' utente è autorizzato
	 */
	private static void rimuoviAnnucio() {
		int id= Input.readInt("Inserisci l' id dell' annuncio da rimuovere: ");
		try {
			bacheca.rimuoviAnnuncio(id, utenteAttivo);
			System.out.println("Annuncio con id "+ id +" rimosso");
		}catch(Exception e) {
			System.out.println("Errore: "+e.getMessage());
		}
	}
	/**
     * Permette di cercare annunci in base a parole chiave inserite dall'utente.
     */
	private static void cercaPerParoleChiave() {
		System.out.print("Inserisci parole chiave da cercare (separate da virgola): ");
		Set<String> parole = new HashSet<>(Arrays.asList(Input.readString().split("\\s*,\\s*")));
		List <Annuncio> risultati= bacheca.cercaPerParoleChiave(parole);
		if(risultati.isEmpty())
			System.out.println("Nessun Annuncio trovato");
		else
		{
			System.out.println("Annunci trovati: ");
			risultati.forEach(System.out::println);
		}
	}
	/**
     * Visualizza tutti gli annunci attualmente presenti nella bacheca.
     */
	private static void visualizzAnnunci() {
		if (!bacheca.iterator().hasNext()) {
		    System.out.println("Nessun annuncio presente nella bacheca.");
		    return;
		}
		System.out.println("Annunci caricati:\n");
		for (Annuncio a: bacheca)
		{  
			System.out.println("ID: " + a.getId());
			System.out.println("Tipo: " + (a instanceof AnnuncioVendita ? "Vendita" : "Acquisto"));
			System.out.println(a+"\n");
		}
}
	/**
     * Salva la bacheca su file se l'utente alla fine del programma lo conferma.
     */
	private static void salvaBachecaSuRichiesta() {
		System.out.print("Vuoi salvare la bacheca su file? (s/n) ");
		String risposta=Input.readString().trim().toLowerCase();
		if(risposta.equals("s")) {
			System.out.print("Nome del file da salvare (es. bacheca.dat): ");
	        String file = Input.readString();
	        try {
	            bacheca.salvaBacheca(file);
	            System.out.println("Bacheca salvata con successo.");
	        } catch (IOException e) {
	            System.out.println("Errore durante il salvataggio: " + e.getMessage());
	        }
		}
	}
	
}