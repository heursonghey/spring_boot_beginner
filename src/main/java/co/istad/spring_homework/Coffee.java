package co.istad.spring_homework;

import lombok.*;
import org.springframework.stereotype.Repository;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Coffee {
    private String code;
    private String name;
    private float price;
    private boolean isAvailable;
}
