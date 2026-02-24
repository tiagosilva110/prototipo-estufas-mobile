package io.github.tiagosilva110.ctc_estufas_api.service;

import io.github.tiagosilva110.ctc_estufas_api.controller.dto.AvaliacaoDescarteGemasDTO;
import io.github.tiagosilva110.ctc_estufas_api.model.AvaliacaoDescarteGemas;
import io.github.tiagosilva110.ctc_estufas_api.repository.AvaliacaoDescarteGemasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AvaliacaoDescarteGemasService {

    private final AvaliacaoDescarteGemasRepository repository;

    public AvaliacaoDescarteGemas atualizar(AvaliacaoDescarteGemas entidade){
        if(entidade.getId() == null){
            throw new IllegalArgumentException("Para atualizar, é necessário que a avaliação esteja presente na base de dados");
        }
        return repository.save(entidade);
    }

    public Optional<AvaliacaoDescarteGemas> obterPorLote(Integer lote){
        return Optional.ofNullable(repository.findByChaveLote(lote));
    }

    public List<AvaliacaoDescarteGemasDTO> pesquisaPorStatusPendente(){
        return repository.findByStatus(1)
                .stream()
                .map(a -> new AvaliacaoDescarteGemasDTO(
                        a.getChaveLote(),
                        a.getStatus()
                ))
                .toList();
    }





}
