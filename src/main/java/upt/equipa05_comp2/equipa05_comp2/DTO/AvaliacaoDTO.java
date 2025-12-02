package upt.equipa05_comp2.equipa05_comp2.DTO;

import lombok.Getter;
import upt.equipa05_comp2.equipa05_comp2.model.Pedido;

@Getter
public class AvaliacaoDTO {
    private Long id;
    private Boolean tituloEvento;
    private Boolean data;
    private Boolean duracao;
    private Boolean local;
    private Boolean descricao;
    private Boolean tipoEvento;
    private Boolean departamento;
    private Boolean orcamento;
    private Boolean capacidade;
    private Pedido pedido;
    private String justificacao;



    public AvaliacaoDTO(Long id, Boolean tituloEvento, Boolean data, Boolean duracao, Boolean local, Boolean descricao, Boolean tipoEvento, Boolean departamento, Boolean orcamento, Boolean capacidade, Pedido pedido, String justificacao) {
        this.id = id;
        this.tituloEvento = tituloEvento;
        this.data = data;
        this.duracao = duracao;
        this.local = local;
        this.descricao = descricao;
        this.tipoEvento = tipoEvento;
        this.departamento = departamento;
        this.orcamento = orcamento;
        this.capacidade = capacidade;
        this.pedido = pedido;
        this.justificacao = justificacao;
    }
}
