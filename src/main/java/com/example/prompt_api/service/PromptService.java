package com.example.prompt_api.service;

import com.example.prompt_api.entity.Prompt;
import com.example.prompt_api.repository.PromptRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PromptService {

    private final PromptRepository promptRepository;

    public PromptService(PromptRepository promptRepository) {
        this.promptRepository = promptRepository;
    }

    public List<Prompt> listarTodos() {
        return promptRepository.findAll();
    }

    public Optional<Prompt> buscarPorId(Long id) {
        return promptRepository.findById(id);
    }

    public List<Prompt> listarVersoesPorModelo(String modelo) {
        return promptRepository.findAllByModelo(modelo);
    }

    public Prompt criarNovaVersao(String modelo, String conteudo) {
        Integer versaoAtual = promptRepository.findMaxVersaoByModelo(modelo);
        Integer novaVersao = versaoAtual + 1;

        Prompt prompt = new Prompt();
        prompt.setModelo(modelo);
        prompt.setVersao(novaVersao);
        prompt.setConteudo(conteudo);
        prompt.setCriadoEm(LocalDateTime.now());
        prompt.setAtivo(true);

        Long idGerado = promptRepository.insert(prompt);
        prompt.setId(idGerado);
        return prompt;
    }

    public boolean deletar(Long id) {
        return promptRepository.delete(id) > 0;
    }

    public boolean testarConexaoBanco() {
        Integer resultado = promptRepository.testarConexao();
        return resultado != null && resultado == 1;
    }
}
