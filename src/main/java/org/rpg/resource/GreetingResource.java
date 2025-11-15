package org.rpg.resource;

import java.util.List;

import org.rpg.dto.AgendaDTO;
import org.rpg.dto.AgendaIdRequest;
import org.rpg.model.Agenda;
import org.rpg.model.Cabelereiro;
import org.rpg.service.AgendaService;
import org.rpg.service.CabelereiroService;

import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/resources")
public class GreetingResource {

    @Inject
    CabelereiroService cabelereiroService;

    @Inject
    AgendaService agendaService;

    @GET
    @Path("/cabelereiros/listar")
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<List<Cabelereiro>> listarCabelereiros() {
        return cabelereiroService.listarCabelereiros();
    }

    @POST
    @Path("/cabelereiros/incluir")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<Response> incluirCabelereiro(Cabelereiro cabelereiro) {
        return cabelereiroService.incluirCabelereiro(cabelereiro);
    }

    @GET
    @Path("/agendas/listar")
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarAgendas() {
        Uni<List<AgendaDTO>> agendaDTOs = agendaService.transformarAgendasParaDTOs();
        return Response.ok(agendaDTOs).build();
    }

    @POST
    @Path("/agendas/incluir")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<Response> incluirAgenda(Agenda agenda) {
        return agendaService.incluirAgenda(agenda);
    }

    @POST
    @Path("/agendas/excluir")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<Response> excluirAgenda(AgendaIdRequest agendaIdRequest) {
        return agendaService.excluirAgenda(agendaIdRequest.getId());
    }
}
