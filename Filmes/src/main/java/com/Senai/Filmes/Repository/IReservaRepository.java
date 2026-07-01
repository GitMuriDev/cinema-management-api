package com.Senai.Filmes.Repository;

import com.Senai.Filmes.DTO.Response.RelatorioResponse;
import com.Senai.Filmes.Model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface IReservaRepository extends JpaRepository<Reserva, UUID> {

    @Query("SELECT COUNT(r) > 0 FROM Reserva r JOIN r.assentos ra " +
            "WHERE r.sessao.id = :sessaoId AND ra.assento.id = :assentoId " +
            "AND r.status <> 'CANCELADA'")
    boolean isAssentoOcupado(@Param("sessaoId") UUID sessaoId, @Param("assentoId") UUID assentoId);

    List<Reserva> findByUsuarioId(UUID id);

    @Query("SELECT COUNT(ra) FROM Reserva r JOIN r.assentos ra WHERE r.status <> 'CANCELADA'")
    long countTotalIngressosVendidos();

    @Query("SELECT SUM(s.preco) FROM Reserva r JOIN r.assentos ra JOIN r.sessao s WHERE r.status <> 'CANCELADA'")
    BigDecimal calculateTotalReceita();

    @Query("SELECT new com.Senai.Filmes.DTO.Response.RelatorioResponse$FilmeTotais(f.titulo, COUNT(ra)) " +
            "FROM Reserva r JOIN r.assentos ra JOIN r.sessao s JOIN s.filme f " +
            "WHERE r.status <> 'CANCELADA' " +
            "GROUP BY f.titulo")
    List<RelatorioResponse.FilmeTotais> findFilmeTotais();
}