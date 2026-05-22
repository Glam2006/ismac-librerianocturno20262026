package com.distribuida;

import com.distribuida.model.Cliente;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibreriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibreriaApplication.class, args);
		System.out.println("HOLA MUNDO DESDE SPRING BOOT!!..........");
		Cliente cliente = new Cliente(
				1
				,"1755540091"
				,"Gustavo"
				,"Andrade"
				,"Cumbaya"
				,"0979308794"
				,"gustavoa@tecnologicoismac.edu.ec"
		);

	System.out.println(cliente.toString());

	}

}
