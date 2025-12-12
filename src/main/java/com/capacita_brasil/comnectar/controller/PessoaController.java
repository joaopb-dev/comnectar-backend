package com.capacita_brasil.comnectar.controller;

import com.capacita_brasil.comnectar.dto.PessoaFisicaDTO;
import com.capacita_brasil.comnectar.dto.PessoaJuridicaDTO;
import com.capacita_brasil.comnectar.model.PessoaEntity;
import com.capacita_brasil.comnectar.model.PessoaJuridicaEntity;
import com.capacita_brasil.comnectar.service.PessoaService;
import com.capacita_brasil.comnectar.repository.PessoaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService service;

    @Autowired
    private PessoaRepository repository;

    // --- CADASTRO DE PESSOA JURÍDICA (PJ) ---
    @PostMapping("/juridica")
    public ResponseEntity<?> criarPJ(@RequestBody @Valid PessoaJuridicaDTO dto) {
        try {
            PessoaJuridicaEntity salva = service.cadastrarPJ(dto);
            return ResponseEntity
                    .created(URI.create("/api/pessoas/" + salva.getIdHash()))
                    .body(salva);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao processar: " + e.getMessage());
        }
    }

    // --- EDIÇÃO DE PESSOA FÍSICA (PUT) ---
    @PutMapping("/fisica/{idHash}")
    public ResponseEntity<?> atualizarPF(@PathVariable String idHash, @RequestBody @Valid PessoaFisicaDTO dto) {
        try {
            PessoaEntity atualizada = service.atualizarPF(idHash, dto);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }

    // --- EDIÇÃO DE PESSOA JURÍDICA (PUT) ---
    @PutMapping("/juridica/{idHash}")
    public ResponseEntity<?> atualizarPJ(@PathVariable String idHash, @RequestBody @Valid PessoaJuridicaDTO dto) {
        try {
            PessoaJuridicaEntity atualizada = service.atualizarPJ(idHash, dto);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }

    // --- CADASTRO DE PESSOA FÍSICA (PF) ---
    @PostMapping("/fisica")
    public ResponseEntity<?> criarPF(@RequestBody @Valid PessoaFisicaDTO dto) {
        try {
            PessoaEntity salva = service.cadastrarPF(dto);
            return ResponseEntity
                    .created(URI.create("/api/pessoas/" + salva.getIdHash()))
                    .body(salva);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao processar: " + e.getMessage());
        }
    }

    // --- LISTAGEM ---
    @GetMapping("/minhas-empresas")
    public ResponseEntity<List<PessoaJuridicaEntity>> listarPorDono(@RequestParam String cpf) {
        String cpfLimpo = cpf.replaceAll("\\D", "");
        List<PessoaJuridicaEntity> lista = repository.findEmpresasByDono(cpfLimpo);
        if (lista.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(lista);
    }

    // --- EXCLUIR ---
    @DeleteMapping("/{idHash}")
    public ResponseEntity<Void> excluir(@PathVariable String idHash) {
        if (repository.existsById(idHash)) {
            repository.deleteById(idHash);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}