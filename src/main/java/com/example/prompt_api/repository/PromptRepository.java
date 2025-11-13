package com.example.prompt_api.repository;

import com.example.prompt_api.entity.Prompt;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class PromptRepository {

    private final JdbcTemplate jdbcTemplate;

    public PromptRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Prompt> findAll() {
        String sql = "SELECT id, modelo, versao, conteudo, criado_em, ativo FROM prompt";
        return jdbcTemplate.query(sql, (rs, rowNum) -> mapRowToPrompt(rs));
    }

    public Optional<Prompt> findById(Long id) {
        String sql = "SELECT id, modelo, versao, conteudo, criado_em, ativo FROM prompt WHERE id = ?";
        List<Prompt> resultados = jdbcTemplate.query(sql, (rs, rowNum) -> mapRowToPrompt(rs), id);
        if (resultados.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(resultados.get(0));
    }

    public List<Prompt> findAllByModelo(String modelo) {
        String sql = "SELECT id, modelo, versao, conteudo, criado_em, ativo " +
                "FROM prompt WHERE modelo = ? ORDER BY versao DESC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> mapRowToPrompt(rs), modelo);
    }

    public Optional<Prompt> findByModeloAndVersao(String modelo, Integer versao) {
        String sql = "SELECT id, modelo, versao, conteudo, criado_em, ativo " +
                "FROM prompt WHERE modelo = ? AND versao = ?";
        List<Prompt> resultados = jdbcTemplate.query(sql, (rs, rowNum) -> mapRowToPrompt(rs),
                modelo, versao);

        if (resultados.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(resultados.get(0));
    }

    public Integer findMaxVersaoByModelo(String modelo) {
        String sql = "SELECT COALESCE(MAX(versao), 0) FROM prompt WHERE modelo = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, modelo);
    }

    public Long insert(Prompt prompt) {
        String sql = "INSERT INTO prompt (modelo, versao, conteudo, criado_em, ativo) " +
                "VALUES (?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, prompt.getModelo());
            ps.setInt(2, prompt.getVersao());
            ps.setString(3, prompt.getConteudo());
            ps.setObject(4, prompt.getCriadoEm());
            ps.setBoolean(5, prompt.getAtivo());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    public int delete(Long id) {
        String sql = "DELETE FROM prompt WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public Integer testarConexao() {
        return jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    }

    private Prompt mapRowToPrompt(ResultSet rs) throws SQLException {
        Prompt p = new Prompt();
        p.setId(rs.getLong("id"));
        p.setModelo(rs.getString("modelo"));
        p.setVersao(rs.getInt("versao"));
        p.setConteudo(rs.getString("conteudo"));
        p.setCriadoEm(rs.getTimestamp("criado_em").toLocalDateTime());
        p.setAtivo(rs.getBoolean("ativo"));
        return p;
    }
}
