package com.WMDev.agendador_horarios.infrastructure.repository;

import com.WMDev.agendador_horarios.infrastructure.entity.Agendamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {


    @Query("""
        SELECT a FROM Agendamento a
        WHERE a.servico = :servico
        AND a.dataHoraAgendamento < :fim
        AND a.dataHoraFinalizacao > :inicio
    """)
    Agendamento verificarConflito(
            String servico,
            LocalDateTime inicio,
            LocalDateTime fim
    );
    @Transactional
    void deleteByDataHoraAgendamentoAndCliente(@RequestParam LocalDateTime dataHoraAgendamento,@RequestParam String cliente);

}