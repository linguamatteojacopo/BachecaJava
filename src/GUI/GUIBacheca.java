package GUI;

import Dominio.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.List;

/**
 * GUIBacheca fornisce un'interfaccia grafica per la gestione di una {@link Bacheca} di annunci.
 * <p>
 * Funzionalità disponibili:
 * <ul>
 *     <li>Inserimento di annunci di vendita e acquisto</li>
 *     <li>Visualizzazione degli annunci attivi</li>
 *     <li>Rimozione di annunci da parte dell'utente</li>
 *     <li>Pulizia automatica degli annunci scaduti</li>
 *     <li>Ricerca di annunci per parole chiave</li>
 *     <li>Aggiunta di nuove parole chiave a un annuncio</li>
 *     <li>Caricamento e salvataggio della bacheca da/su file</li>
 * </ul>
 * 
 * <p>La GUI è costruita con {@link JFrame}, usando Swing.
 * 
 * @author [Francesca, Matteo]
 * @version 1.0
 */
public class GUIBacheca extends JFrame {

    private static final long serialVersionUID = 1L;
    private Bacheca bacheca;
    private Utente utenteAttivo;
    private JTextArea outputArea;

    /**
     * Costruttore principale della GUI. Inizializza la bacheca e avvia il login dell'utente.
     */
    public GUIBacheca() {
        this.bacheca = new Bacheca();
        loginUtente();
        initGUI();
    }

    /**
     * Metodo privato che richiede all'utente il nome e l'email per effettuare il login.
     */
    private void loginUtente() {
        String nome = JOptionPane.showInputDialog(this, "Inserisci il tuo nome:");
        String email = JOptionPane.showInputDialog(this, "Inserisci la tua email:");
        this.utenteAttivo = new Utente(nome, email);
    }

