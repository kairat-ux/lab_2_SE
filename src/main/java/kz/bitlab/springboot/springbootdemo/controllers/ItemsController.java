package kz.bitlab.springboot.springbootdemo.controllers;

import kz.bitlab.springboot.springbootdemo.model.Items;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ItemsController {

    @GetMapping("/")
    public String index(Model model) {
        List<Items> itemsList = createItemsList();
        model.addAttribute("items", itemsList);
        return "index";
    }

    private List<Items> createItemsList() {
        List<Items> items = new ArrayList<>();
        items.add(new Items(1L, "Ноутбук", "Игровой ноутбук с видеокартой RTX", 85000.0));
        items.add(new Items(2L, "Смартфон", "Современный смартфон с отличной камерой", 45000.0));
        items.add(new Items(3L, "Наушники", "Беспроводные наушники с шумоподавлением", 12000.0));
        items.add(new Items(4L, "Клавиатура", "Механическая клавиатура для геймеров", 8500.0));
        items.add(new Items(5L, "Мышь", "Игровая мышь с подсветкой", 3500.0));
        items.add(new Items(6L, "comp", "pcwith5080", 100000.0));
        return items;
    }
}
