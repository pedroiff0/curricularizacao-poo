package cavil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PeriodoPagamento {

    private LocalDate inicio;
    private LocalDate fim;
    private BigDecimal valorLitro;
    private List<Contracheque> contracheques;

    public PeriodoPagamento(LocalDate inicio, LocalDate fim, BigDecimal valorLitro) throws DadoInvalidoException {
        if (inicio == null || fim == null) {
            throw new DadoInvalidoException("As datas de início e fim são obrigatórias.");
        }
        if (fim.isBefore(inicio)) {
            throw new DadoInvalidoException("A data de fim não pode ser anterior à data de início.");
        }
        if (valorLitro == null || valorLitro.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DadoInvalidoException("O valor do litro deve ser maior que zero.");
        }

        this.inicio = inicio;
        this.fim = fim;
        this.valorLitro = valorLitro;
        this.contracheques = new ArrayList<>();
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public LocalDate getFim() {
        return fim;
    }

    public BigDecimal getValorLitro() {
        return valorLitro;
    }

    public List<Contracheque> getContracheques() {
        return new ArrayList<>(contracheques);
    }

    public boolean contem(LocalDate data) {
        if (data == null) {
            return false;
        }
        return !data.isBefore(inicio) && !data.isAfter(fim);
    }

    public void adicionarContracheque(Contracheque c) throws DadoInvalidoException {
        if (c == null) {
            throw new DadoInvalidoException("O contracheque não pode ser nulo.");
        }
        if (!contracheques.contains(c)) {
            contracheques.add(c);
        }
    }
}