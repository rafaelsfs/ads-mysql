package org.rpg.service;

import java.util.List;

import org.rpg.dto.AgendaDTO;
import org.rpg.model.Agenda;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class AgendaService {

    public Uni<List<AgendaDTO>> transformarAgendasParaDTOs() {
        return Agenda.listAll()
                .map(list -> ((List<?>) list).stream()
                        .map(obj -> (Agenda) obj)
                        .map(agenda -> AgendaDTO.builder()
                                .id(agenda.id)
                                .dataAgenda(agenda.getDataAgenda())
                                .cabelereiroNome(
                                        agenda.getCabelereiro() != null ? agenda.getCabelereiro().getNome() : null)
                                .valor(agenda.getValor())
                                .pago(agenda.isPago() ? "Sim" : "Não")
                                .build())
                        .toList());
    }

    public Uni<Response> incluirAgenda(Agenda agenda) {
        return existeAgendaNoHorario(agenda)
                .flatMap(existe -> {
                    if (existe) {
                        return Uni.createFrom().item(
                                Response.status(Response.Status.CONFLICT)
                                        .entity("Já existe uma agenda para este cabeleireiro neste horário.").build());
                    }
                    return agenda.persistAndFlush()
                            .replaceWith(Response.status(Response.Status.CREATED).entity(agenda).build());
                });
    }

    private Uni<Boolean> existeAgendaNoHorario(Agenda agenda) {
        return Agenda.find("cabelereiro = ?1 and dataAgenda = ?2", agenda.getCabelereiro(), agenda.getDataAgenda())
                .firstResult()
                .map(result -> result != null);
    }

    public Uni<Response> excluirAgenda(Long id) {
    return Agenda.findById(id)
        .flatMap(agenda -> {
            if (agenda == null) {
                return Uni.createFrom().item(
                    Response.status(Response.Status.NOT_FOUND).entity("Agenda não encontrada").build());
            }
            return Panache.withTransaction(() -> agenda.delete())
                .replaceWith(Response.status(Response.Status.NO_CONTENT).build());
        });
}
}