package co.istad.spring_homework;

import org.apache.catalina.valves.StuckThreadDetectionValve;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/v1/coffees")
public class CoffeeRestController {
    private final CoffeeRespository coffeeRespository;

    public CoffeeRestController(CoffeeRespository coffeeRespository){
    this.coffeeRespository = coffeeRespository;
    }
@GetMapping("")
    public Map<String,Object> getAllCoffee(){
        Map<String,Object> response = new HashMap<>();
        response.put("message","Get student successfully");
        response.put("status code:", HttpStatus.OK.value());
        response.put("playload",coffeeRespository.getCoffee());
        return response;
    }
}
