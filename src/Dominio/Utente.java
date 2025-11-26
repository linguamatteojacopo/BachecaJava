package Dominio;

import java.io.Serializable;

/**
 * La classe {@code Utente} rappresenta un utente del sistema.
 * 
 * <p>Per ogni utente viene memorizzato:
 * <ul>
 *   <li>un identificatore univoco ({@code id}) </li>
 *   <li>un nome</li>
 *   <li>un'email</li>
 * </ul>
 * 
 * <p>Due utenti sono considerati uguali se hanno la stessa email (case-insensitive).
 * 
 * <p>Questa classe è {@code Serializable}, perciò può essere salvata su file.
 * 
 * @author [Francesca Matteo]
 * @version 1.0
 */
public class Utente implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * contatore globale degli utenti presenti nel sistema
     */
    private static int contUtenti = 1; 
    /**
     * identificatore univoco per l' utente
     */
    private final int id;           
    /**
     * nome dell' utente
     */
    private final String nome;        
    /**
     * email dell' utente 
     */
    private final String email;      

    /**
     * Costruisce un nuovo {@code Utente} con il nome e l'email specificati.
     * 
     * @param nome  il nome dell'utente (non deve essere null né vuoto)
     * @param email l'email dell'utente (non deve essere null, non può essere vuota, deve contenere '@')
     * @throws IllegalArgumentException se il nome o l'email non sono validi
     */
    public Utente(String nome, String email) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome non può essere vuoto.");
        }
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Email non valida.");
        }
        this.id = contUtenti++;
        this.nome = nome;
        this.email = email.toLowerCase();
    }

    /**
     * Restituisce l'identificatore univoco dell'utente.
     * 
     * @return l'id dell'utente
     */
    public int getId() {
        return id;
    }

    /**
     * Restituisce il nome dell'utente.
     * 
     * @return il nome dell'utente
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce l'email dell'utente.
     * 
     * @return l'email dell'utente
     */
    public String getEmail() {
        return email;
    }

    /**
     * Restituisce una rappresentazione testuale dell'utente comprensiva di id, nome ed email.
     * 
     * @return una stringa che descrive l'utente
     */
    @Override
    public String toString() {
        return "Utente #" + id + ": " + nome + " (" + email + ")";
    }

    /**
     * Verifica se due utenti sono uguali (basato sull'email, case-insensitive).
     * All' interno del progetto viene utilizzato per verificare se l' utente possiede i permessi necessari per 
     * modificare l' annuncio.
     * @param o l'oggetto da confrontare
     * @return {@code true} se le email corrispondono (case-insensitive), {@code false} altrimenti
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Utente utente = (Utente) o;
        return email.equalsIgnoreCase(utente.email);
    }

    /**
     * Restituisce il codice hash dell'utente, basato sull'email in minuscolo.
     * 
     * @return il codice hash dell'utente
     */
    @Override
    public int hashCode() {
        return email.toLowerCase().hashCode();
    }
}