package io.github.tiagosilva110.ctc_estufas_api.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tp_avaliacao_gemas")
@Getter
@Setter
public class AvaliacaoDescarteGemas {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "chave_lote")
    private Integer chaveLote;

    @Column(name = "chave_iop")
    private Integer chaveIop;

    @Column(name = "brocadas")
    private Integer brocadas;

    @Column(name = "dano_fisico")
    private Integer danoFisico;

    @Column(name = "erro_corte")
    private Integer erroCorte;

    @Column(name = "isoporizacao")
    private Integer isoporizacao;

    @Column(name = "brotadas")
    private Integer brotadas;

    @Column(name = "status")
    private Integer status;

    @Column(name = "total_descarte")
    private Integer totalDescarte;

    @Column(name = "soma_descarte")
    private Integer somaDescarte;

}
