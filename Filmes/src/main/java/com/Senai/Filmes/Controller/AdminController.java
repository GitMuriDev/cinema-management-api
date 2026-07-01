package com.Senai.Filmes.Controller;

import com.Senai.Filmes.DTO.Response.RelatorioResponse;
import com.Senai.Filmes.Service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin", description = "Endpoints de administração e relatórios")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/relatorio")
    @Operation(summary = "Gera um relatório de vendas e reservas")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RelatorioResponse> getRelatorio() {
        return ResponseEntity.ok(adminService.getRelatorio());
    }

    @PatchMapping("/usuarios/{id}/promover")
    @Operation(summary = "Promove um usuário para o cargo de ADMIN")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> promoverParaAdmin(@PathVariable UUID id) {
        adminService.promoverParaAdmin(id);
        return ResponseEntity.noContent().build();
    }
}