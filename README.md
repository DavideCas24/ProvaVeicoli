# Officina Rescaldina

Applicazione web per la gestione dei veicoli in officina, sviluppata con **Java**, **Quarkus** e **PostgreSQL**.

## Funzionalità
- Inserimento di nuovi veicoli con validazione dei campi (targa italiana, nome, cognome, telefono)
- Ricerca per targa e filtro per stato di lavorazione
- Aggiornamento dello stato (`IN_ATTESA`, `IN_LAVORAZIONE`, `PRONTO`, `RITIRATO`) con compilazione automatica delle date
- Eliminazione dei veicoli tramite finestra di conferma
- Esportazione dell'elenco in formato Excel

## Tecnologie utilizzate
- **Backend:** Java, Quarkus, Hibernate ORM, Hibernate Validator
- **Database:** PostgreSQL
- **Frontend:** Qute, HTML, CSS, JavaScript

## Struttura del progetto
- `entity`: modello `Veicolo` ed enum `StatoLavorazione`
- `repository`: accesso ai dati su PostgreSQL (`VeicoloRepository`)
- `service`: logica applicativa e gestione delle date (`VeicoloService`)
- `web`: gestione delle richieste HTTP e pagine (`VeicoloResource`)
- `resources`: template Qute (`veicoli.qute.html`), redirect iniziale (`index.html`) e stile (`style.css`)

## Endpoint principali
| Metodo | Percorso | Descrizione |
| :--- | :--- | :--- |
| `GET` | `/veicoli` | Mostra l'elenco dei veicoli (supporta i filtri per `targa` e `stato`) |
| `POST` | `/veicoli/add` | Inserisce un nuovo veicolo |
| `POST` | `/veicoli/stato/{id}` | Aggiorna lo stato di lavorazione del veicolo |
| `POST` | `/veicoli/delete/{id}` | Elimina il veicolo selezionato |
| `GET` | `/veicoli/export` | Esporta l'elenco dei veicoli in formato Excel |

## Avvio del progetto
1. Avvia il database PostgreSQL.
2. Lancia l'applicazione da terminale:
   ```bash
   .\mvnw.cmd quarkus:dev