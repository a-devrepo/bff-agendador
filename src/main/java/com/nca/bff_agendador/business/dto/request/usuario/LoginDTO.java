package com.nca.bff_agendador.business.dto.request.usuario;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginDTO {

    private String email;
    private String senha;
}