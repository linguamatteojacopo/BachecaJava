
# 📌 Bacheca di Annunci

![Java](https://img.shields.io/badge/Java-11+-red?logo=openjdk)
![Eclipse](https://img.shields.io/badge/IDE-Eclipse-purple?logo=eclipseide)
![License](https://img.shields.io/badge/License-MIT-green)

Sistema Java per la gestione di annunci di vendita e acquisto, sviluppato come progetto universitario per il corso di *Paradigmi di Programmazione*.

---

## 📖 Descrizione

**Bacheca di Annunci** è un’applicazione Java che permette agli utenti di creare, visualizzare, filtrare e gestire annunci di compravendita.
È stata progettata con un’architettura modulare basata su programmazione a oggetti e include:

* una **CLI** (interfaccia a riga di comando)
* una **GUI** semplice basata su Swing

> 🚀 Il progetto è stato interamente sviluppato con **Eclipse**.

---

## 🧱 Funzionalità principali

* ✔️ Creazione di annunci di vendita e acquisto
* ✔️ Filtri dinamici tramite l’interfaccia **Filtrable**
* ✔️ Modifica ed eliminazione annunci con controllo autorizzazioni
* ✔️ Persistenza dei dati su file `.dat`
* ✔️ Interfaccia CLI
* ✔️ Interfaccia grafica Swing
* ✔️ Test JUnit delle funzionalità principali

---

## 📂 Struttura del progetto

```
Progetto Paradigmi Formaggio Lingua/
│
├── src/
│   ├── cli/                # Interfaccia a riga di comando
│   ├── Dominio/            # Classi modello (Bacheca, Annuncio, Utente…)
│   ├── eccezioni/          # Eccezioni personalizzate
│   ├── GUI/                # GUI Swing
│   ├── jbook/              # Utility Input
│   └── test/               # Test JUnit
│
├── bin/                    # Classi compilate
├── doc/                    # Documentazione Javadoc
├── matteo.dat, matteo2.dat # File dati
└── Relazione Paradigmi Formaggio Lingua.pdf
```

---

## 🧩 Componenti principali

### **🔸 Dominio**

Contiene la logica dell’applicazione:

* `Bacheca` – gestione annunci e filtri
* `Annuncio`, `AnnuncioVendita`, `AnnuncioAcquisto`
* `Utente` – rappresentazione di un utente
* `Filtrable` – interfaccia che definisce criteri di ricerca

### **🔸 CLI**

Interfaccia testuale realizzata in `cli.BachecaCli`.

### **🔸 GUI**

Interfaccia grafica Swing (`GUI.GUIBacheca`), con funzioni essenziali per la consultazione della bacheca.

### **🔸 Eccezioni**

Eccezioni personalizzate per una gestione robusta degli errori.

### **🔸 Test**

Test JUnit per:

* aggiunta, rimozione, modifica annunci
* filtraggio
* autorizzazioni
* persistenza dati

---

## 📜 Documentazione

La documentazione Javadoc è disponibile nella cartella:

```
doc/index.html
```

---

## 🛠 Tecnologie utilizzate

* **Java 11+**
* **Eclipse IDE**
* **Java Swing**
* **JUnit**


