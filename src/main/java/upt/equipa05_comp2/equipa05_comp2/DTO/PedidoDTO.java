package upt.equipa05_comp2.equipa05_comp2.DTO;

import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class PedidoDTO {
    private Long id;
    private String tituloEvento;
    private String nomePromotores;
    private LocalDate data;
    private Integer duracao;
    private String local;
    private String descricao;
    private TipoEvento tipoEvento;
    private Departamento departamento;
    private int orcamento;
    private Integer capacidade;
    private Long promotorId;

    public PedidoDTO(Long id, String tituloEvento, LocalDate data, int duracao, String local, String descricao, TipoEvento tipoEvento, Departamento departamento, int orcamento, int capacidade, Long aLong) {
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
        this.promotorId = aLong;
    }
}
