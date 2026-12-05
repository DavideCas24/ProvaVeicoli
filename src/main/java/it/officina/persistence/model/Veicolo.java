package it.officina.persistence.model;

import java.time.LocalDate;

public class Veicolo {
    private int id;
    private String targa;
    private String proprietario;
    private String stato;
    private LocalDate dataIngresso;
    private LocalDate dataInizioLavorazione;
    private LocalDate dataFineLavorazione;
    private LocalDate dataRitiro;

    public Veicolo() {
    }

    public Veicolo(int id, String targa, String proprietario, String stato,
                   LocalDate dataIngresso, LocalDate dataInizioLavorazione,
                   LocalDate dataFineLavorazione, LocalDate dataRitiro) {
        this.id = id;
        this.targa = targa;
        this.proprietario = proprietario;
        this.stato = stato;
        this.dataIngresso = dataIngresso;
        this.dataInizioLavorazione = dataInizioLavorazione;
        this.dataFineLavorazione = dataFineLavorazione;
        this.dataRitiro = dataRitiro;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public LocalDate getDataInizioLavorazione() {
        return dataInizioLavorazione;
    }

    public void setDataInizioLavorazione(LocalDate dataInizioLavorazione) {
        this.dataInizioLavorazione = dataInizioLavorazione;
    }

    public LocalDate getDataFineLavorazione() {
        return dataFineLavorazione;
    }

    public void setDataFineLavorazione(LocalDate dataFineLavorazione) {
        this.dataFineLavorazione = dataFineLavorazione;
    }

    public LocalDate getDataRitiro() {
        return dataRitiro;
    }

    public void setDataRitiro(LocalDate dataRitiro) {
        this.dataRitiro = dataRitiro;
    }
}