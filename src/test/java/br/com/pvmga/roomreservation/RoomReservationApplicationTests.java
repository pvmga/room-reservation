package br.com.pvmga.roomreservation;

import br.com.pvmga.roomreservation.service.ReservaService;
import br.com.pvmga.roomreservation.service.SalaService;
import br.com.pvmga.roomreservation.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class RoomReservationApplicationTests {

	@Autowired
	private SalaService salaService;

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private ReservaService reservaService;

	@Test
	void deveCarregarContextoComOsServices() {
		assertNotNull(salaService);
		assertNotNull(usuarioService);
		assertNotNull(reservaService);
	}
}