package com.avaliacao.service.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AnagramaServiceImplTest {

    private AnagramaServiceImpl service;

    @BeforeEach
    public void setup() {
    	//instaciar a classe a ser testada
        service = new AnagramaServiceImpl();
    }

    @Test
    public void testGerarAnagramas_Valido() throws Exception {
        List<String> entrada = Arrays.asList("x", "y", "z");
        List<String> resultado = service.gerarAnagramas(entrada);

        assertNotNull(resultado); //verificar se houve retorno
        assertEquals(6, resultado.size()); // verificar as entradas
        //validar o resultado esperado
        assertTrue(resultado.containsAll(Arrays.asList("xyz", "xzy", "yxz", "yzx", "zxy", "zyx")));
    }

    @Test
    public void testGerarAnagramas_Check_EntradaVazia() {
        List<String> entrada = Arrays.asList();
        //verificar excecao gerada
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            service.gerarAnagramas(entrada);
        });
        assertEquals("Entrada vazia", exception.getMessage());
    }

    @Test
    public void testGerarAnagramas_Check_NuloOuVazio() {
        List<String> entrada = Arrays.asList("a", "", "c");
      //verificar excecao gerada
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            service.gerarAnagramas(entrada);
        });
        assertEquals("Valores da entrada contem valor nulo ou vazio", exception.getMessage());
    }

    @Test
    public void testGerarAnagramas_Check_ValoresInvalidos() {
        List<String> entrada = Arrays.asList("a", "1", "c");
      //verificar excecao gerada
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            service.gerarAnagramas(entrada);
        });
        assertEquals("Valores da entrada contem valores invalidos", exception.getMessage());
    }
 
}
