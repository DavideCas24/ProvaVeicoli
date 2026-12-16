package it.officina.service;

import it.officina.persistence.entity.StatoLavorazione;
import it.officina.persistence.entity.Veicolo;
import it.officina.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class VeicoloService {

    private final VeicoloRepository veicoloRepository;

    public VeicoloService(VeicoloRepository veicoloRepository) {
        this.veicoloRepository = veicoloRepository;
    }

    public List<Veicolo> getAllVeicoli() {
        return veicoloRepository.findAllOrdered();
    }

    public Veicolo getById(int id) {
        return veicoloRepository.findByIdOptional(id)
                .orElseThrow(() -> new RuntimeException("Veicolo non trovato"));
    }

    public List<Veicolo> getByStato(StatoLavorazione stato) {
        return veicoloRepository.findByStato(stato);
    }

    public List<Veicolo> getByTarga(String targa) {
        return veicoloRepository.findByTarga(targa);
    }

    @Transactional
    public void addVeicolo(String targa, String tipo, String nome, String cognome, String telefono) {
        veicoloRepository.persist(new Veicolo(targa, tipo, nome, cognome, telefono));
    }

    @Transactional
    public void updateStato(int id, StatoLavorazione nuovoStato) {
        Veicolo veicolo = getById(id);
        veicolo.setStato(nuovoStato);

        if (nuovoStato == StatoLavorazione.IN_LAVORAZIONE && veicolo.getDataInizioLavorazione() == null) {
            veicolo.setDataInizioLavorazione(LocalDate.now());
        } else if (nuovoStato == StatoLavorazione.PRONTO && veicolo.getDataFineLavorazione() == null) {
            veicolo.setDataFineLavorazione(LocalDate.now());
        } else if (nuovoStato == StatoLavorazione.RITIRATO && veicolo.getDataRitiro() == null) {
            veicolo.setDataRitiro(LocalDate.now());
        }
    }

    @Transactional
    public void deleteVeicolo(int id) {
        Veicolo veicolo = getById(id);
        veicoloRepository.delete(veicolo);
    }

    public byte[] exportToExcel() {
        List<Veicolo> veicoli = getAllVeicoli();

        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Veicoli");

            Row header = sheet.createRow(0);
            String[] colonne = {"ID", "Targa", "Tipo", "Nome", "Cognome", "Telefono", "Stato", "Data Ingresso", "Inizio Lavorazione", "Fine Lavorazione", "Data Ritiro"};
            for (int i = 0; i < colonne.length; i++) {
                header.createCell(i).setCellValue(colonne[i]);
            }

            int rowIdx = 1;
            for (Veicolo v : veicoli) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(v.getId());
                row.createCell(1).setCellValue(v.getTarga());
                row.createCell(2).setCellValue(v.getTipo());
                row.createCell(3).setCellValue(v.getNome());
                row.createCell(4).setCellValue(v.getCognome());
                row.createCell(5).setCellValue(v.getTelefono());
                row.createCell(6).setCellValue(v.getStato().name());
                row.createCell(7).setCellValue(v.getDataIngresso() != null ? v.getDataIngresso().toString() : "");
                row.createCell(8).setCellValue(v.getDataInizioLavorazione() != null ? v.getDataInizioLavorazione().toString() : "");
                row.createCell(9).setCellValue(v.getDataFineLavorazione() != null ? v.getDataFineLavorazione().toString() : "");
                row.createCell(10).setCellValue(v.getDataRitiro() != null ? v.getDataRitiro().toString() : "");
            }

            for (int i = 0; i < colonne.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("Errore durante l'esportazione Excel", e);
        }
    }
}