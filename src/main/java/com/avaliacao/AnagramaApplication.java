package com.avaliacao;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.avaliacao.service.impl.AnagramaServiceImpl;

@SpringBootApplication
public class AnagramaApplication {

	public static void main(String[] args) throws Exception {
		
		AnagramaServiceImpl anagramaService = new AnagramaServiceImpl();
		List<String> entrada = List.of("a", "x", "c");
		anagramaService.gerarAnagramas(entrada);
		
		SpringApplication.run(AnagramaApplication.class, args);
	}

}
