package cavil;

import java.util.ArrayList;
import java.util.List;



public class EmpresaTerceirizada {
	
	private String razaoSocial;
	private String cnpj;
	private boolean ativo;
	private List<Carreteiro> carreteiros;
	
public EmpresaTerceirizada (String razaoSocial, String cnpj) {

	this.ativo = true;
	this.carreteiros = new ArrayList<>();
	if (razaoSocial == null || razaoSocial.trim().isEmpty()) {
		throw new DadoInvalidoException("Razao Social invalida! (Preencha com caracteres válidos). ");
	}
	this.razaoSocial = razaoSocial;
	if (cnpj.trim().length() != 14) {
		throw new DadoInvalidoException("CNPJ invalido! (Preencha com 14 caracteres!). ");
	}
	this.cnpj = cnpj;
	
}

public void adicionarCarreteiro(Carreteiro c) {
	if(c != null && !carreteiros.contains(c)) {
	carreteiros.add(c);
	}
}

public void ativar() {
	ativo = true;
}

public void desativar() {
	ativo = false; 
}


}
