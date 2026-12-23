package cavil;

import java.util.ArrayList;
import java.util.List;

public class Contracheque {

    private Cooperado cooperado;
    private PeriodoPagamento periodo;
    private List<ContrachequeColeta> itens;

    public Contracheque(Cooperado cooperado, PeriodoPagamento periodo) throws DadoInvalidoException {
        if (cooperado == null) {
            throw new DadoInvalidoException("O cooperado é obrigatório.");
        }
        if (periodo == null) {
            throw new DadoInvalidoException("O período de pagamento é obrigatório.");
        }
        this.cooperado = cooperado;
        this.periodo = periodo;
        this.itens = new ArrayList<>();
        cooperado.adicionarContracheque(this);
        periodo.adicionarContracheque(this);
    }

    public Cooperado getCooperado() {
        return cooperado;
    }

    public PeriodoPagamento getPeriodo() {
        return periodo;
    }

    public List<ContrachequeColeta> getItens() {
        return new ArrayList<>(itens);
    }
}
