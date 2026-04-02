package org.example;

public class CadastroUsuarioService {

    private final UsuarioRepository repository;
    private final ServicoCriptografia criptografia;

    public CadastroUsuarioService(UsuarioRepository repo, ServicoCriptografia cripto) {
        this.repository = repo;
        this.criptografia = cripto;
    }

    public void cadastrarNovoUsuario(String nome, String email) {
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(nome);
        novoUsuario.setEmail(email);

        // Regra de negócio: senha padrão é "mudar123"
        String senhaPadrao = "mudar123";
        String senhaSegura = criptografia.criptografar(senhaPadrao);

        novoUsuario.setSenhaCriptografada(senhaSegura);

        // O objeto criado aqui dentro é enviado para a dependência
        repository.salvar(novoUsuario);
    }
}
