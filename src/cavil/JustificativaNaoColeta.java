package cavil;

import java.time.LocalDateTime;

public class JustificativaNaoColeta {
	private MotivoNaoColeta motivo;
	private String descricao;
	private LocalDateTime dataHora;

	public JustificativaNaoColeta(MotivoNaoColeta motivo, String descricao) throws DadoInvalidoException {
		
		if (motivo == null) 
		{
			throw new DadoInvalidoException("O Motivo é obrigatório");
		}
		
		if (motivo == MotivoNaoColeta.OUTRO && (descricao == null || descricao.isBlank()))
		{
			throw new DadoInvalidoException("A descrição é obrigatória quando o motivo fica em 'OUTRO'");
		}
		
		
		this.motivo = motivo;
		this.descricao = descricao;
		this.dataHora = LocalDateTime.now();
	}
	

	public MotivoNaoColeta getMotivo() {
		return motivo;
	}
	

	public String getDescricao() {
		return descricao;
	}
	

	public LocalDateTime getDataHora() {
		return dataHora;
	}
}
