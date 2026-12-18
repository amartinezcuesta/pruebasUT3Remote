package gimnasio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {

    @Test
    @DisplayName("Un socio con la cuota al día entra si hay plaza")
    void socioConCuotaAlDiaEntra() {
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 2);   // Preparar
        Socio lucia = new Socio("S-001", "Lucía", true);

        boolean inscrito = spinning.inscribir(lucia);                // Actuar

        assertTrue(inscrito);                                        // Comprobar
        assertEquals(1, spinning.plazasLibres());
    }

    @Test
    @DisplayName("Un socio se registra bien")
    void socioSeRegistra() {
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 2);   // Preparar
        Socio lucia = new Socio("S-001", "Lucía", true);

        boolean inscrito = spinning.inscribir(lucia);                // Actuar

        assertTrue(inscrito);                                        // Comprobar
    }
}