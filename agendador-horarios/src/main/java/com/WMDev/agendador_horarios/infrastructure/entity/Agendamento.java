package com.WMDev.agendador_horarios.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "agendamento")
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String servico;
    private String profissional;

    private LocalDateTime dataHoraAgendamento;
    private LocalDateTime dataHoraFinalizacao;

    private String cliente;

    @CreationTimestamp
    @Column(name ="data_insercao", updatable = false)
    private LocalDateTime dataInsercao;



}
