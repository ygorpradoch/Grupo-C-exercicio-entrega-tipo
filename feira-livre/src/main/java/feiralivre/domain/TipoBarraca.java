package feiralivre.domain;
public class TipoBarraca {

    /** Identificador único gerado pelo repositório. */
    private Long id;

    /** Nome do tipo de barraca (obrigatório, não vazio). */
    private String nome;

    /** Descrição opcional do tipo de barraca. */
    private String descricao;

    /**
     * Construtor padrão exigido pelo Jackson para desserialização JSON.
     */
    public TipoBarraca() {}

    /**
     * Construtor completo. Executa a validação dos campos ao instanciar.
     *
     * @param id        identificador único (pode ser {@code null} antes da persistência)
     * @param nome      nome do tipo de barraca; não pode ser nulo nem vazio
     * @param descricao descrição do tipo de barraca
     * @throws IllegalArgumentException se {@code nome} for nulo ou vazio
     */
    public TipoBarraca(Long id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        validar();
    }

    /**
     * Valida as regras de negócio da entidade.
     *
     * @throws IllegalArgumentException se o nome for nulo ou vazio
     */
    private void validar() {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do TipoBarraca é obrigatório e não pode ser vazio.");
        }
    }

    /**
     * Retorna o identificador único.
     *
     * @return id do tipo de barraca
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
     * Retorna o nome do tipo de barraca.
     *
     * @return nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o nome do tipo de barraca.
     *
     * @param nome novo nome
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna a descrição do tipo de barraca.
     *
     * @return descrição
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Define a descrição do tipo de barraca.
     *
     * @param descricao nova descrição
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Representação textual no formato {@code [id] nome — descricao}.
     *
     * @return string formatada
     */
    @Override
    public String toString() {
        return "[" + id + "] " + nome + " — " + descricao;
    }
}
