package cavil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cooperado extends Pessoa {

	private static final int LIMITE_DE_ADVERTENCIAS = 3;

	private String matricula;
	private LocalDateTime cadastradoEm;
	private LocalDate desligadoEm;
	private List<PontoDeColeta> pontos;
	private List<Advertencia> advertencias;
	private List<Contracheque> contracheques;

	public Cooperado(String nome, String telefone, String cpf, String matricula) {
		super(nome, telefone, cpf);
		if (matricula == null || matricula.isBlank()) {
			throw new IllegalArgumentException("Matrícula inválida");
		}
		this.matricula = matricula;
		this.cadastradoEm = LocalDateTime.now();
		this.pontos = new ArrayList<>();
		this.advertencias = new ArrayList<>();
		this.contracheques = new ArrayList<>();
	}

	public String getMatricula() {
		return matricula;
	}

	public LocalDateTime getCadastradoEm() {
		return cadastradoEm;
	}

	public LocalDate getDesligadoEm() {
		return desligadoEm;
	}

	public List<PontoDeColeta> getPontos() {
		List<PontoDeColeta> copia = new ArrayList<>();
		for (PontoDeColeta ponto : pontos) {
			copia.add(ponto);
		}
		return copia;
	}

	public List<Advertencia> getAdvertencias() {
		List<Advertencia> copia = new ArrayList<>();
		for (Advertencia advertencia : advertencias) {
			copia.add(advertencia);
		}
		return copia;
	}

	public List<Contracheque> getContracheques() {
		List<Contracheque> copia = new ArrayList<>();
		for (Contracheque contracheque : contracheques) {
			copia.add(contracheque);
		}
		return copia;
	}

	public int getQuantidadeDeAdvertencias() {
		return advertencias.size();
	}

	public boolean isAtivo() {
		return desligadoEm == null;
	}

	public void adicionarPonto(PontoDeColeta ponto) {
		if (ponto == null) {
			throw new IllegalArgumentException("Ponto inválido");
		}
		if (!pontos.contains(ponto)) {
			pontos.add(ponto);
		}
	}

	public void adicionarContracheque(Contracheque contracheque) {
		if (contracheque == null) {
			throw new IllegalArgumentException("Contracheque inválido");
		}
		contracheques.add(contracheque);
	}

	public Advertencia advertir(MotivoAdvertencia motivo, String descricao, String responsavel, Coleta coleta)
			throws DadoInvalidoException, OperacaoNaoPermitidaException {
		if (!isAtivo()) {
			throw new OperacaoNaoPermitidaException("O cooperado já foi desligado e não pode ser advertido.");
		}

		// O construtor valida os dados: se algo for inválido, nada é guardado.
		Advertencia advertencia = new Advertencia(this, advertencias.size() + 1, motivo, descricao, responsavel,
				coleta);
		advertencias.add(advertencia);

		if (advertencias.size() == LIMITE_DE_ADVERTENCIAS) {
			desligar(LocalDate.now());
		}
		return advertencia;
	}

	public void desligar(LocalDate data) throws DadoInvalidoException, OperacaoNaoPermitidaException {
		if (!isAtivo()) {
			throw new OperacaoNaoPermitidaException("O cooperado já foi desligado.");
		}
		if (data == null) {
			throw new DadoInvalidoException("Informe a data do desligamento.");
		}
		this.desligadoEm = data;
	}

}
