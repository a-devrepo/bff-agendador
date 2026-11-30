package com.nca.bff_agendador.infrastructure.client;

import com.nca.bff_agendador.business.dto.request.tarefa.TarefaRequestDTO;
import com.nca.bff_agendador.business.dto.response.tarefa.TarefaResponseDTO;
import com.nca.bff_agendador.infrastructure.enums.StatusNotificacao;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefa", url = "${agendador-tarefa.url}")
public interface TarefaClient {


    @PostMapping
    TarefaResponseDTO salvar(@RequestBody TarefaRequestDTO tarefaDTO, @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefaResponseDTO> buscarTarefasAgendadasPorPeriodo(
            @RequestParam("dataInicial") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam("dataFinal") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefaResponseDTO> buscarTarefasPorEmail(@RequestHeader("Authorization") String token);

    @DeleteMapping
    void deletarPorId(@RequestParam("id") String id, @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefaResponseDTO alterarStatusNotificacao(@RequestParam("status") StatusNotificacao status,
                                               @RequestParam("id") String id, @RequestHeader("Authorization") String token);

    @PutMapping
    TarefaResponseDTO alterarTarefa(@RequestBody TarefaRequestDTO tarefaDTO,
                                    @RequestParam("id") String id, @RequestHeader("Authorization") String token);
}