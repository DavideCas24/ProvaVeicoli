package it.officina.persistence.mapper;

import it.officina.persistence.model.Veicolo;
import jakarta.enterprise.context.ApplicationScoped;
import org.codejargon.fluentjdbc.api.query.Mapper;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

@ApplicationScoped
public class VeicoloMapper implements Mapper<Veicolo> {

    @Override
    public Veicolo map(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String targa = resultSet.getString("targa");
        String proprietario = resultSet.getString("proprietario");
        String stato = resultSet.getString("stato");
        LocalDate dataIngresso = resultSet.getDate("data_ingresso").toLocalDate();

        LocalDate dataInizioLavorazione = null;
        Date sqlInizio = resultSet.getDate("data_inizio_lavorazione");
        if (sqlInizio != null) { // SQL: Controllo null: sul DB queste date possono essere vuote
            dataInizioLavorazione = sqlInizio.toLocalDate();
        }

        LocalDate dataFineLavorazione = null;
        Date sqlFine = resultSet.getDate("data_fine_lavorazione");
        if (sqlFine != null) {
            dataFineLavorazione = sqlFine.toLocalDate();
        }

        LocalDate dataRitiro = null;
        Date sqlRitiro = resultSet.getDate("data_ritiro");
        if (sqlRitiro != null) {
            dataRitiro = sqlRitiro.toLocalDate();
        }

        return new Veicolo(id, targa, proprietario, stato, dataIngresso, dataInizioLavorazione, dataFineLavorazione, dataRitiro);
    }
}