package org.rpg.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AgendaDTO {
    private Long id;
    private LocalDateTime dataAgenda;
    private String cabelereiroNome;
    private String cabelereiroTelefone;
    private BigDecimal valor;
    private String pago;
}

