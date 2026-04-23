package feiralivre.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import feiralivre.domain.TipoBarraca;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementação de {@link TipoBarracaRepository} que persiste dados em arquivo JSON.
 *
 * <p>Aplica <b>Pure Fabrication</b>: classe criada exclusivamente para
 * responsabilidade técnica de persistência, sem correspondência no domínio.</p>
 *
 * <p>Aplica <b>Protected Variations</b>: implementa a interface, podendo ser
 * substituída por outra estratégia (banco de dados, XML, etc.) sem alterar
 * serviços ou controladores.</p>
 */
public class TipoBarracaRepositoryJson implements TipoBarracaRepository {

    private static final String ARQUIVO = "tipos-barraca.json";

    private final ObjectMapper mapper;
    private final List<TipoBarraca> cache;
    private long proximoId;

    /**
     * Inicializa o repositório carregando os dados do arquivo JSON.
     * Se o arquivo não existir, inicia com lista vazia.
     */
    public TipoBarracaRepositoryJson() {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.cache = new ArrayList<>();
        this.proximoId = 1L;
        carregar();
    }

    /**
     * Persiste um novo tipo de barraca com ID auto-incremental.
     *
     * @param tipo entidade sem ID definido
     * @return tipo com ID atribuído e dados salvos em disco
     */
    @Override
    public TipoBarraca salvar(TipoBarraca tipo) {
        tipo.setId(proximoId++);
        cache.add(tipo);
        persistir();
        return tipo;
    }

    /**
     * Busca tipo pelo ID.
     *
     * @param id identificador
     * @return {@link Optional} com o tipo, ou vazio
     */
    @Override
    public Optional<TipoBarraca> buscarPorId(Long id) {
        return cache.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    /**
     * Retorna todos os tipos cadastrados.
     *
     * @return lista de tipos
     */
    @Override
    public List<TipoBarraca> listarTodos() {
        return new ArrayList<>(cache);
    }

    /**
     * Busca tipo por nome exato (case-insensitive).
     *
     * @param nome nome a ser pesquisado
     * @return {@link Optional} com o tipo encontrado, ou vazio
     */
    @Override
    public Optional<TipoBarraca> buscarPorNome(String nome) {
        return cache.stream()
                .filter(t -> t.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    /**
     * Remove o tipo com o ID especificado e persiste a alteração.
     *
     * @param id identificador do tipo a remover
     */
    @Override
    public void remover(Long id) {
        cache.removeIf(t -> t.getId().equals(id));
        persistir();
    }

    /** Carrega dados do arquivo JSON para o cache em memória. */
    private void carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            return;
        }
        try {
            TipoBarraca[] tipos = mapper.readValue(arquivo, TipoBarraca[].class);
            for (TipoBarraca t : tipos) {
                cache.add(t);
                if (t.getId() >= proximoId) {
                    proximoId = t.getId() + 1;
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
