package co.istad.spring_homework;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class AppConfig {
    @Bean
    public Coffee coffee1(){
        return new Coffee("k01","kapuchino", 5.9F,true);
    }
    @Bean
    public Coffee coffee2(){
        return new Coffee("ko2", "Latte", 3.5F, true);
    }
    @Bean
    public Coffee coffee3(){
        return new Coffee("ko3", "Espresso", 4.5F, false);
    }
    @Bean
    ArrayList<Coffee> coffeeList(){
        ArrayList<Coffee> coffees = new ArrayList();
        coffees.add(coffee1());
        coffees.add(coffee2());
        coffees.add(coffee3());
        return  coffees;
    }
}
