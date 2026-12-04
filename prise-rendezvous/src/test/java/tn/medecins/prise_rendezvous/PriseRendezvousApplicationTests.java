package tn.medecins.prise_rendezvous;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import tn.medecins.prise_rendezvous.dto.CreateSpecialiteDTO;
import tn.medecins.prise_rendezvous.dto.SpecialiteDTO;
import tn.medecins.prise_rendezvous.service.SpecialiteService;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class PriseRendezvousApplicationTests {
	@Autowired
	private SpecialiteService specialiteService;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	void shouldCreateSpecialite() {
		SpecialiteDTO created = specialiteService.create(
				new CreateSpecialiteDTO("Pediatrie Test", "Specialite pour test")
		);

		assertNotNull(created.id());
		assertEquals("Pediatrie Test", created.nom());
	}

}
