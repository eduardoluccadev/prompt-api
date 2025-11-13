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
        Prompt prompt = promptService.buscarPorId(id);   // agora lança exception se não achar
        return ResponseEntity.ok(prompt);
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

    @DeleteMapping("/prompts/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        promptService.deletar(id); // se não achar, lança exception 404
        return ResponseEntity.noContent().build();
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
