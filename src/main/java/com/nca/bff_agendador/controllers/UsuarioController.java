package com.nca.bff_agendador.controllers;

import com.nca.bff_agendador.business.UsuarioService;
import com.nca.bff_agendador.business.dto.request.usuario.EnderecoRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.LoginDTO;
import com.nca.bff_agendador.business.dto.request.usuario.TelefoneRequestDTO;
import com.nca.bff_agendador.business.dto.request.usuario.UsuarioRequestDTO;
import com.nca.bff_agendador.business.dto.response.usuario.EnderecoResponseDTO;
import com.nca.bff_agendador.business.dto.response.usuario.TelefoneResponseDTO;
import com.nca.bff_agendador.business.dto.response.usuario.UsuarioResponseDTO;
import com.nca.bff_agendador.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Usuário", description = "API para gerenciamento de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @Operation(summary = "Salvar usuário", description = "Salva um novo usuário no sistema")
    @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
    @ApiResponse(responseCode = "409", description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao salvar usuário")
    public ResponseEntity<UsuarioResponseDTO> salvar(@RequestBody UsuarioRequestDTO usuarioDTO) {
        var usuarioSalvo = usuarioService.salvar(usuarioDTO);
        return ResponseEntity.ok(usuarioSalvo);
    }

    @PostMapping("/login")
    @Operation(summary = "Login usuário", description = "Realiza o login de um usuário no sistema")
    @ApiResponse(responseCode = "200", description = "Log in realizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao realizar login")
    @ApiResponse(responseCode = "401", description = "Credenciais Inválidas")
    public String login(@RequestBody LoginDTO loginDTO) {
        return usuarioService.login(loginDTO);
    }

    @GetMapping
    @Operation(summary = "Buscar usuário", description = "Busca um usuário no sistema pelo email")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao buscar usuário")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<UsuarioResponseDTO> buscarPorEmail(@RequestParam("email") String email,
                                                             @RequestHeader(name = "Authorization", required = false)
                                                             String token) {
        return ResponseEntity.ok(usuarioService.buscarPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deletar usuário", description = "Deleta um usuário no sistema pelo email")
    @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao deletar usuário")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<Void> deletarPorEmail(@PathVariable String email,
                                                @RequestHeader(name = "Authorization", required = false) String token) {
        usuarioService.deletarPorEmail(email, token);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    @Operation(summary = "Atualizar usuário", description = "Atualiza as informações de um usuário no sistema")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao atualizar usuário")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<UsuarioResponseDTO> atualizar(@RequestBody UsuarioRequestDTO usuarioDTO,
                                                        @RequestHeader(name = "Authorization", required = false)
                                                        String token) {
        var usuarioAtualizado = usuarioService.atualizar(token, usuarioDTO);
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @PutMapping("/endereco")
    @Operation(summary = "Atualizar endereço", description = "Atualiza as informações de um endereço de um usuário")
    @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Endereço não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao atualizar endereço")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<EnderecoResponseDTO> atualizarEndereco(@RequestBody EnderecoRequestDTO enderecoDTO,
                                                                 @RequestParam("id") String id,
                                                                 @RequestHeader(name = "Authorization",
                                                                         required = false) String token) {
        var enderecoAtualizado = usuarioService.atualizarEndereco(id, enderecoDTO, token);
        return ResponseEntity.ok(enderecoAtualizado);
    }

    @PutMapping("/telefone")
    @Operation(summary = "Atualizar telefone", description = "Atualiza as informações de um telefone de um usuário")
    @ApiResponse(responseCode = "200", description = "Telefone atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Telefone não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno ao atualizar telefone")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TelefoneResponseDTO> atualizarTelefone(@RequestBody TelefoneRequestDTO telefoneDTO,
                                                                 @RequestParam("id") String id,
                                                                 @RequestHeader(name = "Authorization", required = false) String token) {
        var telefoneAtualizado = usuarioService.atualizarTelefone(id, telefoneDTO, token);
        return ResponseEntity.ok(telefoneAtualizado);
    }

    @PostMapping("/endereco")
    @Operation(summary = "Cadastrar endereço", description = "Cadastra um novo endereço para um usuário")
    @ApiResponse(responseCode = "200", description = "Endereço cadastrado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<EnderecoResponseDTO> cadastrarEndereco(@RequestBody EnderecoRequestDTO enderecoDTO
            , @RequestHeader(name = "Authorization", required = false) String token) {
        var enderecoCadastrado = usuarioService.cadastrarEndereco(enderecoDTO, token);
        return ResponseEntity.ok(enderecoCadastrado);
    }

    @PostMapping("/telefone")
    @Operation(summary = "Cadastrar telefone", description = "Cadastra um novo telefone para um usuário")
    @ApiResponse(responseCode = "200", description = "Telefone cadastrado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TelefoneResponseDTO> cadastrarTelefone(@RequestBody TelefoneRequestDTO telefoneDTO
            , @RequestHeader(name = "Authorization", required = false) String token) {
        var telefoneCadastrado = usuarioService.cadastrarTelefone(telefoneDTO, token);
        return ResponseEntity.ok(telefoneCadastrado);
    }
}
