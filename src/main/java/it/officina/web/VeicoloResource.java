package it.officina.web;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import it.officina.persistence.entity.StatoLavorazione;
import it.officina.persistence.entity.Veicolo;
import it.officina.service.VeicoloService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

@Path("/veicoli")
public class VeicoloResource {

    private final VeicoloService veicoloService;
    private final Template veicoli;

    public VeicoloResource(VeicoloService veicoloService, Template veicoli) {
        this.veicoloService = veicoloService;
        this.veicoli = veicoli;
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance list(@QueryParam("stato") String stato,
                                 @QueryParam("targa") String targa) {
        List<Veicolo> lista;

        if (targa != null && !targa.isBlank()) {
            lista = veicoloService.getByTarga(targa);
        } else if (stato != null && !stato.isBlank()) {
            lista = veicoloService.getByStato(StatoLavorazione.valueOf(stato));
        } else {
            lista = veicoloService.getAllVeicoli();
        }

        return veicoli
                .data("veicoli", lista)
                .data("statoSelezionato", stato)
                .data("targaCercata", targa);
    }

    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response add(@FormParam("targa") String targa,
                        @FormParam("tipo") String tipo,
                        @FormParam("nome") String nome,
                        @FormParam("cognome") String cognome,
                        @FormParam("telefono") String telefono) {
        veicoloService.addVeicolo(targa, tipo, nome, cognome, telefono);
        return Response.seeOther(URI.create("/veicoli")).build();
    }

    @POST
    @Path("/stato/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response updateStato(@PathParam("id") int id,
                                @FormParam("stato") String stato) {
        veicoloService.updateStato(id, StatoLavorazione.valueOf(stato));
        return Response.seeOther(URI.create("/veicoli")).build();
    }

    @POST
    @Path("/delete/{id}")
    public Response delete(@PathParam("id") int id) {
        veicoloService.deleteVeicolo(id);
        return Response.seeOther(URI.create("/veicoli")).build();
    }

    @GET
    @Path("/export")
    @Produces("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
    public Response exportExcel() {
        byte[] file = veicoloService.exportToExcel();
        return Response.ok(file)
                .header("Content-Disposition", "attachment; filename=\"veicoli.xlsx\"")
                .build();
    }
}