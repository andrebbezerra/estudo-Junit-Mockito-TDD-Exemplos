package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CadastroUsuarioServiceTest {

    @Mock
    private UsuarioRepository repositoryMock;

    @Mock
    private ServicoCriptografia criptografiaMock;

    @InjectMocks
    private CadastroUsuarioService service;

    // Criamos um capturador para objetos do tipo Usuario
    @Captor
    private ArgumentCaptor<Usuario> usuarioCaptor;

    @Test
    @DisplayName("Deve criptografar a senha padrão antes de salvar o usuário")
    void deveCriptografarSenhaAntesDeSalvar() {
        // ARRANGE
        String hashEsperado = "hash-seguro-123";
        when(criptografiaMock.criptografar("mudar123")).thenReturn(hashEsperado);

        // ACT
        service.cadastrarNovoUsuario("João Silva", "joao@email.com");

        // ASSERT
        // Capturamos o objeto que foi passado para o método salvar()
        verify(repositoryMock).salvar(usuarioCaptor.capture());

        // Recuperamos o objeto capturado
        Usuario usuarioSalvo = usuarioCaptor.getValue();

        // Verificamos se a regra de negócio foi aplicada no objeto
        assertEquals("João Silva", usuarioSalvo.getNome());
        assertEquals("joao@email.com", usuarioSalvo.getEmail());
        assertEquals(hashEsperado, usuarioSalvo.getSenhaCriptografada());
    }

}