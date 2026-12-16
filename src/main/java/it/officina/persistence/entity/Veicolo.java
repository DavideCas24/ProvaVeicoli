package it.officina.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

@Entity
@Table(name = "veicolo")
public class Veicolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(name = "targa", nullable = false)
    private String targa;

    @NotBlank
    @Column(name = "proprietario", nullable = false)
    private String proprietario;

    @Enumerated(EnumType.STRING)
    @Column(name = "stato", nullable = false)
    private StatoLavorazione stato;

    @Column(name = "data_ingresso", nullable = false)
    private LocalDate dataIngresso;

    @Column(name = "data_inizio_lavorazione")
    private LocalDate dataInizioLavorazione;

    @Column(name = "data_fine_lavorazione")
    private LocalDate dataFineLavorazione;

    @Column(name = "data_ritiro")
    private LocalDate dataRitiro;

    public Veicolo() {
    }

    public Veicolo(String targa, String proprietario) {
        this.targa = targa;
        this.proprietario = proprietario;
        this.stato = StatoLavorazione.IN_ATTESA;
        this.dataIngresso = LocalDate.now();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public StatoLavorazione getStato() {
        return stato;
    }

    public void setStato(StatoLavorazione stato) {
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