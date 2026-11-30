package com.nca.bff_agendador.business;

import com.nca.bff_agendador.business.dto.request.notificacao.NotificacaoRequestDTO;
import com.nca.bff_agendador.infrastructure.client.EmailClient;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final EmailClient emailClient;

    public EmailService(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    public void enviarEmail(NotificacaoRequestDTO dto) {
        emailClient.enviarEmail(dto);
    }
}