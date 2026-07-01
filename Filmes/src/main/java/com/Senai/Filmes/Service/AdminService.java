package com.Senai.Filmes.Service;

import com.Senai.Filmes.DTO.Response.RelatorioResponse;
import com.Senai.Filmes.Model.Enums.Cargo;
import com.Senai.Filmes.Model.Usuario;
import com.Senai.Filmes.Repository.IReservaRepository;
import com.Senai.Filmes.Repository.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AdminService {

    @Autowired
    private IReservaRepository reservaRepository;

    @Autowired
    private IUsuarioRepository usuarioRepository;

    public RelatorioResponse getRelatorio() {
        long totalReservas = reservaRepository.countTotalIngressosVendidos();
        BigDecimal totalReceita = reservaRepository.calculateTotalReceita();
        if (totalReceita == null) {
            totalReceita = BigDecimal.ZERO;
        }
        List<RelatorioResponse.FilmeTotais> filmes = reservaRepository.findFilmeTotais();

        return new RelatorioResponse(totalReservas, totalReceita, filmes);
    }

    @Transactional
    public void promoverParaAdmin(UUID usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setCargo(Cargo.ADMIN);
        usuarioRepository.save(usuario);
    }
}