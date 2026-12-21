package cavil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Trajeto que agrupa pontos de coleta de leite em uma ordem de visita.
 */
public class Linha {

    private final String codigo;
    private final String nome;
    private final String cor;
    private boolean ativo;

    private final List<PontoDeColeta> pontos;

    /**
     * Constrói uma linha ativa e sem pontos de coleta.
     *
     * @param codigo código identificador da linha
     * @param nome   nome da linha
     * @param cor    cor de identificação da linha
     * @throws DadoInvalidoException se o código, o nome ou a cor estiverem nulos ou em branco
     */
    public Linha(String codigo, String nome, String cor) throws DadoInvalidoException {
        if (codigo == null || codigo.isBlank()) {
            throw new DadoInvalidoException("O código da linha é obrigatório.");
        }
        if (nome == null || nome.isBlank()) {
            throw new DadoInvalidoException("O nome da linha é obrigatório.");
        }
        if (cor == null || cor.isBlank()) {
            throw new DadoInvalidoException("A cor da linha é obrigatória.");
        }

        this.codigo = codigo;
        this.nome = nome;
        this.cor = cor;
        this.ativo = true;
        this.pontos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    public boolean isAtivo() {
        return ativo;
    }

    /**
     * Devolve uma cópia da lista de pontos da linha.
     *
     * @return cópia da lista de pontos
     */
    public List<PontoDeColeta> getPontos() {
        return new ArrayList<>(pontos);
    }

    /**
     * Inclui o ponto na linha, sem permitir repetição.
     *
     * @param ponto ponto de coleta a ser adicionado
     * @throws DadoInvalidoException se o ponto for nulo
     */
    public void adicionarPonto(PontoDeColeta ponto) throws DadoInvalidoException {
        if (ponto == null) {
            throw new DadoInvalidoException("O ponto de coleta não pode ser nulo.");
        }
        if (!pontos.contains(ponto)) {
            pontos.add(ponto);
        }
    }

    /**
     * Retira o ponto da linha.
     *
     * @param ponto ponto de coleta a ser removido
     */
    public void removerPonto(PontoDeColeta ponto) {
        pontos.remove(ponto);
    }

    /**
     * Devolve uma cópia da lista de pontos ordenada pela {@code ordem} de visita.
     *
     * @return lista ordenada por ordem crescente
     */
    public List<PontoDeColeta> pontosEmOrdem() {
        List<PontoDeColeta> ordenados = new ArrayList<>(pontos);
        ordenados.sort(Comparator.comparingInt(PontoDeColeta::getOrdem));
        return ordenados;
    }
}
