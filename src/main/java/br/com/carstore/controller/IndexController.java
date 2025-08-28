package br.com.carstore.controller;

import br.com.carstore.model.Car;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class IndexController {

//    @GetMapping("/")
//    public String index(){
//        return "Hello World";
//    }

//    @GetMapping("/car")
//    public ResponseEntity<Car> home(){
//
//        Car car = new Car();
//        car.setName("Fusca");
//        car.setColor("Amarelo");
//
//        return ResponseEntity.ok(car);
//    }

    @PostMapping("/car")
    public ResponseEntity<Car> createCar(
            @RequestParam String name,
            @RequestParam String color) {

        Car car = new Car();
        car.setName(name);
        car.setColor(color);

        return ResponseEntity.ok(car);
    }
}
