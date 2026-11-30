package com.nca.bff_agendador.business;

import com.nca.bff_agendador.business.dto.request.usuario.EnderecoRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.LoginDTO;
import com.nca.bff_agendador.business.dto.request.usuario.TelefoneRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.UsuarioRequestDTO;
import com.nca.bff_agendador.business.dto.response.usuario.EnderecoResponseDTO;
import com.nca.bff_agendador.business.dto.response.usuario.TelefoneResponseDTO;
import com.nca.bff_agendador.business.dto.response.usuario.UsuarioResponseDTO;
import com.nca.bff_agendador.infrastructure.client.UsuarioClient;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioService(UsuarioClient usuarioClient) {
        this.usuarioClient = usuarioClient;
    }

    public UsuarioResponseDTO salvar(UsuarioRequestDTO usuarioDTO) {
        return usuarioClient.salvar(usuarioDTO);
    }

    public String login(LoginDTO loginDTO) {
        return usuarioClient.login(loginDTO);
    }

    public void deletarPorEmail(String email, String token) {
        usuarioClient.deletarPorEmail(email, token);
    }

    public UsuarioResponseDTO atualizar(String token, UsuarioRequestDTO usuarioDTO) {
        return usuarioClient.atualizar(usuarioDTO, token);
    }

    public EnderecoResponseDTO atualizarEndereco(String id, EnderecoRequestDTO enderecoDTO, String token) {
        return usuarioClient.atualizarEndereco(enderecoDTO, id, token);
    }

    public TelefoneResponseDTO atualizarTelefone(String id, TelefoneRequestDTO telefoneDTO, String token) {
        return usuarioClient.atualizarTelefone(telefoneDTO, id, token);
    }

    public UsuarioResponseDTO buscarPorEmail(String email,String token) {
        return usuarioClient.buscarPorEmail(email, token);
    }

    public EnderecoResponseDTO cadastrarEndereco(EnderecoRequestDTO enderecoDTO, String token) {
        return usuarioClient.cadastrarEndereco(enderecoDTO, token);
    }

    public TelefoneResponseDTO cadastrarTelefone(TelefoneRequestDTO telefoneDTO, String token) {
        return usuarioClient.cadastrarTelefone(telefoneDTO, token);
    }
}