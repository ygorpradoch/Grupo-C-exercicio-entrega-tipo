package feiralivre.service;

import feiralivre.domain.Barraca;
import feiralivre.domain.TipoBarraca;
import feiralivre.repository.TipoBarracaRepository;

import java.util.List;

/**
 * Serviço responsável pelas regras de negócio relacionadas a {@link TipoBarraca}.
 *
 * <p>Aplica os princípios GRASP:</p>
 * <ul>
 *   <li><b>Creator</b>: cria instâncias de {@link TipoBarraca} após validar unicidade.</li>
 *   <li><b>Low Coupling</b>: depende apenas da interface {@link TipoBarracaRepository},
 *       não de implementações concretas.</li>
 *   <li><b>High Cohesion</b>: concentra exclusivamente operações sobre TipoBarraca.</li>
 * </ul>
 */
public class TipoBarracaService {

    private final TipoBarracaRepository repository;

    /**
     * Cria o serviço injetando o repositório via construtor.
     *
     * @param repository implementação do repositório de tipos de barraca
     */
    public TipoBarracaService(TipoBarracaRepository repository) {
        this.repository = repository;
    }

    /**
     * Cria e persiste um novo tipo de barraca.
     *
     * <p>Regras de negócio:</p>
     * <ul>
     *   <li>O nome não pode ser nulo nem vazio (validado pela entidade).</li>
     *   <li>O nome deve ser único (ignorando maiúsculas/minúsculas).</li>
     * </ul>
     *
     * @param nome      nome do tipo de barraca
     * @param descricao descrição do tipo de barraca
     * @return o tipo de barraca criado e persistido
     * @throws IllegalArgumentException se o nome for inválido ou já existir
     */
    public TipoBarraca criar(String nome, String descricao) {
        repository.buscarPorNome(nome).ifPresent(t -> {
            throw new IllegalArgumentException("Já existe um TipoBarraca com o nome: " + nome);
        });
        TipoBarraca tipo = new TipoBarraca(null, nome, descricao);
        return repository.salvar(tipo);
    }

    /**
     * Lista todos os tipos de barraca cadastrados.
     *
     * @return lista de tipos; pode ser vazia
     */
    public List<TipoBarraca> listar() {
        return repository.listarTodos();
    }

    /**
     * Busca um tipo de barraca pelo ID.
     *
     * @param id identificador do tipo
     * @return o tipo encontrado
     * @throws IllegalArgumentException se nenhum tipo for encontrado com o ID fornecido
     */
    public TipoBarraca buscarPorId(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("TipoBarraca não encontrado com ID: " + id));
    }

    /**
     * Remove um tipo de barraca, desde que não esteja em uso por nenhuma barraca.
     *
     * <p>Regra de negócio: um TipoBarraca em uso por ao menos uma {@link Barraca}
     * não pode ser removido.</p>
     *
     * @param id       identificador do tipo a remover
     * @param barracas lista atual de barracas para verificar uso
     * @throws IllegalArgumentException  se o tipo não for encontrado
     * @throws IllegalStateException     se o tipo estiver em uso por alguma barraca
     */
    public void remover(Long id, List<Barraca> barracas) {
        TipoBarraca tipo = buscarPorId(id);
        boolean emUso = barracas.stream()
                .anyMatch(b -> b.getTipoBarraca() != null
                        && b.getTipoBarraca().getId().equals(id));
        if (emUso) {
            throw new IllegalStateException(
                    "O TipoBarraca '" + tipo.getNome() + "' está em uso e não pode ser removido.");
        }
        repository.remover(id);
    }
}
