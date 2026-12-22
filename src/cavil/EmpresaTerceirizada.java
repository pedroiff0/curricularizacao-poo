package cavil;

import java.util.ArrayList;
import java.util.List;

public class EmpresaTerceirizada {

	private String razaoSocial;
	private String cnpj;
	private boolean ativo;
	private List<Carreteiro> carreteiros;

	public EmpresaTerceirizada(String razaoSocial, String cnpj) {

		if (razaoSocial == null || razaoSocial.trim().isEmpty()) {
			throw new DadoInvalidoException("Razão social inválida! (Preencha com caracteres válidos).");
		}

		if (cnpj == null || !cnpj.trim().matches("\\d{14}")) {
			throw new DadoInvalidoException("CNPJ inválido! (Informe exatamente 14 dígitos, somente números).");
		}

		this.razaoSocial = razaoSocial.trim();
		this.cnpj = cnpj.trim();

		this.ativo = true;
		this.carreteiros = new ArrayList<>();
	}

	public void adicionarCarreteiro(Carreteiro c) {
		if (c != null && !carreteiros.contains(c)) {
			carreteiros.add(c);
		}
	}

	public void ativar() {
		this.ativo = true; 
	}

	public void desativar() {
		this.ativo = false; 
	}
}
