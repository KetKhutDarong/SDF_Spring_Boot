package Spring_Boot.practict_spring;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@AllArgsConstructor
@Slf4j
public class PractictSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(PractictSpringApplication.class, args);


	}

}
