package com.example.prompt_api.controller;

import com.example.prompt_api.entity.Prompt;
import com.example.prompt_api.service.PromptService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PromptController {

    private final PromptService promptService;

    public PromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    @GetMapping("/prompts")
    public ResponseEntity<List<Prompt>> listarTodos() {
        List<Prompt> prompts = promptService.listarTodos();
        return ResponseEntity.ok(prompts);
    }

    @GetMapping("/prompts/{id}")
    public ResponseEntity<Prompt> buscarPorId(@PathVariable Long id) {
        return promptService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/modelos/{modelo}/prompts")
    public ResponseEntity<List<Prompt>> listarPorModelo(@PathVariable String modelo) {
        List<Prompt> prompts = promptService.listarVersoesPorModelo(modelo);
        return ResponseEntity.ok(prompts);
    }

    @PostMapping("/modelos/{modelo}/prompts")
    public ResponseEntity<Prompt> criarNovaVersao(
            @PathVariable String modelo,
            @RequestBody CriarPromptRequest request) {

        if (request == null || request.getConteudo() == null || request.getConteudo().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Prompt criado = promptService.criarNovaVersao(modelo, request.getConteudo());
        return ResponseEntity.ok(criado);
    }

    // DELETE /api/prompts/{id}
    @DeleteMapping("/prompts/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletou = promptService.deletar(id);
        if (deletou) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/prompts/testar-conexao")
    public ResponseEntity<String> testarConexao() {
        boolean ok = promptService.testarConexaoBanco();
        if (ok) {
            return ResponseEntity.ok("Conexão com banco OK!");
        }
        return ResponseEntity.internalServerError().body("Falha na conexão com o banco.");
    }

    public static class CriarPromptRequest {
        private String conteudo;

        public String getConteudo() {
            return conteudo;
        }

        public void setConteudo(String conteudo) {
            this.conteudo = conteudo;
        }
    }
}
