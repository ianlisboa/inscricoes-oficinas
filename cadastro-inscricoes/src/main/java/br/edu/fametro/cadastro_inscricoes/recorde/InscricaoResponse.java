package br.edu.fametro.cadastro_inscricoes.recorde;

import br.edu.fametro.cadastro_inscricoes.model.Inscricao;

import java.time.LocalDate;

public record InscricaoResponse(
        Long id,
        String nomeParticipante,
        String email,
        String tituloOficina,
        LocalDate dataInscricao
) {
    public InscricaoResponse(Inscricao i) {
        this(i.getId(), i.getNomeParticipante(), i.getEmail(), i.getTituloOficina(), i.getDataInscricao());
    }
}
