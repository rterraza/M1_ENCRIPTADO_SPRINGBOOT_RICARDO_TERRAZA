package com.rterraza.ENCRIPTADO;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.ComponentScan;
import encriptado.service_handlers.EncriptadoService;

@ComponentScan("encriptado.factories")
public class InicioCommandLineRunner implements CommandLineRunner {


	@Autowired
    EncriptadoService enigma;
	public void run(String... args) throws Exception {
        
		separador("*** MENSAJES ENCRIPTADOS ***");
	
		final String claveParcial = "-JAVA@12@2025";
		
	    Scanner scanner = new Scanner(System.in);
	
	    System.out.print("Introduce mensaje: ");
	    String mensajeEntrado = scanner.nextLine();	
	    String mensajeCodificado = enigma.codificar(mensajeEntrado);
		
	    System.out.println("\n\t\tMensaje CODIFICADO: " + mensajeCodificado);
	    
	    pausa(3000);
	    
		System.out.print("\nIntroduce la clave secreta (3 primeros dígitos): ");
		String claveSecreta3dig = scanner.nextLine();	
		
		String mensajeDecodificado = enigma.decodificar(mensajeCodificado, claveSecreta3dig + claveParcial);
		
		if (mensajeDecodificado != null) {
			System.out.println("\n\t\tMensaje DECDIFICADO: " + enigma.decodificar(mensajeCodificado, claveSecreta3dig + claveParcial));	
		}
		
		separador("*** FIN MENSAJES ENCRIPTADOS ***");
		
		scanner.close();
	}	
	
    private void pausa(int tiempo) {
        
        final long retardo = tiempo;
        
        try {
        	Thread.sleep(retardo);
        } catch(InterruptedException ie) {
        	System.out.println("Error en la pausa ... " + ie);
        }      	
    }
    
    private void separador(String titulo) {
		System.out.println("\n------------------------------------------------------------");
		System.out.println("\t\t" + titulo);
		System.out.println("------------------------------------------------------------\n");		
    }
}







