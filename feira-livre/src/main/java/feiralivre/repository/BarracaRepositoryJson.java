package feiralivre.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import feiralivre.domain.Barraca;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação de {@link BarracaRepository} que persiste dados em arquivo JSON.
 *
 * <p>Aplica <b>Pure Fabrication</b>: classe técnica criada para satisfazer
 * necessidade de persistência sem correspondência no domínio do negócio.</p>
 *
 * <p>Aplica <b>Protected Variations</b>: esconde detalhes do formato de
 * armazenamento atrás da interface {@link BarracaRepository}.</p>
 */
public class BarracaRepositoryJson implements BarracaRepository {

    private static final String ARQUIVO = "barracas.json";

    private final ObjectMapper mapper;
    private final List<Barraca> cache;
    private long proximoId;

    /**
     * Inicializa o repositório carregando os dados do arquivo JSON.
     * Se o arquivo não existir, inicia com lista vazia.
     */
    public BarracaRepositoryJson() {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.cache = new ArrayList<>();
        this.proximoId = 1L;
        carregar();
    }

    /**
     * Persiste uma nova barraca com ID auto-incremental.
     *
     * @param barraca entidade sem ID definido
     * @return barraca com ID atribuído e dados salvos em disco
     */
    @Override
    public Barraca salvar(Barraca barraca) {
        barraca.setId(proximoId++);
        cache.add(barraca);
        persistir();
        return barraca;
    }

    /**
     * Busca barraca pelo ID.
     *
     * @param id identificador
     * @return {@link Optional} com a barraca, ou vazio
     */
    @Override
    public Optional<Barraca> buscarPorId(Long id) {
        return cache.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    /**
     * Retorna todas as barracas cadastradas.
     *
     * @return lista de barracas
     */
    @Override
    public List<Barraca> listarTodos() {
        return new ArrayList<>(cache);
    }

    /**
     * Busca barracas cujo nome contenha o termo (case-insensitive).
     *
     * @param termo substring a pesquisar no nome
     * @return lista de barracas com nome correspondente
     */
    @Override
    public List<Barraca> buscarPorTermo(String termo) {
        String termoBusca = termo.toLowerCase();
        return cache.stream()
                .filter(b -> b.getNome().toLowerCase().contains(termoBusca))
                .collect(Collectors.toList());
    }

    /**
     * Remove a barraca com o ID especificado e persiste a alteração.
     *
     * @param id identificador da barraca a remover
     */
    @Override
    public void remover(Long id) {
        cache.removeIf(b -> b.getId().equals(id));
        persistir();
    }

    /**
     * Substitui a barraca no cache pela versão atualizada e persiste.
     *
     * @param barraca entidade com dados atualizados
     * @return a barraca atualizada
     */
    @Override
    public Barraca atualizar(Barraca barraca) {
        for (int i = 0; i < cache.size(); i++) {
            if (cache.get(i).getId().equals(barraca.getId())) {
                cache.set(i, barraca);
                persistir();
                return barraca;
            }
        }
        throw new IllegalArgumentException("Barraca com ID " + barraca.getId() + " não encontrada para atualização.");
    }

    /** Carrega dados do arquivo JSON para o cache em memória. */
    private void carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            return;
        }
        try {
            Barraca[] barracas = mapper.readValue(arquivo, Barraca[].class);
            for (Barraca b : barracas) {
                cache.add(b);
                if (b.getId() >= proximoId) {
                    proximoId = b.getId() + 1;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar " + ARQUIVO + ": " + e.getMessage(), e);
        }
    }

    /** Serializa o cache para o arquivo JSON. */
    private void persistir() {
        try {
            mapper.writeValue(new File(ARQUIVO), cache);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar " + ARQUIVO + ": " + e.getMessage(), e);
        }
    }
}
