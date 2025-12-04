package ru.lalap.spring.fisrtService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@RestController
	@RequestMapping("/coffees")
	public class RestApiDemoController {
		private List<Coffee> coffees = new ArrayList<>();

		public RestApiDemoController() {
			coffees.addAll(List.of(
					new Coffee("Cafe Cereza"),
					new Coffee("Cafe Ganador"),
					new Coffee("Cafe Lorena"),
					new Coffee("Cafe Tres Pontas")
			));
		}

		@GetMapping
		Iterable<Coffee> getCoffees() {
			return coffees;
		}
		@GetMapping(value = "/{id}")
		Optional<Coffee> getCoffeeById(@PathVariable UUID id) {
			for (Coffee c : coffees) {
				if (c.getId().equals(id)) {
					return Optional.of(c);
				}
			}
            return Optional.empty();
        }

		@PostMapping
		Coffee addCoffee(@RequestBody Coffee c) {
			coffees.add(c);
			return c;
		}

		@PutMapping("/{id}")
		Coffee updateCoffee(@PathVariable String id, @RequestBody Coffee c) {
			int coffeeIndex = -1;

			for (Coffee c1 : coffees) {
				if (c1.getId().equals(id)) {
					coffeeIndex = coffees.indexOf(c1);
					coffees.set(coffeeIndex, c1);
				}
			}
			return (coffeeIndex == -1) ? addCoffee(c) : coffees.get(coffeeIndex);
		}

		@DeleteMapping("/{id}")
		void deleteCoffee(@PathVariable String id) {
			coffees.removeIf(c -> c.getId().equals(id));
		}
	}

	class Coffee{
		private final String id;
		private String name;

		public Coffee(String id, String name) {
			this.id = id;
			this.name = name;
		}

		public Coffee(String name) {
			this(UUID.randomUUID().toString(), name);
		}

		public String getId() {
			return id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}
	}
}
