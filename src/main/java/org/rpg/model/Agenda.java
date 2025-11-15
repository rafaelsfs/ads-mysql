package org.rpg.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "agenda")
@Getter
@Setter
@Builder
@NoArgsConstructor 
@AllArgsConstructor
public class Agenda extends PanacheEntity {

    @Column(name = "data_agenda", nullable = false)
    private LocalDateTime dataAgenda;

    @ManyToOne
    @JoinColumn(name = "id_cabelereiro", nullable = false, foreignKey = @ForeignKey(name = "agenda_ibfk_1"))
    private Cabelereiro cabelereiro;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private boolean pago;
}
