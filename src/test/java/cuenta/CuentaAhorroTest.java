package cuenta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {

    @Test
    void alIngresarElSaldoAumenta() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);   // Preparar
        cuenta.ingresar(50);                                    // Actuar
        assertEquals(150, cuenta.getSaldo());                   // Comprobar
    }

    @Test
    void noPuedoIngresarImporteNegativo() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);   // Preparar
        assertThrows(IllegalArgumentException.class, () -> cuenta.ingresar(-50));
    }

    @Test
    void noPuedoRetirarImporteNegativo() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);   // Preparar
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(-100));
    }

    @Test
    void noPuedoRetirarMasDineroQueDisponible() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);   // Preparar
        assertFalse(cuenta.retirar(100.1));// testing
    }

    @Test
    void creoCuentaConSaldoNegativo() {
        //CuentaAhorro cuenta = new CuentaAhorro("Lucía", -100);   // Preparar
        assertThrows(IllegalArgumentException.class, () -> new CuentaAhorro("Lucía", -100));
    }
}