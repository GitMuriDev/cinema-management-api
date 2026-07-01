package com.Senai.Filmes.Controller;

import com.Senai.Filmes.DTO.Request.FilmeRequest;
import com.Senai.Filmes.DTO.Response.FilmeResponse;
import com.Senai.Filmes.Service.FilmeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Tag(name = "Filmes", description = "Endpoints para gerenciamento de filmes")
@RequestMapping("/api/filmes")
@RestController
@CrossOrigin("*")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;

    @GetMapping
    @Operation(summary = "Listar filmes", description = "Lista todos os filmes cadastrados no sistema")
    public ResponseEntity<List<FilmeResponse>> listarTodos() {
        List<FilmeResponse> filmes = filmeService.listarTodos();
        if (filmes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(filmes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar filme por ID", description = "Retorna os detalhes de um filme específico")
    public ResponseEntity<FilmeResponse> buscarPorId(@PathVariable UUID id) {
        return new ResponseEntity<>(filmeService.buscarPorId(id), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Criar filme", description = "Cadastra um novo filme no sistema — exclusivo para ADMIN")
    public ResponseEntity<FilmeResponse> criar(@RequestBody FilmeRequest request) {
        return new ResponseEntity<>(filmeService.criar(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Atualizar filme", description = "Atualiza os dados de um filme existente — exclusivo para ADMIN")
    public ResponseEntity<FilmeResponse> atualizar(@PathVariable UUID id, @RequestBody FilmeRequest request) {
        return new ResponseEntity<>(filmeService.atualizar(id, request), HttpStatus.OK);
    }

    @PostMapping(value = "/{id}/imagem", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Upload de poster", description = "Define ou substitui a URL do poster do filme localmente — exclusivo para ADMIN")
    public ResponseEntity<FilmeResponse> uploadImagem(
            @PathVariable UUID id,
            @RequestParam("imagem") MultipartFile imagem) {
        return new ResponseEntity<>(filmeService.uploadImagem(id, imagem), HttpStatus.OK);
    }

    @DeleteMapping("/{id}/imagem")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Remover poster", description = "Remove a referência do poster do filme — exclusivo para ADMIN")
    public ResponseEntity<FilmeResponse> removerImagem(@PathVariable UUID id) {
        return new ResponseEntity<>(filmeService.removerImagem(id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Deletar filme", description = "Remove um filme e seu poster do sistema por completo — exclusivo para ADMIN")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        filmeService.deletar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}