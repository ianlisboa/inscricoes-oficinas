package br.edu.fametro.cadastro_inscricoes.exception;

public class InscricaoNaoEncontradaException extends RuntimeException {

    public InscricaoNaoEncontradaException(Long id) {
        super("Inscrição com id " + id + " não encontrada");
    }
}
