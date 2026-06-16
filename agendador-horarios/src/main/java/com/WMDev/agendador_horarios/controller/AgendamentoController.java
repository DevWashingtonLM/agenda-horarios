package com.WMDev.agendador_horarios.controller;

import com.WMDev.agendador_horarios.infrastructure.entity.Agendamento;
import com.WMDev.agendador_horarios.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RequestMapping("/agendamentos")
@RestController
@RequiredArgsConstructor
public class AgendamentoController {
    private final AgendamentoService agendamentoS;


    @PostMapping
    public Agendamento Agendar(@RequestBody Agendamento agendamento){
        return agendamentoS.save(agendamento);
    }


    @GetMapping
    public List<Agendamento> Listar(){
        return agendamentoS.listarAgendamentos();
    }

    @PutMapping("/{id}")
    public Agendamento Editar(@RequestBody Agendamento agendamento, @PathVariable Long id){
        return agendamentoS.alterarById(id , agendamento);
    }

    @DeleteMapping
    public void Excluir(@RequestParam LocalDateTime dataHoraAgendamento,@RequestParam String cliente){
        agendamentoS.deleteAgendamento(dataHoraAgendamento, cliente);
            }

}
