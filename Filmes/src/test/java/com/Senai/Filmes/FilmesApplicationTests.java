package com.Senai.Filmes;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootTest
class FilmesApplicationTests {

	@Test
	void contextLoads() {
		// Teste de fumaça (Smoke Test) básico para garantir que o contexto do Spring inicializa sem quebrar
	}

	@Test
	void gerarHashSenha() {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

		// Gera hashes seguros no console para o cadastro inicial do banco de dados local
		System.out.println("----------------──────────────────────────────────");
		System.out.println("Hash gerado para 'Admin@123': " + encoder.encode("Admin@123"));
		System.out.println("Hash gerado para 'Usuario@123': " + encoder.encode("Usuario@123"));
		System.out.println("----------------──────────────────────────────────");
	}
}