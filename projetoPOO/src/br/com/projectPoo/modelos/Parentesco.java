package br.com.projectPoo.modelos;

import br.com.projectPoo.excecoes.ParentescoInvalidoException;

public enum Parentesco {
    PAI,
    MAE,
    FILHO,
    FILHA,
    AVO,
    CONJUGE,
    OUTROS;
	
	public static Parentesco ParaStrng (String valor) throws ParentescoInvalidoException {
	        try {
	            return Parentesco.valueOf(valor.toUpperCase());
	        } catch (IllegalArgumentException e) {
	            throw new ParentescoInvalidoException("Parentesco inválido: " + valor + "\n Valores válidos: PAI, MAE, FILHO, FILHA, AVO, CONJUGE, OUTROS.");
	        }
	    }
}
