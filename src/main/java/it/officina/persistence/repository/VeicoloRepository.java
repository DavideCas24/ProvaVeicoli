package it.officina.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import it.officina.persistence.entity.StatoLavorazione;
import it.officina.persistence.entity.Veicolo;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class VeicoloRepository implements PanacheRepositoryBase<Veicolo, Integer> {

    public List<Veicolo> findAllOrdered() {
        return listAll(Sort.descending("id"));
    }

    public List<Veicolo> findByStato(StatoLavorazione stato) {
        return list("stato", Sort.descending("id"), stato);
    }

    public List<Veicolo> findByTarga(String targa) {
        return list("lower(targa) like lower(?1)", Sort.descending("id"), "%" + targa + "%");
    }
}