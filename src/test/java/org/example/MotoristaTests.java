package org.example;

import org.junit.jupiter.api.Test;
import org.example.model.Motorista;

import static org.testng.AssertJUnit.assertEquals;

public class MotoristaTests {
    @Test
    void testCriacaoMotorista() {
        Motorista m = new Motorista();
        m.setNome("João");
        m.setCnh("123456789");


        assertEquals("João", m.getNome());
        assertEquals("123456789", m.getCnh());
    }
}
