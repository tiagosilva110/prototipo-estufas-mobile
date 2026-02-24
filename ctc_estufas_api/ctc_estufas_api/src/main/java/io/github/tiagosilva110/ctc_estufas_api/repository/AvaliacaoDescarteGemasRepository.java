package io.github.tiagosilva110.ctc_estufas_api.repository;

import io.github.tiagosilva110.ctc_estufas_api.model.AvaliacaoDescarteGemas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoDescarteGemasRepository extends JpaRepository<AvaliacaoDescarteGemas, Integer> {

    AvaliacaoDescarteGemas findByChaveLote(Integer chaveLote);

    List<AvaliacaoDescarteGemas> findByStatus(Integer status);

}
