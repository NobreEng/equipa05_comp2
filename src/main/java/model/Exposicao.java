
package portaleventos;


import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.persistence.*;
import Enum.Departamento;
import Enum.TipoEvento;


    @Entity
    @Table(name = "Exposicao")
    @DiscriminatorValue ("Exposição")
    public class Exposicao extends Evento {

        @Column(name = "patrocinadores" ,  nullable = false , length = 200)
        private String patrocinadores;

        @Column(name = "link" ,  nullable = false , length = 200)
        private String link;

        public Exposicao(String tituloEvento, String descricao, LocalDate data, LocalTime horaInicio,
                  LocalTime horaFim, TipoEvento tipoEvento , Departamento departamento, float orcamento, String local, int capacidade,
                  float precoEntrada, String nomePromotores, String nomeCompletoOrganizador, String emailOrganizador,
                  int contactoOrganizador, String patrocinadores, String link) {

        super(tituloEvento,descricao, data, horaInicio, horaFim, tipoEvento , departamento,
                orcamento, local, capacidade, precoEntrada, nomePromotores, nomeCompletoOrganizador,
                emailOrganizador, contactoOrganizador);

    	this.patrocinadores = patrocinadores;
    	this.link = link;
    }


        public String getPatrocinadores() {
            return patrocinadores;
        }

        public void setPatrocinadores(String patrocinadores) {
            this.patrocinadores = patrocinadores;
        }

        public String getLink() {
            return link;
        }

        public void setLink(String link) {
            this.link = link;
        }
    }