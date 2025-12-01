package DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Pedido;

@Getter
@Setter
@NoArgsConstructor
public class AvaliacaoDTO {
    private Long id;
    private Boolean tituloEvento;
    private Boolean nomePromotores;
    private Boolean data;
    private Boolean duracao;
    private Boolean local;
    private Boolean descricao;
    private Boolean tipoEvento;
    private Boolean departamento;
    private Boolean orcamento;
    private Boolean capacidade;
    private Boolean promotor;
    private Pedido pedido;
    private String justificacao;

    public AvaliacaoDTO(Long id, Boolean tituloEvento, Boolean nomePromotores, Boolean data, Boolean duracao, Boolean local, Boolean descricao, Boolean tipoEvento, Boolean departamento, Boolean orcamento, Boolean capacidade, Boolean promotor, Pedido pedido, String justificacao) {
        this.id = id;
        this.tituloEvento = tituloEvento;
        this.nomePromotores = nomePromotores;
        this.data = data;
        this.duracao = duracao;
        this.local = local;
        this.descricao = descricao;
        this.tipoEvento = tipoEvento;
        this.departamento = departamento;
        this.orcamento = orcamento;
        this.capacidade = capacidade;
        this.promotor = promotor;
        this.pedido = pedido;
        this.justificacao = justificacao;
    }

    public AvaliacaoDTO(Boolean tituloEvento, Boolean nomePromotores, Boolean data, Boolean duracao, Boolean local, Boolean descricao, Boolean tipoEvento, Boolean departamento, Boolean orcamento, Boolean capacidade, Pedido pedido, String justificacao) {
    }
}
