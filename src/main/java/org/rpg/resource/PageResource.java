package org.rpg.resource;


import org.rpg.model.Cabelereiro;
import org.rpg.service.AgendaService;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class PageResource {

    @Inject
    Template index;

    @Inject
    Template cabelereiro;

    @Inject
    Template agenda;

    @Inject
    AgendaService agendaService;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Uni<TemplateInstance> get() {
        return Cabelereiro.listAll()
            .flatMap(cabelereiros ->
                agendaService.transformarAgendasParaDTOs()
                    .map(agendas ->
                        index.data("cabelereiros", cabelereiros).data("agendas", agendas)
                    )
            );
    }

    @GET
    @Path("/cabelereiro")
    @Produces(MediaType.TEXT_HTML)
    public Uni<TemplateInstance> getCabelereiroPage() {
        return Cabelereiro.listAll()
            .map(cabelereiros ->
                cabelereiro.data("cabelereiros", cabelereiros)
            );
    }

    @GET
    @Path("/agenda")
    @Produces(MediaType.TEXT_HTML)
    public Uni<TemplateInstance> getAgendaPage() {
        return Cabelereiro.listAll()
            .flatMap(cabelereiros ->
                agendaService.transformarAgendasParaDTOs()
                    .map(agendas ->
                        agenda.data("cabelereiros", cabelereiros).data("agendas", agendas)
                    )
            );
    }
}
