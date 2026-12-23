package cavil;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Analise {

    private LocalDateTime dataHora;
    private boolean alizarolLaboratorio;
    private BigDecimal litrosConferidos;
    private String observacao;
    private Coleta coleta;

    public Analise(Coleta coleta, boolean alizarolLaboratorio, BigDecimal litrosConferidos, String observacao)
            throws DadoInvalidoException {
        if (coleta == null) {
            throw new DadoInvalidoException("A coleta e obrigatoria para registrar a analise");
        }
        if (litrosConferidos == null || litrosConferidos.compareTo(BigDecimal.ZERO) < 0) {
            throw new DadoInvalidoException("Os litros conferidos nao podem ser nulos ou negativos");
        }

        this.coleta = coleta;
        this.alizarolLaboratorio = alizarolLaboratorio;
        this.litrosConferidos = litrosConferidos;
        this.observacao = observacao;
        this.dataHora = LocalDateTime.now();
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public boolean isAlizarolLaboratorio() {
        return alizarolLaboratorio;
    }

    public BigDecimal getLitrosConferidos() {
        return litrosConferidos;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Coleta getColeta() {
        return coleta;
    }

    @Override
    public String toString() {
        return "Analise [dataHora=" + dataHora + ", alizarolLaboratorio=" + alizarolLaboratorio
                + ", litrosConferidos=" + litrosConferidos + "]";
    }
}
