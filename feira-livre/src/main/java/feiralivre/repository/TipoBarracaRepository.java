package feiralivre.repository;

import feiralivre.domain.TipoBarraca;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistência para a entidade {@link TipoBarraca}.
 *
 * <p>Aplica os princípios GRASP <b>Pure Fabrication</b> e
 * <b>Protected Variations</b>: qualquer implementação concreta pode ser
 * trocada sem impactar serviços ou controladores.</p>
 */
public interface TipoBarracaRepository {

    /**
     * Persiste um novo tipo de barraca, atribuindo-lhe um ID auto-incremental.
     *
     * @param tipo entidade a ser salva; o ID será preenchido após a chamada
     * @return o tipo salvo com ID definido
     */
    TipoBarraca salvar(TipoBarraca tipo);

    /**
     * Busca um tipo de barraca pelo seu identificador único.
     *
     * @param id identificador do tipo
     * @return {@link Optional} contendo o tipo, ou vazio se não encontrado
     */
    Optional<TipoBarraca> buscarPorId(Long id);

    /**
     * Retorna todos os tipos de barraca cadastrados.
     *
     * @return lista de tipos (pode ser vazia)
     */
    List<TipoBarraca> listarTodos();

    /**
     * Busca um tipo de barraca pelo nome exato (ignorando maiúsculas/minúsculas).
     *
     * @param nome nome a ser pesquisado
     * @return {@link Optional} contendo o tipo encontrado, ou vazio
     */
    Optional<TipoBarraca> buscarPorNome(String nome);

    /**
     * Remove o tipo de barraca com o ID especificado.
     *
     * @param id identificador do tipo a ser removido
     */
    void remover(Long id);
}
