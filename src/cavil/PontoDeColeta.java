package cavil;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * Local do tanque onde o leite é recolhido. Pertence a um {@link Cooperado}
 * e a uma {@link Linha}, que define a ordem de visita.
 *
 * @see Coleta
 */
public class PontoDeColeta {

    private static final Pattern UF_VALIDA = Pattern.compile("[A-Za-z]{2}");
    private static final int ORDEM_MINIMA = 1;
    private static final BigDecimal LATITUDE_MAXIMA = new BigDecimal("90");
    private static final BigDecimal LONGITUDE_MAXIMA = new BigDecimal("180");

    private final String codigo;
    private final String nome;
    private final String endereco;
    private final String municipio;
    private final String uf;
    private int ordem;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private boolean ativo;

    private final Cooperado cooperado;
    private final Linha linha;

    /**
     * Constrói um ponto de coleta ativo, sem latitude e longitude, e o registra
     * no cooperado e na linha informados.
     *
     * @param codigo    código do ponto
     * @param nome      nome do ponto
     * @param endereco  endereço do ponto
     * @param municipio município do ponto
     * @param uf        sigla do estado, com 2 letras
     * @param ordem     posição de visita na linha, a partir de 1
     * @param cooperado proprietário do ponto
     * @param linha     linha a que o ponto pertence
     * @throws DadoInvalidoException se o código ou o nome estiverem em branco,
     *                               se a UF não tiver 2 letras, se a ordem for
     *                               menor que 1 ou se o cooperado ou a linha
     *                               forem nulos
     */
    public PontoDeColeta(String codigo, String nome, String endereco, String municipio, String uf,
            int ordem, Cooperado cooperado, Linha linha) throws DadoInvalidoException {
        if (codigo == null || codigo.isBlank()) {
            throw new DadoInvalidoException("O código do ponto de coleta é obrigatório.");
        }
        if (nome == null || nome.isBlank()) {
            throw new DadoInvalidoException("O nome do ponto de coleta é obrigatório.");
        }
        if (uf == null || !UF_VALIDA.matcher(uf).matches()) {
            throw new DadoInvalidoException("A UF deve ter exatamente 2 letras.");
        }
        validarOrdem(ordem);
        if (cooperado == null) {
            throw new DadoInvalidoException("O cooperado do ponto de coleta é obrigatório.");
        }
        if (linha == null) {
            throw new DadoInvalidoException("A linha do ponto de coleta é obrigatória.");
        }

        this.codigo = codigo;
        this.nome = nome;
        this.endereco = endereco;
        this.municipio = municipio;
        this.uf = uf;
        this.ordem = ordem;
        this.ativo = true;
        this.cooperado = cooperado;
        this.linha = linha;

        cooperado.adicionarPonto(this);
        linha.adicionarPonto(this);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getUf() {
        return uf;
    }

    public int getOrdem() {
        return ordem;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public Cooperado getCooperado() {
        return cooperado;
    }

    public Linha getLinha() {
        return linha;
    }

    /**
     * Troca a posição de visita do ponto na linha.
     *
     * @param novaOrdem nova posição, a partir de 1
     * @throws DadoInvalidoException se a nova ordem for menor que 1
     */
    public void reordenar(int novaOrdem) throws DadoInvalidoException {
        validarOrdem(novaOrdem);
        this.ordem = novaOrdem;
    }

    /** Marca o ponto como inativo. Chamar de novo não tem efeito. */
    public void desativar() {
        this.ativo = false;
    }

    /**
     * Define a latitude do ponto.
     *
     * @param latitude latitude em graus, de -90 a 90; {@code null} para deixar vazia
     * @throws DadoInvalidoException se o valor estiver fora da faixa
     */
    public void setLatitude(BigDecimal latitude) throws DadoInvalidoException {
        validarFaixa(latitude, LATITUDE_MAXIMA, "latitude");
        this.latitude = latitude;
    }

    /**
     * Define a longitude do ponto.
     *
     * @param longitude longitude em graus, de -180 a 180; {@code null} para deixar vazia
     * @throws DadoInvalidoException se o valor estiver fora da faixa
     */
    public void setLongitude(BigDecimal longitude) throws DadoInvalidoException {
        validarFaixa(longitude, LONGITUDE_MAXIMA, "longitude");
        this.longitude = longitude;
    }

    private static void validarOrdem(int ordem) throws DadoInvalidoException {
        if (ordem < ORDEM_MINIMA) {
            throw new DadoInvalidoException("A ordem de visita deve ser maior ou igual a " + ORDEM_MINIMA + ".");
        }
    }

    private static void validarFaixa(BigDecimal valor, BigDecimal limite, String campo)
            throws DadoInvalidoException {
        if (valor != null && valor.abs().compareTo(limite) > 0) {
            throw new DadoInvalidoException("A " + campo + " deve estar entre -" + limite + " e " + limite + ".");
        }
    }
}
