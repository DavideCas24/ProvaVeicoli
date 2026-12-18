package it.officina.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "veicolo")
public class Veicolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min = 7, max = 7)
    @Pattern(regexp = "^[A-Za-z]{2}[0-9]{3}[A-Za-z]{2}$")
    @Column(name = "targa", nullable = false, length = 7)
    private String targa;

    @NotBlank
    @Column(name = "tipo", nullable = false)
    private String tipo;

    @NotBlank
    @Size(max = 20)
    @Pattern(regexp = "^[A-Za-zÀ-ÿ'\\s]+$")
    @Column(name = "nome", nullable = false, length = 20)
    private String nome;

    @NotBlank
    @Size(max = 20)
    @Pattern(regexp = "^[A-Za-zÀ-ÿ'\\s]+$")
    @Column(name = "cognome", nullable = false, length = 20)
    private String cognome;

    @NotBlank
    @Size(min = 10, max = 10)
    @Pattern(regexp = "^[0-9]+$")
    @Column(name = "telefono", nullable = false, length = 10)
    private String telefono;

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

    public Veicolo(String targa, String tipo, String nome, String cognome, String telefono) {
        this.targa = targa;
        this.targa = targa;
        this.tipo = tipo;
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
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