package org.rpg.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "cabelereiro")
@Getter
@Setter
@Builder
@NoArgsConstructor 
@AllArgsConstructor
public class Cabelereiro extends PanacheEntity {

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private String telefone;

    @Column(nullable = false)
    private int idade;

}