package br.edu.fametro.cadastro_inscricoes.controller;

import br.edu.fametro.cadastro_inscricoes.recorde.InscricaoRequest;
import br.edu.fametro.cadastro_inscricoes.recorde.InscricaoResponse;
import br.edu.fametro.cadastro_inscricoes.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inscricoes")
@RequiredArgsConstructor
public class InscricaoController {

    private final InscricaoService service;



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InscricaoResponse cadastrar(@Valid @RequestBody InscricaoRequest request) {
        return service.cadastrar(request);
    }

    @GetMapping
    public List<InscricaoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public InscricaoResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public InscricaoResponse atualizar(@PathVariable Long id, @Valid @RequestBody InscricaoRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}