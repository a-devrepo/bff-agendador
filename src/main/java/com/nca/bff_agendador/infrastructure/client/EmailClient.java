package com.nca.bff_agendador.infrastructure.client;

import com.nca.bff_agendador.business.dto.request.notificacao.NotificacaoRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    @PostMapping
    public ResponseEntity<Void> enviarEmail(@RequestBody NotificacaoRequestDTO tarefaDTO);
}