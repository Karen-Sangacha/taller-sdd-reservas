package reservas;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CancelarTest {

    private ServicioReservas servicio;
    private final LocalDateTime inicio =
            LocalDateTime.of(2026, 12, 22, 10, 0);

    @Before
    public void setUp() {
        servicio = new ServicioReservas();
    }

    @Test
    public void cancelarReservaATiempo() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("Aaron", "LAB-1", inicio, 1);
        servicio.reservar("Aaron", "LAB-2", inicio.plusHours(2), 1);

        LocalDateTime ahora = inicio.minusHours(2);

        servicio.cancelar(reserva.getId(), "Aaron", ahora);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("Aaron").size());

        // Verificar que el estudiante recuperó su cupo.
        servicio.reservar("Aaron", "LAB-1", inicio, 1);
        assertEquals(2, servicio.reservasDe("Aaron").size());
    }

    @Test
    public void cancelarReservaExactamenteUnaHoraAntes() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("Aaron", "LAB-1", inicio, 1);
        LocalDateTime ahora = inicio.minusHours(1);

        servicio.cancelar(reserva.getId(), "Aaron", ahora);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertTrue(servicio.reservasDe("Aaron").isEmpty());
    }

    @Test
    public void rechazarCancelacionTardia() {
        // Verifica: CA-07
        Reserva reserva = servicio.reservar("Aaron", "LAB-1", inicio, 1);
        LocalDateTime ahora = inicio.minusMinutes(59);

        try {
            servicio.cancelar(reserva.getId(), "Aaron", ahora);
            fail("Se esperaba IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals(
                    "Solo se puede cancelar con al menos 1 hora de anticipación",
                    e.getMessage()
            );
        }

        assertNotNull(servicio.buscar(reserva.getId()));
        assertFalse(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("Aaron").size());
    }

    @Test
    public void rechazarCancelacionDeOtraPersona() {
        // Verifica: CA-08
        Reserva reserva = servicio.reservar("Karen", "LAB-1", inicio, 1);
        LocalDateTime ahora = inicio.minusHours(2);

        try {
            servicio.cancelar(reserva.getId(), "Aaron", ahora);
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(
                    "Solo quien hizo la reserva puede cancelarla",
                    e.getMessage()
            );
        }

        assertNotNull(servicio.buscar(reserva.getId()));
        assertFalse(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("Karen").size());
    }

    @Test
    public void rechazarCancelacionDeReservaInexistente() {
        // Verifica: CA-09
        LocalDateTime ahora = inicio.minusHours(2);

        try {
            servicio.cancelar(999, "Aaron", ahora);
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("La reserva no existe", e.getMessage());
        }
    }
}
