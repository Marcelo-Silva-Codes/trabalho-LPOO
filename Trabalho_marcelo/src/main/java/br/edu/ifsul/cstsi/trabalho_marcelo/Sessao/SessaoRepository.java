package br.edu.ifsul.cstsi.trabalho_marcelo.Sessao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SessaoRepository extends JpaRepository<Sessao, Long> {
    Sessao getSessãoById(Long id);

    List<Sessao> getSessaosByDataHora(LocalDateTime dataHora);
}