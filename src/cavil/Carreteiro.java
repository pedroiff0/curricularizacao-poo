package cavil;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa o carreteiro, motorista vinculado a uma
 * {@link EmpresaTerceirizada} e responsável pela coleta do leite nos pontos
 * de coleta.
 * <p>
 * Um carreteiro inativo não pode receber novas coletas.
 *
 * @see Pessoa
 * @see Coleta
 * @see Socorro
 */
public class Carreteiro extends Pessoa {

    private String codigo;
    private String cnh;
    private boolean ativo;
    private LocalDateTime cadastradoEm;

    private EmpresaTerceirizada empresa;
    private List<Coleta> coletas;
    private List<Socorro> socorros;

    /**
     * Constrói um carreteiro ativo, sem CNH cadastrada, e o vincula à
     * empresa informada.
     *
     * @param nome     nome completo do carreteiro
     * @param telefone telefone para contato
     * @param cpf      CPF com 11 dígitos; pode ser {@code null}
     * @param codigo   código de identificação do carreteiro na cooperativa
     * @param empresa  empresa terceirizada à qual o carreteiro está vinculado
     * @throws DadoInvalidoException se o código for nulo ou vazio, se a
     *                               empresa for nula ou se os dados pessoais
     *                               forem inválidos
     */
    public Carreteiro(String nome, String telefone, String cpf, String codigo,
            EmpresaTerceirizada empresa) throws DadoInvalidoException {
        super(nome, telefone, cpf);

        if (codigo == null || codigo.isBlank()) {
            throw new DadoInvalidoException(
                    "O código do carreteiro é obrigatório.");
        }
        if (empresa == null) {
            throw new DadoInvalidoException(
                    "A empresa terceirizada é obrigatória.");
        }

        this.codigo = codigo;
        this.cnh = null;
        this.ativo = true;
        this.cadastradoEm = LocalDateTime.now();
        this.empresa = empresa;
        this.coletas = new ArrayList<>();
        this.socorros = new ArrayList<>();

        empresa.adicionarCarreteiro(this);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public LocalDateTime getCadastradoEm() {
        return cadastradoEm;
    }

    public EmpresaTerceirizada getEmpresa() {
        return empresa;
    }

    /**
     * Retorna as coletas atribuídas ao carreteiro.
     *
     * @return cópia da lista de coletas; alterações na cópia não afetam o
     *         carreteiro
     */
    public List<Coleta> getColetas() {
        return new ArrayList<>(coletas);
    }

    /**
     * Retorna os socorros dos quais o carreteiro participou.
     *
     * @return cópia da lista de socorros; alterações na cópia não afetam o
     *         carreteiro
     */
    public List<Socorro> getSocorros() {
        return new ArrayList<>(socorros);
    }

    public void ativar() {
        this.ativo = true;
    }

    public void desativar() {
        this.ativo = false;
    }

    /**
     * Atribui uma coleta ao carreteiro. Coletas já atribuídas são ignoradas.
     *
     * @param coleta coleta a ser atribuída
     * @throws OperacaoNaoPermitidaException se o carreteiro estiver inativo
     */
    public void adicionarColeta(Coleta coleta)
            throws OperacaoNaoPermitidaException {
        if (!ativo) {
            throw new OperacaoNaoPermitidaException(
                    "Carreteiro inativo não pode receber coletas.");
        }
        if (coleta != null && !coletas.contains(coleta)) {
            coletas.add(coleta);
        }
    }

    /**
     * Remove uma coleta do carreteiro, caso esteja atribuída a ele.
     * Utilizado na transferência de coletas durante um socorro.
     *
     * @param coleta coleta a ser removida
     */
    public void removerColeta(Coleta coleta) {
        coletas.remove(coleta);
    }

    /**
     * Registra a participação do carreteiro em um socorro, como solicitante
     * ou substituto. Socorros já registrados são ignorados.
     *
     * @param socorro socorro a ser registrado
     */
    public void adicionarSocorro(Socorro socorro) {
        if (socorro != null && !socorros.contains(socorro)) {
            socorros.add(socorro);
        }
    }
}
