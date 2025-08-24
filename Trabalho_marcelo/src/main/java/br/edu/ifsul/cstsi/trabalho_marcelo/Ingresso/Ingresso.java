package br.edu.ifsul.cstsi.trabalho_marcelo.Ingresso;


import br.edu.ifsul.cstsi.trabalho_marcelo.Sessao.Sessao;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Ingressos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ingresso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;

    @ManyToOne(fetch = FetchType.EAGER)
    private Sessao sessao;

}
