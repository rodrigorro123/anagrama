package com.avaliacao.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.avaliacao.service.AnagramaService;

/**
 * 
 * @author Rodrigo Rodrigues
 * Classe responsavel por gerar Anagramas
 *
 */
public class AnagramaServiceImpl implements AnagramaService {

	/**
	 * Metodo principal e publico para chamada e geracao dos anagramas pela classe
	 */
	@Override
	public List<String> gerarAnagramas(List<String> entrada)  {
			List<String> anagramaGerado = new ArrayList<>();
			preCheck(entrada);//realiza validacao entrada

			gerarAnagrama("", entrada, anagramaGerado);//gera processo de construcao dos anagramas
			return anagramaGerado ;//retorna resultado
	}

	/**
	 * Metodo para realizar o checklist dos parametros de entrada
	 * @param entrada
	 * @throws Exception
	 */
	private static void preCheck(List<String> entrada) {
		// verifica se a entrada esta vazia
		if (entrada == null || entrada.size() == 0) {
			throw new IllegalArgumentException("Entrada vazia");
		}

		// verifica se a entrada possui algum item vazio
		if (entrada.stream().anyMatch(s -> s == null || s.isEmpty())) {
			throw new IllegalArgumentException("Valores da entrada contem valor nulo ou vazio");
		}

		// verifica se a entrada possui algum item diferente de letra
		if (entrada.stream().anyMatch(s -> !s.matches("[a-zA-Z]"))) {
			throw new IllegalArgumentException("Valores da entrada contem valores invalidos");
		}

	}

	/**
	 * Metodo recursivo para montagem do anagrama
	 * @param prefixo
	 * @param entrada
	 * @param anagramaGerado
	 */
	private static void gerarAnagrama(String prefixo, List<String> entrada, List<String> anagramaGerado) {
		
        if (entrada.isEmpty()) {        //quando acaba os itens na variavel entrada gerados na nova lista
            anagramaGerado.add(prefixo);//monta na variavel os anagramas gerados
        } else {
            for (int i = 0; i < entrada.size(); i++) {
                List<String> novaLista = new ArrayList<>(entrada);
                String letra = novaLista.remove(i); // remove a letra atual
                gerarAnagrama(prefixo + letra, novaLista, anagramaGerado); // adiciona string trabalhada e aciona a recursao
            }
        }
	}

}
