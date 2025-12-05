package ru.lalap.spring.fisrtService.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.lalap.spring.fisrtService.entity.Coffee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@AllArgsConstructor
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
            if (c.getId().equals(id.toString())) {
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
    ResponseEntity<Coffee> updateCoffee(@PathVariable String id, @RequestBody Coffee c) {
        int coffeeIndex = -1;

        for (Coffee c1 : coffees) {
            if (c1.getId().equals(id)) {
                coffeeIndex = coffees.indexOf(c1);
                coffees.set(coffeeIndex, c1);
            }
        }
        return (coffeeIndex == -1) ?
                new ResponseEntity<>(addCoffee(c), HttpStatus.CREATED) :
                new ResponseEntity<>(coffees.get(coffeeIndex), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteCoffee(@PathVariable String id) {
        coffees.removeIf(c -> c.getId().equals(id));
    }
}
