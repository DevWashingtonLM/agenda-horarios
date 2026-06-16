package com.WMDev.agendador_horarios.service;

import com.WMDev.agendador_horarios.infrastructure.entity.Agendamento;
import com.WMDev.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoR;




    public Agendamento save(Agendamento agendamento) {
        validarHorario(agendamento);


        LocalDateTime horaInicio = agendamento.getDataHoraAgendamento();
        LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusHours(1);

        Agendamento agendados = agendamentoR.verificarConflito(
                agendamento.getServico(),
                horaInicio,
                horaFim
        );

        if(Objects.nonNull(agendados)) {
            throw new RuntimeException("Horario já utilizado");
        }
        agendamento.setDataHoraFinalizacao(horaFim);
        agendamento.setDataInsercao(LocalDateTime.now());


        return agendamentoR.save(agendamento);
    }

    public void validarHorario(@NonNull Agendamento agendamento) {
        LocalDateTime  dataHoraAgendamento = agendamento.getDataHoraAgendamento();

        if(dataHoraAgendamento == null){
            throw new RuntimeException("A data e hora do agendamento é obrigatorio");
        }


        if(dataHoraAgendamento.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Horario invalido");
        }
        int hora = dataHoraAgendamento.getHour();
        if(hora <= 8 || hora >= 18){
            throw new RuntimeException("Horario de funcionamento 08:00 as 18:00");
        }
    }

    public void deleteAgendamento (LocalDateTime dataHoraAgendamento, String cliente) {

        agendamentoR.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);
    }




    public Agendamento alterarById(Long id, Agendamento agendamento) {
        validarHorario(agendamento);
        Agendamento agendamentos = agendamentoR.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));

        LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusHours(1);

        //Controlado pelo Cliente
        agendamentos.setDataHoraFinalizacao(horaFim);
        agendamentos.setDataHoraAgendamento(agendamento.getDataHoraAgendamento());
        agendamentos.setProfissional(agendamento.getProfissional());
        agendamentos.setServico(agendamento.getServico());
        agendamentos.setCliente(agendamento.getCliente());


        //Controlado pelo Sistema.
        agendamentos.setDataInsercao(LocalDateTime.now());


        return agendamentoR.save(agendamentos);



    }
    public List<Agendamento> listarAgendamentos() {
       return agendamentoR.findAll();
    }
}
