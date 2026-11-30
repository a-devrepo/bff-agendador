package com.nca.bff_agendador.infrastructure.client;

import com.nca.bff_agendador.business.dto.request.usuario.EnderecoRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.LoginDTO;
import com.nca.bff_agendador.business.dto.request.usuario.TelefoneRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.UsuarioRequestDTO;
import com.nca.bff_agendador.business.dto.response.usuario.EnderecoResponseDTO;
import com.nca.bff_agendador.business.dto.response.usuario.TelefoneResponseDTO;
import com.nca.bff_agendador.business.dto.response.usuario.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioResponseDTO buscarPorEmail(@RequestParam("email") String email,
                                      @RequestHeader("Authorization") String token);

    @PostMapping
    UsuarioResponseDTO salvar(@RequestBody UsuarioRequestDTO usuarioDTO);

    @PostMapping("/login")
    String login(@RequestBody LoginDTO loginDTO);

    @DeleteMapping("/{email}")
    void deletarPorEmail(@PathVariable String email,
                         @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioResponseDTO atualizar(@RequestBody UsuarioRequestDTO usuarioDTO,
                                 @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoResponseDTO atualizarEndereco(@RequestBody EnderecoRequestDTO enderecoDTO,
                                          @RequestParam("id") String id,
                                          @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneResponseDTO atualizarTelefone(@RequestBody TelefoneRequestDTO telefoneDTO,
                                          @RequestParam("id") String id,
                                          @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoResponseDTO cadastrarEndereco(@RequestBody EnderecoRequestDTO enderecoDTO
            , @RequestHeader("Authorization") String token);


    @PostMapping("/telefone")
    TelefoneResponseDTO cadastrarTelefone(@RequestBody TelefoneRequestDTO telefoneDTO
            , @RequestHeader("Authorization") String token);
}