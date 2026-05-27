package co.istad.spring_homework;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CoffeeRespository {
    private final static ArrayList<Coffee> coffee = new ArrayList<>(){{
    add(new Coffee("k01","kapuchino", 5.9F,true));
        add(new Coffee("k002","machalate",3.0f,false));
        add(new Coffee("k003","Green Tea",4.9f,true));

    }};
    public List<Coffee> getCoffee(){
        return coffee;
    }
}
