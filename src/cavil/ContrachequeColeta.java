package cavil;

import java.math.BigDecimal;

public class ContrachequeColeta {

    private final Contracheque contracheque;
    private final Coleta coleta;

    public ContrachequeColeta(Contracheque contracheque, Coleta coleta) throws DadoInvalidoException {
        if (contracheque == null) {
            throw new DadoInvalidoException("Dados Invalidos. O contracheque e obrigatorio.");
        }
        if (coleta == null) {
            throw new DadoInvalidoException("Dados Invalidos. A coleta e obrigatoria.");
        }
        if (coleta.getLitros() == null) {
            throw new DadoInvalidoException("Dados Invalidos. A coleta nao tem litros registrados.");
        }
        this.contracheque = contracheque;
        this.coleta = coleta;
    }

    public Contracheque getContracheque() {
        return contracheque;
    }

    public Coleta getColeta() {
        return coleta;
    }

    public BigDecimal getLitros() {
        return coleta.getLitros();
    }
}
