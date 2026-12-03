package com.nca.bff_agendador.infrastructure.client.config;

import com.nca.bff_agendador.infrastructure.exceptions.BusinessException;
import com.nca.bff_agendador.infrastructure.exceptions.ConflictException;
import com.nca.bff_agendador.infrastructure.exceptions.ResourceNotFoundException;
import com.nca.bff_agendador.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 409 -> throw new ConflictException("Email já cadastrado");
            case 404 -> throw new ResourceNotFoundException("Recurso não encontrado");
            case 401 -> throw new UnauthorizedException("Acesso não autorizado");
            default -> throw new BusinessException("Erro de Servidor");
        }
    }
}