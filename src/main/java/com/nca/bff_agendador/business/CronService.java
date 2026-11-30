package com.nca.bff_agendador.business;

import com.nca.bff_agendador.business.dto.request.notificacao.NotificacaoRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.LoginDTO;
import com.nca.bff_agendador.business.dto.response.tarefa.TarefaResponseDTO;
import com.nca.bff_agendador.infrastructure.enums.StatusNotificacao;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CronService {

    private final TarefaService tarefaService;
    private final EmailService emailService;
    private final UsuarioService usuarioService;

    @Value("${usuario.email}")
    private String usuarioEmail;

    @Value("${usuario.senha}")
    private String usuarioSenha;

    public CronService(TarefaService tarefaService, EmailService emailService, UsuarioService usuarioService) {
        this.tarefaService = tarefaService;
        this.emailService = emailService;
        this.usuarioService = usuarioService;
    }

    @Scheduled(cron = "${cron.horario}")
    public void buscaTarefasProximaHora() {
        log.info("Buscando tarefas");
        var token = login(getLoginDTO());
        var horaFutura = LocalDateTime.now().plusHours(1);
        var horaFuturaMaisCincoMinutos = LocalDateTime.now().plusHours(1).plusMinutes(5);

        log.info("data inicial: {}, data final: {}", horaFutura, horaFuturaMaisCincoMinutos);
        var listaTarefas = tarefaService.buscarTarefasAgendadasPorPeriodo(horaFutura,
                horaFuturaMaisCincoMinutos, token);

        if(listaTarefas != null && listaTarefas.size() > 0) {

            log.info("Tarefas encontradas: {}", listaTarefas.size());
            var notificacoes = this.converterParaLista(listaTarefas);

            notificacoes.forEach(notificacao -> {
                emailService.enviarEmail(notificacao);
                log.info("Email enviado para: {}", notificacao.getEmailUsuario());
                tarefaService.alterarStatus(StatusNotificacao.NOTIFICADO, notificacao.getId(), token);
            });
        }
        log.info("Notificação de tarefas finalizada");
    }

    public String login(LoginDTO loginDTO) {
        return usuarioService.login(loginDTO);
    }

    public LoginDTO getLoginDTO() {
        return LoginDTO.builder()
                .email(usuarioEmail)
                .senha(usuarioSenha)
                .build();
    }

    private List<NotificacaoRequestDTO> converterParaLista(List<TarefaResponseDTO> listaTarefas) {
        var listaNotificacoes = new ArrayList<NotificacaoRequestDTO>();
        for (TarefaResponseDTO tarefa : listaTarefas) {
            var notificacao = NotificacaoRequestDTO.builder()
                    .id(tarefa.getId())
                    .nomeTarefa(tarefa.getNomeTarefa())
                    .dataCriacao(tarefa.getDataCriacao())
                    .dataEvento(tarefa.getDataEvento())
                    .emailUsuario(tarefa.getEmailUsuario())
                    .descricao(tarefa.getDescricao())
                    .status(tarefa.getStatus())
                    .dataAlteracao(tarefa.getDataAlteracao())
                    .build();
            listaNotificacoes.add(notificacao);
        }
        return listaNotificacoes;
    }
}
