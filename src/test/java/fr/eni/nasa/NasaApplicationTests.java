package fr.eni.nasa;

import fr.eni.nasa.bo.Astronaut;
import fr.eni.nasa.dal.AstronautRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class NasaApplicationTests {

	@Autowired
	private AstronautRepository astronautRepository;

	@Test
	void displayFirstname() {
		astronautRepository.create(new Astronaut("Neil", "Armstrong", null));
		astronautRepository.create(new Astronaut("Buzz", "Aldrin", null));

		astronautRepository.displayFirstname();

	}
}
