package gimnasio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SocioTest {
    @Test
    void devuelveBienNombre() {
    Socio manuel = new Socio("+34 XXX XX XX XX", "Manuel", true);
    assertEquals("Manuel", manuel.getNombre());
    }
    @Test
    void devuelveBienNumero() {
        Socio miguel = new Socio("+34 XXX XX XX XX", "Manuel", true);
        assertEquals("+34 XXX XX XX XX", miguel.getNumero());
    }
    @Test
    void devuelveBienCuota() {
        Socio miguel = new Socio("+34 XXX XX XX XX", "Manuel", true);
        assertEquals(true, miguel.tieneCuotaAlDia());
    }
    @Test
    void pagaCuota() {
        Socio miguel = new Socio("+34 XXX XX XX XX", "Manuel", false);
        miguel.pagarCuota();
        assertEquals(true, miguel.tieneCuotaAlDia());
    }
}