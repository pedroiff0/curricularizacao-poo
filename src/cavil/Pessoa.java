package cavil;

public abstract class Pessoa {
	
	private String nome;
	private String telefone;
	private String cpf;
	
	public Pessoa(String nome, String telefone, String cpf) {
		if(nome == null || nome.isBlank() || telefone == null || telefone.isBlank()) {
			throw new IllegalArgumentException("Os dados não podem ser nulos ou deixados em branco!");
		}
		
		if(cpf != null) {
			if(!validarCpf(cpf)) {
				throw new IllegalArgumentException("CPF inválido!");
			}
		}
		
		this.nome = nome;
		this.telefone = telefone;
		this.cpf = cpf;
	}
	
	public String getNome() {
		return nome;
	}
	
	public String getTelefone() {
		return telefone;
	}
	
	public String getCpf() {
		return cpf;
	}
	
	public void alterarContato(String nome, String telefone) {
		if(nome == null || nome.isBlank() || telefone == null || telefone.isBlank()) {
			throw new IllegalArgumentException("Os dados não podem ser nulos ou deixados em branco!");
		}
		
		this.nome = nome;
		this.telefone = telefone;
	}
	
	private boolean validarCpf(String cpf) {
		cpf = cpf.replace("-", "").replace(".", "");
		
		if(cpf.length() != 11) {
			return false;
		}
		
		boolean iguais = true;
		
		for(int i = 0; i < 11; i++) {
			if(cpf.charAt(i) != cpf.charAt(0)) {
				iguais = false;
				break;
			}
		}
		
		if(iguais) {
			return false;
		}
		
		
		int peso = 10;
		int soma = 0;
		
		for(int i = 0; i < 9; i++) {
			soma += peso * Character.getNumericValue(cpf.charAt(i));
			peso--;
		}
		
		int resto1 = soma % 11;
		int digito1 = 0;
		
		if(resto1 == 0 || resto1 == 1) {
			digito1 = 0;
		} else {
			digito1 = 11 - resto1;
		}
		
		if(digito1 != Character.getNumericValue(cpf.charAt(9))) {
			return false;
		}
		
		peso = 11;
		soma = 0;
		for(int i = 0; i < 10;  i++) {
			soma += peso * Character.getNumericValue(cpf.charAt(i));
			peso--;
		}
		
		int resto2 = soma % 11;
		int digito2 = 0;
		
		if(resto2 == 0 || resto2 == 1) {
			digito2 = 0;
		} else {
			digito2 = 11 - resto2;
		}
		if(digito2 != Character.getNumericValue(cpf.charAt(10))) {
			return false;
		}
		
		return true;
		
	}

}
