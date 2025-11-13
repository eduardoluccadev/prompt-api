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

    public Prompt buscarPorId(Long id) {
        return promptRepository.buscarPorId(id)  // ou findById
                .orElseThrow(() -> new RecursoNaoEncontradoException("Prompt não encontrado com id: " + id));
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

    public void deletar(Long id) {
        boolean deletou = promptRepository.delete(id) > 0;
        if (!deletou) {
            throw new RecursoNaoEncontradoException("Prompt não encontrado para exclusão com id: " + id);
        }
    }


    public boolean testarConexaoBanco() {
        Integer resultado = promptRepository.testarConexao();
        return resultado != null && resultado == 1;
    }
}
