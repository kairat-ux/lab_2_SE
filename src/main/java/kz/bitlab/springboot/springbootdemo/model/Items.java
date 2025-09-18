package kz.bitlab.springboot.springbootdemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Items {
    private Long id;
    private String name;
    private String description;
    private double price;
}
