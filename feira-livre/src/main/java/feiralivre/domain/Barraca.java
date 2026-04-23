package feiralivre.domain;

/**
 * Entidade que representa uma barraca na feira livre.
 *
 * <p>Aplica o princípio GRASP <b>Information Expert</b>: a classe conhece
 * seus próprios atributos e executa suas validações internamente.</p>
 */
public class Barraca {

    /** Identificador único gerado pelo repositório. */
    private Long id;

    /** Nome da barraca (mínimo 3 caracteres). */
    private String nome;

    /** Descrição opcional da barraca. */
    private String descricao;

    /** Indica se a barraca está ativa na feira. */
    private Boolean ativo;

    /** Tipo de barraca associado; não pode ser nulo. */
    private TipoBarraca tipoBarraca;

    /**
     * Construtor padrão exigido pelo Jackson para desserialização JSON.
     */
    public Barraca() {}

    /**
     * Construtor completo. Executa validação ao instanciar.
     *
     * @param id          identificador único (pode ser {@code null} antes da persistência)
     * @param nome        nome da barraca; mínimo de 3 caracteres
     * @param descricao   descrição da barraca
     * @param ativo       {@code true} se a barraca está ativa
     * @param tipoBarraca tipo de barraca; não pode ser {@code null}
     * @throws IllegalArgumentException se as validações falharem
     */
    public Barraca(Long id, String nome, String descricao, Boolean ativo, TipoBarraca tipoBarraca) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.ativo = ativo;
        this.tipoBarraca = tipoBarraca;
        validar();
    }

    /**
     * Valida as regras de negócio da entidade.
     *
     * @throws IllegalArgumentException se o nome tiver menos de 3 caracteres ou
     *                                  se {@code tipoBarraca} for nulo
     */
    private void validar() {
        if (nome == null || nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome da barraca deve ter no mínimo 3 caracteres.");
        }
        if (tipoBarraca == null) {
            throw new IllegalArgumentException("A barraca deve possuir um TipoBarraca associado.");
        }
    }

    /**
     * Retorna o identificador único.
     *
     * @return id da barraca
     */
    public Long getId() {
        return id;
    }

    /**
     * Define o identificador único (usado pelo repositório).
     *
     * @param id identificador gerado
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Retorna o nome da barraca.
     *
     * @return nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o nome da barraca.
     *
     * @param nome novo nome
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna a descrição da barraca.
     *
     * @return descrição
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Define a descrição da barraca.
     *
     * @param descricao nova descrição
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Retorna se a barraca está ativa.
     *
     * @return {@code true} se ativa
     */
    public Boolean getAtivo() {
        return ativo;
    }

    /**
     * Define o status de atividade da barraca.
     *
     * @param ativo {@code true} para ativa, {@code false} para inativa
     */
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    /**
     * Retorna o tipo de barraca associado.
     *
     * @return tipo de barraca
     */
    public TipoBarraca getTipoBarraca() {
        return tipoBarraca;
    }

    /**
     * Define o tipo de barraca associado.
     *
     * @param tipoBarraca tipo de barraca
     */
    public void setTipoBarraca(TipoBarraca tipoBarraca) {
        this.tipoBarraca = tipoBarraca;
    }

    /**
     * Representação textual no formato
     * {@code [id] nome | Tipo: X | Ativo: X | descricao}.
     *
     * @return string formatada
     */
    @Override
    public String toString() {
        String tipoNome = (tipoBarraca != null) ? tipoBarraca.getNome() : "N/A";
        return "[" + id + "] " + nome
                + " | Tipo: " + tipoNome
                + " | Ativo: " + ativo
                + " | " + descricao;
    }
}
