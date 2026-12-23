package cavil;
import java.util.*;
import java.time.LocalDateTime;

public class Socorro {
	private LocalDateTime solicitadoEm;
	private String motivo;
	private List<Coleta> coletas;
	private Carreteiro solicitante;
	private Carreteiro substituto;
	
	public Socorro(Carreteiro solicitante, Carreteiro substituto, String motivo) throws DadoInvalidoException,OperacaoNaoPermitidaException  {
		if(solicitante == substituto) {
			throw new DadoInvalidoException("solicitante é igual ao substituto");
		}
		if(solicitante == null) {
			throw new DadoInvalidoException("solicitante obrigatório!");
		}
		if(substituto == null) {
			throw new DadoInvalidoException("substituto obrigatório!");
		}
		if(motivo == null || motivo.trim().isEmpty()) {
			throw new DadoInvalidoException("motivo necessário!");
		}
		if(!substituto.isAtivo()) {
			throw new OperacaoNaoPermitidaException("substituto inativo!");
		}
		this.solicitante = solicitante;
		this.substituto = substituto;
		this.motivo = motivo;
		this.solicitadoEm = LocalDateTime.now();
		coletas = new ArrayList<>();
		solicitante.adicionarSocorro(this);
		substituto.adicionarSocorro(this);
			
	}
	
	public void adicionarColeta(Coleta coleta) throws OperacaoNaoPermitidaException {
		if (!solicitante.getColetas().contains(coleta)) {
        throw new OperacaoNaoPermitidaException("A coleta não está na lista do solicitante");
		}
		if (coleta.getSituacao() != SituacaoColeta.INFORMADA) {
        throw new OperacaoNaoPermitidaException("A coleta não está informada");
		}
		if (!coletas.contains(coleta)) {
        coletas.add(coleta);
		}
	}
	
	public LocalDateTime getSolicitadoEm() {
	    return solicitadoEm;
	}

	public String getMotivo() {
	    return motivo;
	}

	public Carreteiro getSolicitante() {
	    return solicitante;
	}

	public Carreteiro getSubstituto() {
	    return substituto;
	}

	public List<Coleta> getColetas() {
	    return new ArrayList<>(coletas);
	}
	
	
	
}
