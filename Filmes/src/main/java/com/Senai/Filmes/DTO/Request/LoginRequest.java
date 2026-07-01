package com.Senai.Filmes.DTO.Request;

public record LoginRequest(
        String email,
        String senha
) {
}