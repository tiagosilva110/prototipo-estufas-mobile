package io.github.tiagosilva110.ctc_estufas_api.controller;


import io.github.tiagosilva110.ctc_estufas_api.controller.dto.AvaliacaoDescarteGemasDTO;
import io.github.tiagosilva110.ctc_estufas_api.model.AvaliacaoDescarteGemas;
import io.github.tiagosilva110.ctc_estufas_api.service.AvaliacaoDescarteGemasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/avaliacao")
@RequiredArgsConstructor
public class AvaliacaoDescarteGemasController {

    private final AvaliacaoDescarteGemasService service;

    @PutMapping("{lote}")
    public ResponseEntity<Void> atualizar(
            @PathVariable("lote") String lote,
            @RequestBody AvaliacaoDescarteGemas entidade
    ) {
        var chaveLote = Integer.valueOf(lote);
        Optional<AvaliacaoDescarteGemas> avaliacaoOptional = service.obterPorLote(chaveLote);
        if(avaliacaoOptional.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        var avaliacao = avaliacaoOptional.get();
        avaliacao.setSomaDescarte(entidade.getSomaDescarte());
        avaliacao.setBrocadas(entidade.getBrocadas());
        avaliacao.setBrotadas(entidade.getBrotadas());
        avaliacao.setDanoFisico(entidade.getDanoFisico());
        avaliacao.setErroCorte(entidade.getErroCorte());
        avaliacao.setIsoporizacao(entidade.getIsoporizacao());
        avaliacao.setStatus(2);

        service.atualizar(avaliacao);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AvaliacaoDescarteGemasDTO>> pesquisar() {
        List<AvaliacaoDescarteGemasDTO> lista = service.pesquisaPorStatusPendente();
        return ResponseEntity.ok(lista);
    }

}
