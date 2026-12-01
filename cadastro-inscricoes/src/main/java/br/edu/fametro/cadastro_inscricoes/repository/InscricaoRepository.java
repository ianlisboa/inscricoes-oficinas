package br.edu.fametro.cadastro_inscricoes.repository;

import br.edu.fametro.cadastro_inscricoes.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
}
