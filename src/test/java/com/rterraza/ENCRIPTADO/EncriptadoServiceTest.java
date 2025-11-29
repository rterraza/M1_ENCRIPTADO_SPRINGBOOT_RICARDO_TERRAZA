package com.rterraza.ENCRIPTADO;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;


import encriptado.factories.FactoryBean;
import encriptado.service_handlers.Codec;
import encriptado.service_handlers.EncriptadoService;
import encriptado.services_implement.EncriptadoServiceImplement;

//@SpringBootTest
//@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EncriptadoServiceTest {
	
	private static int contador = 0;		
	private EncriptadoService encriptadoService;
	
	@BeforeEach
	public void inicioTest() {
		
		Codec codec = new FactoryBean().new CodecImplement();

		encriptadoService = new EncriptadoServiceImplement(codec);
		
		System.out.print("\n-----------------------------------------------------------------------\n");
		
		System.out.println("\nNUEVO OBJETO encriptadoServiceImplement (" + ++contador + ")" + 
								" --> " + encriptadoService.hashCode() + "\n");
	}
	
	@AfterEach
	public void finTest() {
		System.out.print("\n-----------------------------------------------------------------------\n\n\n");
	}
	
	
	/*
	/private EncriptadoServiceImplement  EncriptadoService;
	
	@Mock
	Codec codec = new FactoryBean().new CodecImplement();

    @InjectMocks
    EncriptadoService = new EncriptadoServiceImplement(codec);
    */
	

	@Test
	@Order(1)
	public void test1() {
		
		String mensajeEsperado = "Hola";
		
		String  mensajeCodificado = encriptadoService.codificar(mensajeEsperado);

		String  mensajeObtenido = encriptadoService.decodificar(mensajeCodificado,"VCG-JAVA@12@2025");

		assertEquals(mensajeEsperado, mensajeObtenido);
		
		System.out.println("test1- OK");
	}
	
	@Test
	@Order(2)
	public void test2() {
		final String mensaje = "Mensaje";
		assertNotNull(encriptadoService.codificar(mensaje));
		assertInstanceOf(String.class, encriptadoService.codificar(mensaje));
		System.out.println(" encriptadoServiceCodificarDevolucionTest(string) - OK");	
		
		
	}

	@Test
	@Order(3)
	public void test3() {
		final String mensaje = "Mensaje";
		assertNotNull(encriptadoService.decodificar(encriptadoService.codificar(mensaje),"VCG-JAVA@12@2025"));
		assertInstanceOf(String.class, encriptadoService.codificar(mensaje));
		System.out.println(" encriptadoServiceDecodificarDevolucionTest(string) - OK");	
	}
	
	
	@Test
	@Order(3)
	public void pruebaTrueFalseTest() {
		final boolean sino = true;
		System.out.println("PROBANDO pruebaTrueFalseTest(" + sino + ") \n");
		assertTrue(sino);
		System.out.println("pruebaTrueFalseTest(boolean) OK");	
	}
	
}

	