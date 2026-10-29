package com.restaurant.backend.config;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.JpaItemRepository;
import com.restaurant.backend.dal.models.Item;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final JpaItemRepository itemRepository;

    public DatabaseSeeder(JpaItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void run(String... args) {

        if (itemRepository.count() > 0) {
            return;
        }

        Item item1 = new Item(
                "Margherita Pizza",
                12.50,
                "Classic pizza with tomato, mozzarella and basil",
                Category.Food,
                "Vegetarian",
                Status.Visible
        );

        Item item2 = new Item(
                "Pepperoni Pizza",
                14.50,
                "Pizza with pepperoni, mozzarella and tomato sauce",
                Category.Food,
                "Meat",
                Status.Visible
        );

        Item item3 = new Item(
                "Cheeseburger",
                11.95,
                "Beef burger with cheddar cheese, lettuce and tomato",
                Category.Food,
                "Beef",
                Status.Visible
        );

        Item item4 = new Item(
                "Chicken Burger",
                10.95,
                "Crispy chicken burger with lettuce and mayonnaise",
                Category.Food,
                "Chicken",
                Status.Visible
        );

        Item item5 = new Item(
                "Caesar Salad",
                9.50,
                "Fresh salad with chicken, croutons and Caesar dressing",
                Category.Food,
                "Chicken",
                Status.Visible
        );

        Item item6 = new Item(
                "French Fries",
                4.50,
                "Crispy golden fries served with mayonnaise",
                Category.Food,
                "Potato",
                Status.Visible
        );

        Item item7 = new Item(
                "Chocolate Brownie",
                6.50,
                "Warm chocolate brownie with chocolate sauce",
                Category.Food,
                "Chocolate",
                Status.Visible
        );

        Item item8 = new Item(
                "Coca-Cola",
                3.00,
                "Refreshing Coca-Cola served chilled",
                Category.Drink,
                "Soft Drink",
                Status.Visible
        );

        item1.setImageUrl("/images/Pizza.jpg");
        item2.setImageUrl("/images/PepperoniPizza.jpg");
        item3.setImageUrl("/images/Burger.jpg");
        item4.setImageUrl("/images/ChickenBurger.jpg");
        item5.setImageUrl("/images/Salad.jpg");
        item6.setImageUrl("/images/FrenchFries.jpg");
        item7.setImageUrl("/images/Brownie.jpg");
        item8.setImageUrl("/images/CocaCola.jpg");

        itemRepository.saveAll(List.of(
                item1,
                item2,
                item3,
                item4,
                item5,
                item6,
                item7,
                item8
        ));

        System.out.println("Database Seeded");
    }
}