    /**
     * Inizializza l'interfaccia grafica, costruendo bottoni, layout e area di output.
     */
    private void initGUI() {
        setTitle("Bacheca Annunci");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Creazione dei bottoni e assegnazione degli event handler
        JButton inserisciAnnuncioBtn = new JButton("Inserisci Annuncio");
        inserisciAnnuncioBtn.addActionListener(this::inserisciAnnuncio);

        JButton visualizzaAnnunciBtn = new JButton("Visualizza Annunci");
        visualizzaAnnunciBtn.addActionListener(e -> visualizzaAnnunci());

        JButton rimuoviBtn = new JButton("Rimuovi Annuncio");
        rimuoviBtn.addActionListener(e -> rimuoviAnnuncio());

        JButton pulisciBtn = new JButton("Pulisci Scaduti");
        pulisciBtn.addActionListener(e -> {
            bacheca.pulisciBacheca();
            outputArea.setText("Annunci scaduti rimossi.\n");
        });

        JButton caricaButton = new JButton("Carica Bacheca");
        caricaButton.addActionListener(e -> caricaBacheca());

        JButton salvaBtn = new JButton("Salva Bacheca");
        salvaBtn.addActionListener(e -> {
            String path = JOptionPane.showInputDialog(this, "Nome file da salvare:");
            try {
                bacheca.salvaBacheca(path);
                outputArea.setText("Bacheca salvata in: " + path);
            } catch (IOException ex) {
                outputArea.setText("Errore nel salvataggio: " + ex.getMessage());
            }
        });

        JButton cercaBtn = new JButton("Cerca per Parole");
        cercaBtn.addActionListener(e -> cercaPerParoleChiave());

        JButton inserisciParolaBtn = new JButton("Aggiungi Parola Chiave");
        inserisciParolaBtn.addActionListener(e -> inserisciParolaChiave());

        // Pannello dei bottoni
        JPanel bottoniPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        bottoniPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottoniPanel.add(inserisciAnnuncioBtn);
        bottoniPanel.add(visualizzaAnnunciBtn);
        bottoniPanel.add(rimuoviBtn);
        bottoniPanel.add(pulisciBtn);
        bottoniPanel.add(caricaButton);
        bottoniPanel.add(salvaBtn);
        bottoniPanel.add(cercaBtn);
        bottoniPanel.add(inserisciParolaBtn);

        // Area di output
        outputArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(outputArea);
        outputArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 30));

        // Layout principale
        setLayout(new BorderLayout());
        add(bottoniPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }

    /**
     * Gestisce l'inserimento di un nuovo annuncio (vendita o acquisto).
     *
     * @param e evento generato dal bottone
     */
    private void inserisciAnnuncio(ActionEvent e) {
        String[] options = {"Vendita", "Acquisto"};
        String tipo = (String) JOptionPane.showInputDialog(this, "Tipo di annuncio:", "Tipo", JOptionPane.PLAIN_MESSAGE, null, options, "Vendita");
        String nome = JOptionPane.showInputDialog(this, "Nome articolo:");
        double prezzo = Double.parseDouble(JOptionPane.showInputDialog(this, "Prezzo articolo:"));
        Set<String> paroleChiave = new HashSet<>(Arrays.asList(JOptionPane.showInputDialog(this, "Parole chiave (separate da virgola):").split("\\s*,\\s*")));

        if ("Vendita".equalsIgnoreCase(tipo)) {
            LocalDate scadenza = LocalDate.parse(JOptionPane.showInputDialog(this, "Data di scadenza (YYYY-MM-DD):"));
            AnnuncioVendita a = new AnnuncioVendita(nome, prezzo, paroleChiave, scadenza, utenteAttivo);
            bacheca.inserisciAnnuncio(a);
            outputArea.setText("Annuncio di vendita inserito con ID: " + a.getId());
        } else {
            AnnuncioAcquisto a = new AnnuncioAcquisto(nome, prezzo, paroleChiave, utenteAttivo);
            List<Annuncio> risultati = bacheca.inserisciAnnuncioAcquisto(a);
            StringBuilder sb = new StringBuilder("Annuncio di acquisto inserito con ID: " + a.getId() + "\nRisultati compatibili:\n");
            risultati.forEach(r -> sb.append(r).append("\n"));
            outputArea.setText(sb.toString());
        }
    }

    /**
     * Visualizza tutti gli annunci attualmente presenti in bacheca.
     */
    private void visualizzaAnnunci() {
        StringBuilder sb = new StringBuilder();
        for (Annuncio a : bacheca) {
            sb.append(a).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    /**
     * Esegue una ricerca degli annunci per parole chiave.
     */
    private void cercaPerParoleChiave() {
        String input = JOptionPane.showInputDialog(this, "Inserisci parole chiave (separate da virgola):");
        Set<String> parole = new HashSet<>(Arrays.asList(input.split("\\s*,\\s*")));
        List<Annuncio> risultati = bacheca.cercaPerParoleChiave(parole);

        StringBuilder sb = new StringBuilder("Risultati:\n");
        for (Annuncio a : risultati) {
            sb.append(a).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    /**
     * Aggiunge una nuova parola chiave a un annuncio esistente.
     */
    private void inserisciParolaChiave() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "ID annuncio:"));
            String parola = JOptionPane.showInputDialog(this, "Parola chiave da inserire:");
            bacheca.inserisciParolaChiave(id, utenteAttivo, parola);
            outputArea.setText("Parola chiave inserita.");
        } catch (Exception ex) {
            outputArea.setText("Errore: " + ex.getMessage());
        }
    }

    /**
     * Carica una bacheca da file tramite un {@link JFileChooser}.
     */
    private void caricaBacheca() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                bacheca = Bacheca.caricaBacheca(file.getAbsolutePath());
                outputArea.setText("Bacheca caricata correttamente da:\n" + file.getAbsolutePath());
            } catch (IOException | ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "Errore durante il caricamento:\n" + ex.getMessage(),
                        "Errore", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Rimuove un annuncio specificato dall'utente (se autorizzato).
     */
    private void rimuoviAnnuncio() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Inserisci l'ID dell'annuncio da rimuovere:"));
            bacheca.rimuoviAnnuncio(id, utenteAttivo);
            outputArea.setText("Annuncio con ID " + id + " rimosso correttamente.");
        } catch (Exception ex) {
            outputArea.setText("Errore: " + ex.getMessage());
        }
    }

    /**
     * Metodo main. Avvia la GUI della bacheca.
     *
     * @param args argomenti da linea di comando (non usati)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GUIBacheca::new);
    }
}