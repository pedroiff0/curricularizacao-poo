package cavil;

import java.time.LocalDateTime;

public class Advertencia {
	private final Cooperado cooperado;
	private final int numero;
	private final MotivoAdvertencia motivo;
	private final String descricao;
	private final String responsavel;
	private final Coleta coleta;
	private final LocalDateTime emitidaEm;

	public Advertencia(Cooperado cooperado, int numero, MotivoAdvertencia motivo,
			String descricao, String responsavel, Coleta coleta) throws DadoInvalidoException {
		if (cooperado == null) {
			throw new DadoInvalidoException("Informe o cooperado advertido.");
		}
		if (numero < 1 || numero > 3) {
			throw new DadoInvalidoException("O número da advertência deve estar entre 1 e 3.");
		}
		if (motivo == null) {
			throw new DadoInvalidoException("Informe o motivo da advertência.");
		}
		if (descricao == null || descricao.isBlank()) {
			throw new DadoInvalidoException("Informe a descrição da ocorrência.");
		}
		if (responsavel == null || responsavel.isBlank()) {
			throw new DadoInvalidoException("Informe o responsável pela advertência.");
		}

		this.cooperado = cooperado;
		this.numero = numero;
		this.motivo = motivo;
		this.descricao = descricao;
		this.responsavel = responsavel;
		this.coleta = coleta;
		this.emitidaEm = LocalDateTime.now();
	}

	public Cooperado getCooperado() {
		return cooperado;
	}

	public int getNumero() {
		return numero;
	}

	public MotivoAdvertencia getMotivo() {
		return motivo;
	}

	public String getDescricao() {
		return descricao;
	}

	public String getResponsavel() {
		return responsavel;
	}

	public Coleta getColeta() {
		return coleta;
	}

	public LocalDateTime getEmitidaEm() {
		return emitidaEm;
	}
}
