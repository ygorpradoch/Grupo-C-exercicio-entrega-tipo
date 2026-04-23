package feiralivre.repository;

import feiralivre.domain.Barraca;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistência para a entidade {@link Barraca}.
 *
 * <p>Aplica os princípios GRASP <b>Pure Fabrication</b> (abstração criada
 * para fins de persistência, sem correspondência no domínio do problema) e
 * <b>Protected Variations</b> (isola o restante do sistema de mudanças na
 * estratégia de persistência).</p>
 */
public interface BarracaRepository {

    /**
     * Persiste uma nova barraca, atribuindo-lhe um ID auto-incremental.
     *
     * @param barraca entidade a ser salva; o ID será preenchido após a chamada
     * @return a barraca salva com ID definido
     */
    Barraca salvar(Barraca barraca);

    /**
     * Busca uma barraca pelo seu identificador único.
     *
     * @param id identificador da barraca
     * @return {@link Optional} contendo a barraca, ou vazio se não encontrada
     */
    Optional<Barraca> buscarPorId(Long id);

    /**
     * Retorna todas as barracas cadastradas.
     *
     * @return lista imutável de barracas (pode ser vazia)
     */
    List<Barraca> listarTodos();

    /**
     * Busca barracas cujo nome contenha o termo fornecido (ignorando maiúsculas/minúsculas).
     *
     * @param termo substring a ser pesquisada no nome
     * @return lista de barracas que atendem ao critério
     */
    List<Barraca> buscarPorTermo(String termo);

    /**
     * Remove a barraca com o ID especificado.
     *
     * @param id identificador da barraca a ser removida
     */
    void remover(Long id);

    /**
     * Atualiza os dados de uma barraca já persistida.
     *
     * @param barraca entidade com dados atualizados; o ID deve estar definido
     * @return a barraca atualizada
     */
    Barraca atualizar(Barraca barraca);
}
