package com.foodorder.config;

import com.foodorder.customer.model.Customer;
import com.foodorder.customer.repository.CustomerRepository;
import com.foodorder.menu.model.MenuItem;
import com.foodorder.menu.repository.MenuItemRepository;
import com.foodorder.restaurant.model.Restaurant;
import com.foodorder.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;
    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        // Sprawdź czy dane już istnieją
        if (restaurantRepository.count() > 0) {
            return;
        }

        // Restauracja 1: Pizzeria
        Restaurant pizzeria = Restaurant.builder()
                .name("Pizzeria Bella Italia")
                .description("Autentyczna włoska pizza z pieca opalanego drewnem")
                .cuisineType("Włoska")
                .rating(4.5)
                .imageUrl("https://images.unsplash.com/photo-1513104890138-7c749659a591")
                .build();
        restaurantRepository.save(pizzeria);

        MenuItem pizza1 = MenuItem.builder()
                .name("Pizza Margherita")
                .description("Sos pomidorowy, mozzarella, bazylia")
                .price(new BigDecimal("25.00"))
                .category("Pizza")
                .available(true)
                .restaurant(pizzeria)
                .build();

        MenuItem pizza2 = MenuItem.builder()
                .name("Pizza Pepperoni")
                .description("Sos pomidorowy, mozzarella, pepperoni")
                .price(new BigDecimal("32.00"))
                .category("Pizza")
                .available(true)
                .restaurant(pizzeria)
                .build();

        MenuItem pizza3 = MenuItem.builder()
                .name("Pizza Vegetariana")
                .description("Sos pomidorowy, mozzarella, papryka, cukinia, pieczarki")
                .price(new BigDecimal("28.00"))
                .category("Pizza")
                .available(true)
                .restaurant(pizzeria)
                .build();

        menuItemRepository.saveAll(Arrays.asList(pizza1, pizza2, pizza3));

        // Restauracja 2: Sushi Bar
        Restaurant sushiBar = Restaurant.builder()
                .name("Sushi Master")
                .description("Najlepsze sushi w mieście, świeże ryby codziennie")
                .cuisineType("Japońska")
                .rating(4.8)
                .imageUrl("https://images.unsplash.com/photo-1579584425555-c3ce17fd4351")
                .build();
        restaurantRepository.save(sushiBar);

        MenuItem sushi1 = MenuItem.builder()
                .name("California Roll")
                .description("Krab, awokado, ogórek, sezam")
                .price(new BigDecimal("35.00"))
                .category("Sushi")
                .available(true)
                .restaurant(sushiBar)
                .build();

        MenuItem sushi2 = MenuItem.builder()
                .name("Salmon Nigiri (8szt)")
                .description("Świeży łosoś na ryżu")
                .price(new BigDecimal("42.00"))
                .category("Sushi")
                .available(true)
                .restaurant(sushiBar)
                .build();

        MenuItem sushi3 = MenuItem.builder()
                .name("Dragon Roll")
                .description("Węgorz, awokado, tempura, sos teriyaki")
                .price(new BigDecimal("48.00"))
                .category("Sushi")
                .available(true)
                .restaurant(sushiBar)
                .build();

        menuItemRepository.saveAll(Arrays.asList(sushi1, sushi2, sushi3));

        // Restauracja 3: Burger House
        Restaurant burgerHouse = Restaurant.builder()
                .name("Burger House")
                .description("Soczyste burgery z najlepszego wołu")
                .cuisineType("Amerykańska")
                .rating(4.3)
                .imageUrl("https://images.unsplash.com/photo-1568901346375-23c9450c58cd")
                .build();
        restaurantRepository.save(burgerHouse);

        MenuItem burger1 = MenuItem.builder()
                .name("Classic Burger")
                .description("Wołowina, sałata, pomidor, cebula, ogórek kiszony")
                .price(new BigDecimal("22.00"))
                .category("Burgery")
                .available(true)
                .restaurant(burgerHouse)
                .build();

        MenuItem burger2 = MenuItem.builder()
                .name("Cheese Burger")
                .description("Wołowina, podwójny ser cheddar, sos BBQ")
                .price(new BigDecimal("26.00"))
                .category("Burgery")
                .available(true)
                .restaurant(burgerHouse)
                .build();

        MenuItem burger3 = MenuItem.builder()
                .name("Bacon Burger")
                .description("Wołowina, bekon, ser, jajko, sos")
                .price(new BigDecimal("30.00"))
                .category("Burgery")
                .available(true)
                .restaurant(burgerHouse)
                .build();

        menuItemRepository.saveAll(Arrays.asList(burger1, burger2, burger3));

        // Klienci testowi
        Customer customer1 = Customer.builder()
                .firstName("Jan")
                .lastName("Kowalski")
                .email("jan.kowalski@example.com")
                .phone("123456789")
                .address("ul. Przykładowa 1, 00-001 Warszawa")
                .build();

        Customer customer2 = Customer.builder()
                .firstName("Anna")
                .lastName("Nowak")
                .email("anna.nowak@example.com")
                .phone("987654321")
                .address("ul. Testowa 5, 00-002 Kraków")
                .build();

        customerRepository.saveAll(Arrays.asList(customer1, customer2));

        System.out.println("✅ Testowe dane zostały dodane do bazy!");
    }
}