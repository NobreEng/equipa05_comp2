package Mapper;


import DTO.AvaliacaoDTO;
import model.Avaliacao;
import model.Pedido;

public class AvaliacaoMapper {
    public static AvaliacaoDTO toDTO(Avaliacao avaliacao) {
        return new AvaliacaoDTO(
                avaliacao.getTituloEvento(),
                avaliacao.getNomePromotores(),
                avaliacao.getData(),
                avaliacao.getDuracao(),
                avaliacao.getLocal(),
                avaliacao.getDescricao(),
                avaliacao.getTipoEvento(),
                avaliacao.getDepartamento(),
                avaliacao.getOrcamento(),
                avaliacao.getCapacidade(),
                avaliacao.getPedido(),
                avaliacao.getJustificacao()
        );
    }

    public static Avaliacao toEntity(AvaliacaoDTO avaliacao) {
        Avaliacao newAvaliacao = new Avaliacao();
        newAvaliacao.setTituloEvento(avaliacao.getTituloEvento());
        newAvaliacao.setNomePromotores(avaliacao.getNomePromotores());
        newAvaliacao.setData(avaliacao.getData());
        newAvaliacao.setDuracao(avaliacao.getDuracao());
        newAvaliacao.setLocal(avaliacao.getLocal());
        newAvaliacao.setDescricao(avaliacao.getDescricao());
        newAvaliacao.setTipoEvento(avaliacao.getTipoEvento());
        newAvaliacao.setDepartamento(avaliacao.getDepartamento());
        newAvaliacao.setOrcamento(avaliacao.getOrcamento());
        newAvaliacao.setCapacidade(avaliacao.getCapacidade());
        newAvaliacao.setPedido(avaliacao.getPedido());
        newAvaliacao.setJustificacao(avaliacao.getJustificacao());
        return newAvaliacao;
    }
}
