package com.nca.bff_agendador.controllers;

import com.nca.bff_agendador.business.TarefaService;
import com.nca.bff_agendador.business.dto.request.tarefa.TarefaRequestDTO;
import com.nca.bff_agendador.business.dto.response.tarefa.TarefaResponseDTO;
import com.nca.bff_agendador.infrastructure.enums.StatusNotificacao;
import com.nca.bff_agendador.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@Tag(name = "Tarefa", description = "API para gerenciamento de tarefas")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
@RequestMapping("/tarefa")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    @Operation(summary = "Salvar tarefa", description = "Salva uma nova tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa salva com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno ao salvar tarefa")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TarefaResponseDTO> salvar(@RequestBody TarefaRequestDTO tarefaDTO,
                                                    @RequestHeader(name = "Authorization", required = false) String token) {
        var tarefaSalva = tarefaService.salvar(tarefaDTO, token);
        return ResponseEntity.ok(tarefaSalva);
    }

    @GetMapping("/eventos")
    @Operation(summary = "Buscar por período", description = "Busca tarefas dentro de um período específico")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno ao buscar tarefas")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<TarefaResponseDTO>> buscarTarefasAgendadasPorPeriodo(
            @RequestParam("dataInicial") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam("dataFinal") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader(name = "Authorization", required = false) String token) {
        var tarefas = tarefaService.buscarTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token);
        return ResponseEntity.ok(tarefas);
    }

    @GetMapping
    @Operation(summary = "Buscar por email", description = "Busca tarefas pelo email do usuário")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno ao buscar tarefas")
    @ApiResponse(responseCode = "404", description = "Email não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<TarefaResponseDTO>> buscarTarefasPorEmail(@RequestHeader(name = "Authorization",
            required = false) String token) {
        var tarefas = tarefaService.buscarTarefasAgendadasPorEmail(token);
        return ResponseEntity.ok(tarefas);
    }

    @DeleteMapping
    @Operation(summary = "Deletar tarefa", description = "Deleta uma tarefa pelo ID")
    @ApiResponse(responseCode = "204", description = "Tarefa deletada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno ao deletar tarefa")
    @ApiResponse(responseCode = "404", description = "Tarefa id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<Void> deletarPorId(@RequestParam("id") String id,
                                             @RequestHeader(name = "Authorization", required = false) String token) {
        tarefaService.deletarPorId(id, token);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping
    @Operation(summary = "Alterar status de notificação", description = "Altera o status de notificação da tarefa")
    @ApiResponse(responseCode = "200", description = "Status de notificação alterado com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno ao alterar status de notificação")
    @ApiResponse(responseCode = "404", description = "Tarefa id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TarefaResponseDTO> alterarStatusNotificacao(@RequestParam("status") StatusNotificacao status,
                                                                      @RequestParam("id") String id,
                                                                      @RequestHeader(name = "Authorization", required = false) String token) {
        var tarefaAtualizada = tarefaService.alterarStatus(status, id, token);
        return ResponseEntity.ok(tarefaAtualizada);
    }

    @PutMapping
    @Operation(summary = "Alterar tarefa", description = "Altera os dados de uma tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa alterada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno ao alterar tarefa")
    @ApiResponse(responseCode = "404", description = "Tarefa id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TarefaResponseDTO> alterarTarefa(@RequestBody TarefaRequestDTO tarefaDTO,
                                                           @RequestParam("id") String id,
                                                           @RequestHeader(name = "Authorization", required = false) String token) {
        var tarefaAtualizada = tarefaService.alterarTarefa(tarefaDTO, id, token);
        return ResponseEntity.ok(tarefaAtualizada);
    }
}