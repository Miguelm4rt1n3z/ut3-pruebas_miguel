package cuenta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {

    @Test
    void alIngresarElSaldoAumenta() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);
        cuenta.ingresar(50);
        assertEquals(150, cuenta.getSaldo());
    }
    @Test
    void alIngresarImporteNegativoFalla() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);

        assertThrows(IllegalArgumentException.class, () -> cuenta.ingresar(-50));

    }

    @Test
    void alRetirarElSaldoBaja() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);
        cuenta.retirar(50);
        assertEquals(50, cuenta.getSaldo());
    }
    @Test
    void alRetirarImporteNegativoFalla() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);

        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(-50));

    }

}