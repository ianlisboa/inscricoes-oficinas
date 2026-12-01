package br.edu.fametro.cadastro_inscricoes.service;

import br.edu.fametro.cadastro_inscricoes.exception.InscricaoNaoEncontradaException;
import br.edu.fametro.cadastro_inscricoes.model.Inscricao;
import br.edu.fametro.cadastro_inscricoes.recorde.InscricaoRequest;
import br.edu.fametro.cadastro_inscricoes.recorde.InscricaoResponse;
import br.edu.fametro.cadastro_inscricoes.repository.InscricaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InscricaoService {

    private final InscricaoRepository repository;

    public InscricaoResponse cadastrar(InscricaoRequest recorde) {
        Inscricao inscricao = new Inscricao();
        copiarDados(recorde, inscricao);
        return new InscricaoResponse(repository.save(inscricao));
    }

    public List<InscricaoResponse> listar() {
        return repository.findAll().stream().map(InscricaoResponse::new).toList();
    }

    public InscricaoResponse buscarPorId(Long id) {
        return new InscricaoResponse(buscarEntidade(id));
    }

    public InscricaoResponse atualizar(Long id, InscricaoRequest recorde) {
        Inscricao inscricao = buscarEntidade(id);
        copiarDados(recorde, inscricao);
        return new InscricaoResponse(repository.save(inscricao));
    }

    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private Inscricao buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new InscricaoNaoEncontradaException(id));
    }

    private void copiarDados(InscricaoRequest recorde, Inscricao inscricao) {
        inscricao.setNomeParticipante(recorde.nomeParticipante());
        inscricao.setEmail(recorde.email());
        inscricao.setTituloOficina(recorde.tituloOficina());
        inscricao.setDataInscricao(recorde.dataInscricao());
    }
}
