package feiralivre.service;

import feiralivre.domain.Barraca;
import feiralivre.domain.TipoBarraca;
import feiralivre.repository.BarracaRepository;
import feiralivre.repository.TipoBarracaRepository;

import java.util.List;

/**
 * Serviço responsável pelas regras de negócio relacionadas a {@link Barraca}.
 *
 * <p>Aplica os princípios GRASP:</p>
 * <ul>
 *   <li><b>Creator</b>: cria instâncias de {@link Barraca} após reunir dependências.</li>
 *   <li><b>Low Coupling</b>: depende apenas de interfaces de repositório.</li>
 *   <li><b>High Cohesion</b>: concentra exclusivamente operações sobre Barraca.</li>
 * </ul>
 */
public class BarracaService {

    private final BarracaRepository barracaRepository;
    private final TipoBarracaRepository tipoBarracaRepository;

    /**
     * Cria o serviço injetando os repositórios via construtor.
     *
     * @param barracaRepository     repositório de barracas
     * @param tipoBarracaRepository repositório de tipos de barraca
     */
    public BarracaService(BarracaRepository barracaRepository,
                          TipoBarracaRepository tipoBarracaRepository) {
        this.barracaRepository = barracaRepository;
        this.tipoBarracaRepository = tipoBarracaRepository;
    }

    /**
     * Cria e persiste uma nova barraca, ativada por padrão.
     *
     * <p>Regras de negócio:</p>
     * <ul>
     *   <li>O tipo de barraca com {@code tipoBarracaId} deve existir.</li>
     *   <li>O nome deve ter no mínimo 3 caracteres (validado pela entidade).</li>
     *   <li>A barraca é criada com {@code ativo = true}.</li>
     * </ul>
     *
     * @param nome          nome da barraca
     * @param descricao     descrição da barraca
     * @param tipoBarracaId ID do tipo de barraca associado
     * @return a barraca criada e persistida
     * @throws IllegalArgumentException se o tipoBarracaId não existir ou o nome for inválido
     */
    public Barraca criar(String nome, String descricao, Long tipoBarracaId) {
        TipoBarraca tipo = tipoBarracaRepository.buscarPorId(tipoBarracaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "TipoBarraca não encontrado com ID: " + tipoBarracaId));
        Barraca barraca = new Barraca(null, nome, descricao, true, tipo);
        return barracaRepository.salvar(barraca);
    }

    /**
     * Lista todas as barracas cadastradas.
     *
     * @return lista de barracas; pode ser vazia
     */
    public List<Barraca> listar() {
        return barracaRepository.listarTodos();
    }

    /**
     * Busca uma barraca pelo ID.
     *
     * @param id identificador da barraca
     * @return a barraca encontrada
     * @throws IllegalArgumentException se não houver barraca com o ID fornecido
     */
    public Barraca buscarPorId(Long id) {
        return barracaRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Barraca não encontrada com ID: " + id));
    }

    /**
     * Busca barracas cujo nome contenha o termo fornecido.
     *
     * @param termo substring a pesquisar (case-insensitive)
     * @return lista de barracas correspondentes; pode ser vazia
     */
    public List<Barraca> buscarPorTermo(String termo) {
        return barracaRepository.buscarPorTermo(termo);
    }

    /**
     * Atualiza os dados de uma barraca existente. Apenas campos não nulos são alterados.
     *
     * <p>Regras de negócio:</p>
     * <ul>
     *   <li>A barraca deve existir.</li>
     *   <li>Se {@code novoTipoId} for fornecido, o tipo deve existir.</li>
     *   <li>Campos nulos não sobrescrevem valores existentes.</li>
     * </ul>
     *
     * @param id           identificador da barraca a atualizar
     * @param novoNome     novo nome (ou {@code null} para manter o atual)
     * @param novaDescricao nova descrição (ou {@code null} para manter a atual)
     * @param ativo        novo status ativo (ou {@code null} para manter o atual)
     * @param novoTipoId   ID do novo tipo de barraca (ou {@code null} para manter o atual)
     * @return a barraca atualizada
     * @throws IllegalArgumentException se a barraca ou o tipo não forem encontrados
     */
    public Barraca atualizar(Long id, String novoNome, String novaDescricao,
                             Boolean ativo, Long novoTipoId) {
        Barraca barraca = buscarPorId(id);

        if (novoNome != null) {
            barraca.setNome(novoNome);
        }
        if (novaDescricao != null) {
            barraca.setDescricao(novaDescricao);
        }
        if (ativo != null) {
            barraca.setAtivo(ativo);
        }
        if (novoTipoId != null) {
            TipoBarraca novoTipo = tipoBarracaRepository.buscarPorId(novoTipoId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "TipoBarraca não encontrado com ID: " + novoTipoId));
            barraca.setTipoBarraca(novoTipo);
        }

        return barracaRepository.atualizar(barraca);
    }

    /**
     * Remove a barraca com o ID especificado.
     *
     * @param id identificador da barraca a remover
     * @throws IllegalArgumentException se a barraca não for encontrada
     */
    public void remover(Long id) {
        buscarPorId(id);
        barracaRepository.remover(id);
    }
}
