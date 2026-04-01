package org.example;

public class ValidadorSenha {
    /**
     * Valida se a senha atende aos critérios de segurança.
     * @param senha A senha a ser validada.
     * @return true se a senha for válida, false caso contrário.
     */
    public boolean isValida(String senha){
        if(senha == null || senha.isEmpty()){
            return false;
        }
        if(senha.length() < 8){
            return false;
        }
        return true;
    }
}
