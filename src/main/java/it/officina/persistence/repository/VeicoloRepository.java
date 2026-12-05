package it.officina.persistence.repository;

import it.officina.persistence.mapper.VeicoloMapper;
import it.officina.persistence.model.Veicolo;
import jakarta.enterprise.context.ApplicationScoped;
import org.codejargon.fluentjdbc.api.FluentJdbc;
import org.codejargon.fluentjdbc.api.query.Query;
import org.codejargon.fluentjdbc.api.query.SelectQuery;
import org.codejargon.fluentjdbc.api.query.UpdateQuery;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VeicoloRepository {
    private final FluentJdbc client;
    private final VeicoloMapper mapper;

    public VeicoloRepository(FluentJdbc client, VeicoloMapper mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    public List<Veicolo> findAll() {
        Query query = client.query();
        SelectQuery select = query.select(
                "select id, targa, proprietario, stato, data_ingresso, data_inizio_lavorazione, data_fine_lavorazione, data_ritiro " +
                        "from veicolo order by id desc");
        return select.listResult(mapper);
    }

    public Optional<Veicolo> findById(int id) {
        Query query = client.query();
        SelectQuery select = query.select(
                "select id, targa, proprietario, stato, data_ingresso, data_inizio_lavorazione, data_fine_lavorazione, data_ritiro " +
                        "from veicolo where id = ?");
        List<Veicolo> results = select.params(id).listResult(mapper);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.getFirst());
    }

    public List<Veicolo> findByStato(String stato) {
        Query query = client.query();
        SelectQuery select = query.select(
                "select id, targa, proprietario, stato, data_ingresso, data_inizio_lavorazione, data_fine_lavorazione, data_ritiro " +
                        "from veicolo where stato = ? order by id desc");
        return select.params(stato).listResult(mapper);
    }

    public List<Veicolo> findByTarga(String targa) {
        Query query = client.query();
        SelectQuery select = query.select(
                "select id, targa, proprietario, stato, data_ingresso, data_inizio_lavorazione, data_fine_lavorazione, data_ritiro " +
                        "from veicolo where targa ilike ? order by id desc");
        return select.params("%" + targa.trim() + "%").listResult(mapper);
    }

    public void insert(String targa, String proprietario) {
        Query query = client.query();
        UpdateQuery insert = query.update(
                "insert into veicolo (targa, proprietario, stato, data_ingresso) values (?, ?, ?, ?)");
        insert.params(targa, proprietario, "IN_ATTESA", LocalDate.now()).run();
    }

    public void updateStato(int id, String stato, LocalDate dataInizio, LocalDate dataFine, LocalDate dataRitiro) {
        Query query = client.query();
        UpdateQuery update = query.update(
                "update veicolo set stato = ?, data_inizio_lavorazione = ?, data_fine_lavorazione = ?, data_ritiro = ? where id = ?");
        update.params(stato, dataInizio, dataFine, dataRitiro, id).run();
    }

    public void delete(int id) {
        Query query = client.query();
        query.update("delete from veicolo where id = ?").params(id).run();
    }
}