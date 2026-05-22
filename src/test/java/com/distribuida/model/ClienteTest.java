package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class ClienteTest {

    private Cliente cliente;

    @BeforeEach
    public void setUp(){
        cliente = new Cliente(
                1,
                "1755540091",
                "Erika",
                "Quilumba",
                "Quito",
                "0979308794",
                "equilumba@tecnologicoismac.edu.ec"
        );
    }
    @Test
    public void testClienteConstructorAndGetters(){
        assertAll("Puebas Unitarias - Constructor y Getters - Cliente",
                () -> assertEquals(1, cliente.getIdCliente()),
                () -> assertEquals("1755540091", cliente.getCedula()),
                () -> assertEquals("Erika", cliente.getNombre()),
                () -> assertEquals("Quilumba", cliente.getApellido()),
                () -> assertEquals("Quito", cliente.getDireccion()),
                () -> assertEquals("0979308794", cliente.getTelefono()),
                () -> assertEquals("equilumba@tecnologicoismac.edu.ec", cliente.getCorreo())
        );
        System.out.println(cliente.toString());
    }

    @Test
    public void testClienteSetters(){
        cliente.setIdCliente(2);
        cliente.setCedula("1755540091");
        cliente.setNombre("Erika");
        cliente.setApellido("Quilumba");
        cliente.setDireccion("Quito");
        cliente.setTelefono("0979308794");
        cliente.setCorreo("equilumba@tecnologicoismac.edu.ec");

        assertAll("Puebas Unitarias - Setters - Cliente",
                () -> assertEquals(2, cliente.getIdCliente()),
                () -> assertEquals("1755540091", cliente.getCedula()),
                () -> assertEquals("Erika", cliente.getNombre()),
                () -> assertEquals("Quilumba", cliente.getApellido()),
                () -> assertEquals("Quito", cliente.getDireccion()),
                () -> assertEquals("0979308794", cliente.getTelefono()),
                () -> assertEquals("equilumba@tecnologicoismac.edu.ec", cliente.getCorreo())
        );
        System.out.println(cliente.toString());
    }

    @Test
    public void testClienteToString(){
    String str = cliente.toString();
    assertAll("Validad datos de cliente con toString",
            () ->assertTrue(str.contains("1")),
            () ->assertTrue(str.contains("1755540091")),
            () ->assertTrue(str.contains("Erika")),
            () ->assertTrue(str.contains("Quilumba")),
            () ->assertTrue(str.contains("Quito")),
            () ->assertTrue(str.contains("0979308794")),
            () ->assertTrue(str.contains("equilumba@tecnologicoismac.edu.ec"))
        );
    }
}
