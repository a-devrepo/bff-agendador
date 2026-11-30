package com.nca.bff_agendador.business;

import com.nca.bff_agendador.business.dto.request.tarefa.TarefaRequestDTO;
import com.nca.bff_agendador.business.dto.response.tarefa.TarefaResponseDTO;
import com.nca.bff_agendador.infrastructure.client.TarefaClient;
import com.nca.bff_agendador.infrastructure.enums.StatusNotificacao;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TarefaService {

    private final TarefaClient tarefaClient;

    public TarefaService(TarefaClient tarefaClient) {
        this.tarefaClient = tarefaClient;
    }

    public TarefaResponseDTO salvar(TarefaRequestDTO tarefaDTO, String token) {
        return tarefaClient.salvar(tarefaDTO, token);
    }

    public List<TarefaResponseDTO> buscarTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                                    LocalDateTime dataFinal, String token) {
        return tarefaClient.buscarTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefaResponseDTO> buscarTarefasAgendadasPorEmail(String token) {
        return tarefaClient.buscarTarefasPorEmail(token);
    }

    public void deletarPorId(String id, String token) {
        tarefaClient.deletarPorId(id, token);
    }

    public TarefaResponseDTO alterarStatus(StatusNotificacao statusNotificacao, String id, String token) {
        return tarefaClient.alterarStatusNotificacao(statusNotificacao, id, token);
    }

    public TarefaResponseDTO alterarTarefa(TarefaRequestDTO tarefaDTO, String id, String token) {
        return tarefaClient.alterarTarefa(tarefaDTO, id, token);
    }
}