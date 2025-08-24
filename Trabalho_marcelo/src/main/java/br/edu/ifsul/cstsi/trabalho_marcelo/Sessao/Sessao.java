package br.edu.ifsul.cstsi.trabalho_marcelo.Sessao;

import br.edu.ifsul.cstsi.trabalho_marcelo.Ingresso.Ingresso;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "Sessão")
@Table(name = "Sessão")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sessao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataHora;
    private BigDecimal valorInteira;
    private BigDecimal valorMeia;

    @OneToMany (mappedBy = "sessao",fetch = FetchType.EAGER)
    private List<Ingresso> ingressos;

    @Override
    public String toString() {
        return "\nSessao{" +
                "id=" + id +
                ", dataHora=" + dataHora +
                ", valorInteira='" + valorInteira + '\'' +
                ", valorMeia='" + valorMeia + '\'' +
                '}';
    }
}
