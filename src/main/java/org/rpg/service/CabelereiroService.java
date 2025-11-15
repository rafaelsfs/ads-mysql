package org.rpg.service;

import java.util.List;

import org.rpg.model.Cabelereiro;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class CabelereiroService {

    public Uni<List<Cabelereiro>> listarCabelereiros() {
        return Cabelereiro.listAll();
    }

    public Uni<Response> incluirCabelereiro(Cabelereiro cabelereiro) {
        // Verifica se o nome já existe
        return nomeJaExiste(cabelereiro.getNome())
                .flatMap(existe -> {
                    if (existe) {
                        return Uni.createFrom().item(
                                Response.status(Response.Status.CONFLICT)
                                        .entity("Cabeleireiro com este nome já existe.").build());
                    }
                    return cabelereiro.persistAndFlush()
                            .onFailure().invoke(Throwable::printStackTrace)
                            .replaceWith(Response.status(Response.Status.CREATED).entity(cabelereiro).build());
                });
    }

    // Método que verifica se o nome já existe na tabela
    private Uni<Boolean> nomeJaExiste(String nome) {
        return Cabelereiro.find("nome", nome).firstResult()
                .map(result -> result != null);
    }
}
