package cavil;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Coleta {

    private PontoDeColeta ponto;
    private Carreteiro carreteiro;
    private Socorro socorro;
    private Analise analise;
    private JustificativaNaoColeta justificativa;

    private LocalDateTime dataHoraCampo;
    private LocalDateTime finalizadoEm;
    private BigDecimal litros;
    private BigDecimal leituraRegua;
    private BigDecimal temperaturaCelsius;
    private Boolean alizarolConforme;

    private String fotoAlizarolUrl;
    private String fotoReguaUrl;
    private String codigoAmostra;
    private String codigoLacre;
    private String observacao;
    private String responsavelNoLocal;

    private SituacaoColeta situacao;

    public Coleta(PontoDeColeta ponto) throws DadoInvalidoException {
        if (ponto == null) {
            throw new DadoInvalidoException("O ponto de coleta é obrigatório.");
        }

        this.ponto = ponto;
        this.situacao = SituacaoColeta.INFORMADA;
    }

    public PontoDeColeta getPonto() {
        return ponto;
    }

    public Carreteiro getCarreteiro() {
        return carreteiro;
    }

    public Socorro getSocorro() {
        return socorro;
    }

    public Analise getAnalise() {
        return analise;
    }

    public JustificativaNaoColeta getJustificativa() {
        return justificativa;
    }

    public LocalDateTime getDataHoraCampo() {
        return dataHoraCampo;
    }

    public LocalDateTime getFinalizadoEm() {
        return finalizadoEm;
    }

    public BigDecimal getLitros() {
        return litros;
    }

    public BigDecimal getLeituraRegua() {
        return leituraRegua;
    }

    public BigDecimal getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public Boolean getAlizarolConforme() {
        return alizarolConforme;
    }

    public String getFotoAlizarolUrl() {
        return fotoAlizarolUrl;
    }

    public String getFotoReguaUrl() {
        return fotoReguaUrl;
    }

    public String getCodigoAmostra() {
        return codigoAmostra;
    }

    public String getCodigoLacre() {
        return codigoLacre;
    }

    public String getObservacao() {
        return observacao;
    }

    public String getResponsavelNoLocal() {
        return responsavelNoLocal;
    }

    public SituacaoColeta getSituacao() {
        return situacao;
    }

    public void setTemperaturaCelsius(BigDecimal temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public void setFotoReguaUrl(String fotoReguaUrl) {
        this.fotoReguaUrl = fotoReguaUrl;
    }

    public void setCodigoAmostra(String codigoAmostra) {
        this.codigoAmostra = codigoAmostra;
    }

    public void setCodigoLacre(String codigoLacre) {
        this.codigoLacre = codigoLacre;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public void setResponsavelNoLocal(String responsavelNoLocal) {
        this.responsavelNoLocal = responsavelNoLocal;
    }
}