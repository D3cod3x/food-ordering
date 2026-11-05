package com.foodorder.config;

import com.foodorder.customer.model.Customer;
import com.foodorder.customer.repository.CustomerRepository;
import com.foodorder.menu.model.MenuItem;
import com.foodorder.menu.repository.MenuItemRepository;
import com.foodorder.order.model.Order;
import com.foodorder.order.model.OrderItem;
import com.foodorder.order.model.OrderStatus;
import com.foodorder.order.repository.OrderRepository;
import com.foodorder.restaurant.model.Restaurant;
import com.foodorder.restaurant.repository.RestaurantRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@org.springframework.core.annotation.Order(1)
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {
        if (restaurantRepository.count() > 0) {
            return;
        }

        List<MenuItem> allMenuItems = new ArrayList<>();

        // 1. Pizzeria Bella Italia
        Restaurant pizzeria = createAndSaveRestaurant("Pizzeria Bella Italia",
                "Autentyczna włoska pizza z pieca opalanego drewnem", "Włoska", 4.5,
                "https://images.unsplash.com/photo-1513104890138-7c749659a591");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Pizza Margherita", "Sos pomidorowy, mozzarella, bazylia", "25.00", "Pizza", pizzeria),
                createMenuItem("Pizza Pepperoni", "Sos pomidorowy, mozzarella, pepperoni", "32.00", "Pizza", pizzeria),
                createMenuItem("Pizza Vegetariana", "Sos pomidorowy, mozzarella, papryka, cukinia, pieczarki", "28.00", "Pizza", pizzeria),
                createMenuItem("Pizza Quattro Formaggi", "Cztery rodzaje sera, oregano", "34.00", "Pizza", pizzeria),
                createMenuItem("Pizza Diavola", "Sos pomidorowy, mozzarella, pikantne salami", "33.00", "Pizza", pizzeria),
                createMenuItem("Pizza Prosciutto", "Sos pomidorowy, mozzarella, szynka", "30.00", "Pizza", pizzeria),
                createMenuItem("Calzone", "Pieróg pizza z szynką, pieczarkami i serem", "29.00", "Pizza", pizzeria),
                createMenuItem("Spaghetti Carbonara", "Makaron, boczek, jajko, parmezan", "26.00", "Makarony", pizzeria),
                createMenuItem("Lasagne Bolognese", "Lasagne, mięso mielone, sos beszamelowy", "32.00", "Makarony", pizzeria),
                createMenuItem("Tiramisu", "Klasyczny włoski deser", "18.00", "Desery", pizzeria)
        ));

        // 2. Sushi Master
        Restaurant sushiBar = createAndSaveRestaurant("Sushi Master",
                "Najlepsze sushi w mieście, świeże ryby codziennie", "Japońska", 4.8,
                "https://images.unsplash.com/photo-1579584425555-c3ce17fd4351");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("California Roll", "Krab, awokado, ogórek, sezam", "35.00", "Sushi", sushiBar),
                createMenuItem("Salmon Nigiri (8szt)", "Świeży łosoś na ryżu", "42.00", "Sushi", sushiBar),
                createMenuItem("Dragon Roll", "Węgorz, awokado, tempura, sos teriyaki", "48.00", "Sushi", sushiBar),
                createMenuItem("Tuna Sashimi", "Świeży tuńczyk (10 kawałków)", "52.00", "Sashimi", sushiBar),
                createMenuItem("Philadelphia Roll", "Łosoś, ser Philadelphia, awokado", "40.00", "Sushi", sushiBar),
                createMenuItem("Spicy Tuna Roll", "Pikantny tuńczyk, ogórek, sezam", "38.00", "Sushi", sushiBar),
                createMenuItem("Rainbow Roll", "Mix różnych ryb, awokado", "55.00", "Sushi", sushiBar),
                createMenuItem("Miso Soup", "Tradycyjna japońska zupa", "12.00", "Zupy", sushiBar),
                createMenuItem("Edamame", "Gotowane młode strączki soi", "15.00", "Przystawki", sushiBar),
                createMenuItem("Tempura Udono", "Krewetki w tempurze z makaronem", "44.00", "Dania główne", sushiBar)
        ));

        // 3. Burger House
        Restaurant burgerHouse = createAndSaveRestaurant("Burger House",
                "Soczyste burgery z najlepszego wołu", "Amerykańska", 4.3,
                "https://images.unsplash.com/photo-1568901346375-23c9450c58cd");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Classic Burger", "Wołowina, sałata, pomidor, cebula, ogórek kiszony", "22.00", "Burgery", burgerHouse),
                createMenuItem("Cheese Burger", "Wołowina, podwójny ser cheddar, sos BBQ", "26.00", "Burgery", burgerHouse),
                createMenuItem("Bacon Burger", "Wołowina, bekon, ser, jajko, sos", "30.00", "Burgery", burgerHouse),
                createMenuItem("Double Burger", "Podwójna wołowina, ser, sos firmowy", "35.00", "Burgery", burgerHouse),
                createMenuItem("Chicken Burger", "Panierowany kurczak, sałata, sos majonezowy", "24.00", "Burgery", burgerHouse),
                createMenuItem("Vegan Burger", "Kotlet roślinny, warzywa, sos", "28.00", "Burgery", burgerHouse),
                createMenuItem("Frytki", "Chrupiące frytki z ziemniaków", "10.00", "Dodatki", burgerHouse),
                createMenuItem("Onion Rings", "Krążki cebulowe w panierce", "12.00", "Dodatki", burgerHouse),
                createMenuItem("Nuggets (10szt)", "Chrupiące nuggetsy z kurczaka", "18.00", "Dodatki", burgerHouse),
                createMenuItem("Milkshake", "Shake waniliowy, czekoladowy lub truskawkowy", "14.00", "Napoje", burgerHouse)
        ));

        // 4. Thai Smile
        Restaurant thaiRestaurant = createAndSaveRestaurant("Thai Smile",
                "Autentyczne smaki Tajlandii", "Tajska", 4.6,
                "https://images.unsplash.com/photo-1559314809-0d155014e29e");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Pad Thai", "Makaron ryżowy, krewetki, kiełki, orzeszki", "32.00", "Dania główne", thaiRestaurant),
                createMenuItem("Green Curry", "Zielone curry z kurczakiem i warzywami", "34.00", "Curry", thaiRestaurant),
                createMenuItem("Red Curry", "Czerwone curry z wołowiną", "36.00", "Curry", thaiRestaurant),
                createMenuItem("Tom Yum", "Pikantna tajska zupa z krewetkami", "28.00", "Zupy", thaiRestaurant),
                createMenuItem("Spring Rolls", "Sajgonki z warzywami (6szt)", "18.00", "Przystawki", thaiRestaurant),
                createMenuItem("Mango Sticky Rice", "Kleisty ryż z mango", "20.00", "Desery", thaiRestaurant),
                createMenuItem("Satay Chicken", "Szaszłyki z kurczaka z sosem orzechowym", "26.00", "Przystawki", thaiRestaurant),
                createMenuItem("Massaman Curry", "Łagodne curry z ziemniakami", "35.00", "Curry", thaiRestaurant)
        ));

        // 5. Taco Loco
        Restaurant mexicanRestaurant = createAndSaveRestaurant("Taco Loco",
                "Meksykańskie smaki w sercu miasta", "Meksykańska", 4.4,
                "https://images.unsplash.com/photo-1565299585323-38d6b0865b47");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Tacos al Pastor (3szt)", "Wieprzowina, ananas, kolendra", "24.00", "Tacos", mexicanRestaurant),
                createMenuItem("Burrito", "Tortilla z wołowiną, ryżem, fasolą", "28.00", "Burrito", mexicanRestaurant),
                createMenuItem("Quesadilla", "Tortilla z serem i kurczakiem", "22.00", "Quesadilla", mexicanRestaurant),
                createMenuItem("Nachos Supreme", "Nachos z serem, guacamole, salsa", "26.00", "Przystawki", mexicanRestaurant),
                createMenuItem("Enchiladas", "Nadziewane tortille z sosem", "30.00", "Dania główne", mexicanRestaurant),
                createMenuItem("Fajitas", "Smażone warzywa z mięsem", "32.00", "Dania główne", mexicanRestaurant),
                createMenuItem("Guacamole", "Świeże guacamole z nachos", "16.00", "Przystawki", mexicanRestaurant),
                createMenuItem("Churros", "Hiszpańskie pączki z czekoladą", "15.00", "Desery", mexicanRestaurant)
        ));

        // 6. Dragon Wok
        Restaurant chineseRestaurant = createAndSaveRestaurant("Dragon Wok",
                "Chińska kuchnia prosto z woka", "Chińska", 4.5,
                "https://images.unsplash.com/photo-1585032226651-759b368d7246");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Kung Pao Chicken", "Kurczak z orzeszkami i papryką", "30.00", "Dania główne", chineseRestaurant),
                createMenuItem("Sweet & Sour Pork", "Wieprzowina w sosie słodko-kwaśnym", "32.00", "Dania główne", chineseRestaurant),
                createMenuItem("Fried Rice", "Smażony ryż z warzywami i jajkiem", "20.00", "Ryż", chineseRestaurant),
                createMenuItem("Spring Rolls (6szt)", "Chrupiące sajgonki", "16.00", "Przystawki", chineseRestaurant),
                createMenuItem("Peking Duck", "Kaczka po pekińsku", "65.00", "Specjały", chineseRestaurant),
                createMenuItem("Mapo Tofu", "Pikantne tofu z mięsem mielonym", "28.00", "Dania główne", chineseRestaurant),
                createMenuItem("Wonton Soup", "Zupa z wontonami", "22.00", "Zupy", chineseRestaurant),
                createMenuItem("Chow Mein", "Makaron smażony z warzywami", "26.00", "Makarony", chineseRestaurant)
        ));

        // 7. Kebab King
        Restaurant kebabRestaurant = createAndSaveRestaurant("Kebab King",
                "Najlepszy kebab w okolicy", "Turecka", 4.2,
                "https://images.unsplash.com/photo-1529006557810-274b9b2fc783");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Kebab w bułce", "Mięso, warzywa, sos", "18.00", "Kebab", kebabRestaurant),
                createMenuItem("Kebab w tortilli", "Duża porcja z frytkami", "22.00", "Kebab", kebabRestaurant),
                createMenuItem("Kebab na talerzu", "Z ryżem i sałatką", "30.00", "Kebab", kebabRestaurant),
                createMenuItem("Falafel", "Kulki z ciecierzycy (6szt)", "20.00", "Wegetariańskie", kebabRestaurant),
                createMenuItem("Lahmacun", "Turecka pizza", "16.00", "Inne", kebabRestaurant),
                createMenuItem("Hummus", "Pasta z ciecierzycy z pitą", "14.00", "Przystawki", kebabRestaurant),
                createMenuItem("Ayran", "Jogurtowy napój", "6.00", "Napoje", kebabRestaurant)
        ));

        // 8. Pasta Paradise
        Restaurant italianRestaurant = createAndSaveRestaurant("Pasta Paradise",
                "Domowe makarony jak we Włoszech", "Włoska", 4.7,
                "https://images.unsplash.com/photo-1621996346565-e3dbc646d9a9");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Spaghetti Bolognese", "Makaron z sosem mięsnym", "28.00", "Makarony", italianRestaurant),
                createMenuItem("Fettuccine Alfredo", "Makaron w sosie śmietanowym", "30.00", "Makarony", italianRestaurant),
                createMenuItem("Penne Arrabbiata", "Makaron w pikantnym sosie", "26.00", "Makarony", italianRestaurant),
                createMenuItem("Ravioli Ricotta", "Pierogi z serem ricotta", "32.00", "Makarony", italianRestaurant),
                createMenuItem("Gnocchi Gorgonzola", "Kluski ziemniaczane z serem", "34.00", "Makarony", italianRestaurant),
                createMenuItem("Caprese Salad", "Mozzarella, pomidory, bazylia", "22.00", "Sałatki", italianRestaurant),
                createMenuItem("Bruschetta", "Grzanki z pomidorami", "16.00", "Przystawki", italianRestaurant),
                createMenuItem("Panna Cotta", "Włoski deser śmietankowy", "18.00", "Desery", italianRestaurant)
        ));

        // 9. Vegan Garden
        Restaurant veganRestaurant = createAndSaveRestaurant("Vegan Garden",
                "100% roślinne, 100% smaczne", "Wegańska", 4.6,
                "https://images.unsplash.com/photo-1512621776951-a57141f2eefd");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Buddha Bowl", "Quinoa, warzywa, hummus, tahini", "28.00", "Bowls", veganRestaurant),
                createMenuItem("Vegan Burger", "Burger roślinny z batatem", "26.00", "Burgery", veganRestaurant),
                createMenuItem("Falafel Wrap", "Falafel z warzywami w tortilli", "22.00", "Wrapy", veganRestaurant),
                createMenuItem("Tofu Stir Fry", "Tofu smażone z warzywami", "24.00", "Dania główne", veganRestaurant),
                createMenuItem("Lentil Curry", "Curry z soczewicy i mleka kokosowego", "26.00", "Curry", veganRestaurant),
                createMenuItem("Raw Cake", "Surowy tort czekoladowy", "20.00", "Desery", veganRestaurant),
                createMenuItem("Smoothie Bowl", "Bowl z owocami i granolą", "18.00", "Śniadania", veganRestaurant),
                createMenuItem("Chia Pudding", "Pudding z nasion chia", "16.00", "Desery", veganRestaurant)
        ));

        // 10. BBQ Masters
        Restaurant bbqRestaurant = createAndSaveRestaurant("BBQ Masters",
                "Mięso z prawdziwego grilla", "Amerykańska", 4.8,
                "https://images.unsplash.com/photo-1544025162-d76694265947");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Pulled Pork", "Szarpana wieprzowina z sosem BBQ", "38.00", "Mięsa", bbqRestaurant),
                createMenuItem("Ribs", "Żeberka w sosie BBQ (500g)", "55.00", "Mięsa", bbqRestaurant),
                createMenuItem("Brisket", "Wolno pieczona wołowina", "48.00", "Mięsa", bbqRestaurant),
                createMenuItem("Chicken Wings (1kg)", "Pikantne skrzydełka", "42.00", "Mięsa", bbqRestaurant),
                createMenuItem("BBQ Platter", "Mix mięs dla 2 osób", "90.00", "Zestawy", bbqRestaurant),
                createMenuItem("Coleslaw", "Surówka z kapusty", "12.00", "Dodatki", bbqRestaurant),
                createMenuItem("Corn on Cob", "Kukurydza z grilla", "10.00", "Dodatki", bbqRestaurant),
                createMenuItem("Mac & Cheese", "Makaron z serem", "16.00", "Dodatki", bbqRestaurant)
        ));

        // 11. Seafood Bay
        Restaurant seafoodRestaurant = createAndSaveRestaurant("Seafood Bay",
                "Świeże owoce morza codziennie", "Ryby i owoce morza", 4.7,
                "https://images.unsplash.com/photo-1559339352-11d035aa65de");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Grilled Salmon", "Łosoś z grilla z warzywami", "46.00", "Dania główne", seafoodRestaurant),
                createMenuItem("Fish & Chips", "Ryba w cieście z frytkami", "38.00", "Dania główne", seafoodRestaurant),
                createMenuItem("Shrimp Scampi", "Krewetki w masle czosnkowym", "52.00", "Dania główne", seafoodRestaurant),
                createMenuItem("Seafood Pasta", "Makaron z owocami morza", "48.00", "Makarony", seafoodRestaurant),
                createMenuItem("Mussels", "Małże w białym winie", "36.00", "Przystawki", seafoodRestaurant),
                createMenuItem("Oysters (6szt)", "Świeże ostrygi", "45.00", "Przystawki", seafoodRestaurant),
                createMenuItem("Calamari", "Smażone kalmary", "32.00", "Przystawki", seafoodRestaurant),
                createMenuItem("Fish Soup", "Zupa rybna", "24.00", "Zupy", seafoodRestaurant)
        ));

        // 12. Breakfast Club
        Restaurant breakfastRestaurant = createAndSaveRestaurant("Breakfast Club",
                "Śniadania przez cały dzień", "Śniadania", 4.5,
                "https://images.unsplash.com/photo-1533089860892-a7c6f0a88666");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("English Breakfast", "Jajka, bekon, kiełbaski, fasola, tosty", "32.00", "Śniadania", breakfastRestaurant),
                createMenuItem("Pancakes", "Naleśniki amerykańskie z syropem klonowym", "24.00", "Śniadania", breakfastRestaurant),
                createMenuItem("Eggs Benedict", "Jajka po benedyktyńsku", "28.00", "Śniadania", breakfastRestaurant),
                createMenuItem("Avocado Toast", "Tost z awokado i jajkiem", "26.00", "Śniadania", breakfastRestaurant),
                createMenuItem("Omelette", "Omlet z serem i warzywami", "22.00", "Śniadania", breakfastRestaurant),
                createMenuItem("French Toast", "Tosty francuskie", "20.00", "Śniadania", breakfastRestaurant),
                createMenuItem("Granola Bowl", "Granola z jogurtem i owocami", "18.00", "Śniadania", breakfastRestaurant),
                createMenuItem("Fresh Juice", "Świeżo wyciskany sok", "12.00", "Napoje", breakfastRestaurant)
        ));

        // 13. Curry House
        Restaurant indianRestaurant = createAndSaveRestaurant("Curry House",
                "Autentyczna kuchnia indyjska", "Indyjska", 4.6,
                "https://images.unsplash.com/photo-1585937421612-70a008356fbe");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Chicken Tikka Masala", "Kurczak w sosie masala", "34.00", "Curry", indianRestaurant),
                createMenuItem("Butter Chicken", "Kurczak w maślanym sosie", "36.00", "Curry", indianRestaurant),
                createMenuItem("Lamb Vindaloo", "Pikantne curry z jagnięciny", "42.00", "Curry", indianRestaurant),
                createMenuItem("Palak Paneer", "Ser paneer w sosie szpinakowym", "30.00", "Wegetariańskie", indianRestaurant),
                createMenuItem("Biryani", "Aromatyczny ryż z kurczakiem", "32.00", "Ryż", indianRestaurant),
                createMenuItem("Naan", "Indyjski chlebek (1szt)", "8.00", "Dodatki", indianRestaurant),
                createMenuItem("Samosa (3szt)", "Trójkątne pierożki z warzywami", "16.00", "Przystawki", indianRestaurant),
                createMenuItem("Mango Lassi", "Jogurtowy napój z mango", "12.00", "Napoje", indianRestaurant)
        ));

        // 14. Greek Taverna
        Restaurant greekRestaurant = createAndSaveRestaurant("Greek Taverna",
                "Smaki greckich wysp", "Grecka", 4.5,
                "https://images.unsplash.com/photo-1544782497-d52f8df9f6c7");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Souvlaki", "Szaszłyki z kurczaka z pitą", "28.00", "Dania główne", greekRestaurant),
                createMenuItem("Moussaka", "Tradycyjna grecka zapiekanka", "32.00", "Dania główne", greekRestaurant),
                createMenuItem("Greek Salad", "Sałatka grecka z fetą", "24.00", "Sałatki", greekRestaurant),
                createMenuItem("Gyros", "Gyros w picie z frytkami", "26.00", "Dania główne", greekRestaurant),
                createMenuItem("Tzatziki", "Sos jogurtowo-ogórkowy z pitą", "14.00", "Przystawki", greekRestaurant),
                createMenuItem("Dolmades", "Gołąbki w liściach winogron", "18.00", "Przystawki", greekRestaurant),
                createMenuItem("Baklava", "Słodki deser z orzechami", "16.00", "Desery", greekRestaurant),
                createMenuItem("Greek Coffee", "Tradycyjna grecka kawa", "8.00", "Napoje", greekRestaurant)
        ));

        // 15. Steakhouse Prime
        Restaurant steakhouse = createAndSaveRestaurant("Steakhouse Prime",
                "Najlepsze steki w mieście", "Steakhouse", 4.9,
                "https://images.unsplash.com/photo-1600891964092-4316c288032e");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Ribeye Steak (300g)", "Stek z antrykotu, średnio wysmażony", "85.00", "Steki", steakhouse),
                createMenuItem("Filet Mignon (250g)", "Polędwica wołowa", "95.00", "Steki", steakhouse),
                createMenuItem("T-Bone Steak (400g)", "Stek na kości", "105.00", "Steki", steakhouse),
                createMenuItem("Tomahawk Steak (1kg)", "Imponujący stek dla 2 osób", "180.00", "Steki", steakhouse),
                createMenuItem("Lamb Chops", "Kotlety jagnięce (4szt)", "75.00", "Mięsa", steakhouse),
                createMenuItem("Caesar Salad", "Klasyczna sałatka Caesar", "26.00", "Sałatki", steakhouse),
                createMenuItem("Baked Potato", "Pieczony ziemniak z masłem", "14.00", "Dodatki", steakhouse),
                createMenuItem("Grilled Vegetables", "Warzywa z grilla", "18.00", "Dodatki", steakhouse)
        ));

        // 16. Ramen Ya
        Restaurant ramenRestaurant = createAndSaveRestaurant("Ramen Ya",
                "Autentyczne japońskie ramen", "Japońska", 4.7,
                "https://images.unsplash.com/photo-1591814468924-caf88d1232e1");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Tonkotsu Ramen", "Ramen na bulionie wieprzowym", "36.00", "Ramen", ramenRestaurant),
                createMenuItem("Shoyu Ramen", "Ramen w sosie sojowym", "34.00", "Ramen", ramenRestaurant),
                createMenuItem("Miso Ramen", "Ramen z pastą miso", "35.00", "Ramen", ramenRestaurant),
                createMenuItem("Spicy Ramen", "Pikantny ramen", "38.00", "Ramen", ramenRestaurant),
                createMenuItem("Gyoza (6szt)", "Pierożki japońskie", "20.00", "Przystawki", ramenRestaurant),
                createMenuItem("Takoyaki (6szt)", "Kulki z ośmiornicy", "22.00", "Przystawki", ramenRestaurant),
                createMenuItem("Katsu Curry", "Panierowany kotlet z curry", "32.00", "Dania główne", ramenRestaurant)
        ));

        // 17. Tapas Bar
        Restaurant tapasRestaurant = createAndSaveRestaurant("Tapas Bar",
                "Hiszpańskie tapas i wino", "Hiszpańska", 4.6,
                "https://images.unsplash.com/photo-1559339352-11d035aa65de");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Patatas Bravas", "Ziemniaki w pikantnym sosie", "18.00", "Tapas", tapasRestaurant),
                createMenuItem("Jamón Ibérico", "Iberyjska szynka", "45.00", "Tapas", tapasRestaurant),
                createMenuItem("Gambas al Ajillo", "Krewetki w czosnku", "38.00", "Tapas", tapasRestaurant),
                createMenuItem("Albondigas", "Hiszpańskie klopsiki", "24.00", "Tapas", tapasRestaurant),
                createMenuItem("Paella", "Tradycyjna paella z owocami morza", "48.00", "Dania główne", tapasRestaurant),
                createMenuItem("Tortilla Española", "Hiszpański omlet ziemniaczany", "16.00", "Tapas", tapasRestaurant),
                createMenuItem("Pimientos de Padrón", "Smażone papryczki", "15.00", "Tapas", tapasRestaurant),
                createMenuItem("Sangria", "Klasyczna sangria (0.5l)", "22.00", "Napoje", tapasRestaurant)
        ));

        // 18. Pho Kitchen
        Restaurant vietnameseRestaurant = createAndSaveRestaurant("Pho Kitchen",
                "Wietnamska zupa pho i nie tylko", "Wietnamska", 4.5,
                "https://images.unsplash.com/photo-1582878826629-29b7ad1cdc43");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Pho Bo", "Wietnamska zupa z wołowiną", "30.00", "Zupy", vietnameseRestaurant),
                createMenuItem("Pho Ga", "Wietnamska zupa z kurczakiem", "28.00", "Zupy", vietnameseRestaurant),
                createMenuItem("Bun Bo Nam Bo", "Makaron z wołowiną i warzywami", "32.00", "Dania główne", vietnameseRestaurant),
                createMenuItem("Banh Mi", "Wietnamska kanapka", "22.00", "Kanapki", vietnameseRestaurant),
                createMenuItem("Vietnamese Spring Rolls", "Świeże sajgonki (4szt)", "20.00", "Przystawki", vietnameseRestaurant),
                createMenuItem("Goi Cuon", "Letnie rollsy z krewetkami", "24.00", "Przystawki", vietnameseRestaurant),
                createMenuItem("Vietnamese Coffee", "Wietnamska kawa mrożona", "12.00", "Napoje", vietnameseRestaurant)
        ));

        // 19. Korean BBQ House
        Restaurant koreanRestaurant = createAndSaveRestaurant("Korean BBQ House",
                "Koreańskie BBQ i kimchi", "Koreańska", 4.7,
                "https://images.unsplash.com/photo-1590301157890-4810ed352733");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Bulgogi", "Marynowana wołowina", "38.00", "BBQ", koreanRestaurant),
                createMenuItem("Bibimbap", "Ryż z warzywami i jajkiem", "32.00", "Dania główne", koreanRestaurant),
                createMenuItem("Korean Fried Chicken", "Chrupiący kurczak koreański", "36.00", "Dania główne", koreanRestaurant),
                createMenuItem("Kimchi Jjigae", "Zupa kimchi", "28.00", "Zupy", koreanRestaurant),
                createMenuItem("Japchae", "Makaron szklany z warzywami", "30.00", "Dania główne", koreanRestaurant),
                createMenuItem("Tteokbokki", "Pikantne koreańskie kluski ryżowe", "24.00", "Przystawki", koreanRestaurant),
                createMenuItem("Korean Pancake", "Koreański naleśnik z cebulą", "22.00", "Przystawki", koreanRestaurant),
                createMenuItem("Soju", "Koreański alkohol (1 butelka)", "35.00", "Napoje", koreanRestaurant)
        ));

        // 20. French Bistro
        Restaurant frenchRestaurant = createAndSaveRestaurant("French Bistro",
                "Elegancka kuchnia francuska", "Francuska", 4.8,
                "https://images.unsplash.com/photo-1414235077428-338989a2e8c0");

        allMenuItems.addAll(Arrays.asList(
                createMenuItem("Coq au Vin", "Kurczak w winie czerwonym", "48.00", "Dania główne", frenchRestaurant),
                createMenuItem("Beef Bourguignon", "Wołowina po burgundzku", "52.00", "Dania główne", frenchRestaurant),
                createMenuItem("Ratatouille", "Prowansalskie warzywa", "34.00", "Dania główne", frenchRestaurant),
                createMenuItem("French Onion Soup", "Zupa cebulowa z grzankami", "26.00", "Zupy", frenchRestaurant),
                createMenuItem("Escargots", "Ślimaki w masle czosnkowym", "42.00", "Przystawki", frenchRestaurant),
                createMenuItem("Duck Confit", "Confit z kaczki", "58.00", "Dania główne", frenchRestaurant),
                createMenuItem("Crème Brûlée", "Klasyczny francuski deser", "22.00", "Desery", frenchRestaurant),
                createMenuItem("Macarons (6szt)", "Francuskie ciasteczka", "24.00", "Desery", frenchRestaurant),
                createMenuItem("Croissant", "Świeży croissant", "8.00", "Pieczywo", frenchRestaurant)
        ));

        // Zapisz wszystkie menu items
        menuItemRepository.saveAll(allMenuItems);

        // Klienci testowi
        List<Customer> customers = Arrays.asList(
                createCustomer("Jan", "Kowalski", "jan.kowalski@example.com", "123456789", "ul. Przykładowa 1, 00-001 Warszawa"),
                createCustomer("Anna", "Nowak", "anna.nowak@example.com", "987654321", "ul. Testowa 5, 00-002 Kraków"),
                createCustomer("Piotr", "Wiśniewski", "piotr.wisniewski@example.com", "111222333", "ul. Główna 10, 30-001 Kraków"),
                createCustomer("Maria", "Wójcik", "maria.wojcik@example.com", "444555666", "ul. Kwiatowa 15, 50-001 Wrocław"),
                createCustomer("Tomasz", "Kamiński", "tomasz.kaminski@example.com", "777888999", "ul. Słoneczna 20, 80-001 Gdańsk"),
                createCustomer("Karolina", "Lewandowska", "karolina.lewandowska@example.com", "222333444", "ul. Leśna 7, 60-001 Poznań"),
                createCustomer("Michał", "Zieliński", "michal.zielinski@example.com", "555666777", "ul. Parkowa 12, 90-001 Łódź"),
                createCustomer("Magdalena", "Szymańska", "magdalena.szymanska@example.com", "888999000", "ul. Morska 3, 70-001 Szczecin"),
                createCustomer("Krzysztof", "Woźniak", "krzysztof.wozniak@example.com", "333444555", "ul. Górska 8, 40-001 Katowice"),
                createCustomer("Agnieszka", "Dąbrowska", "agnieszka.dabrowska@example.com", "666777888", "ul. Rzeczna 25, 85-001 Bydgoszcz"),
                createCustomer("Adam", "Kozłowski", "adam.kozlowski@example.com", "999000111", "ul. Polna 14, 20-001 Lublin"),
                createCustomer("Ewa", "Jankowska", "ewa.jankowska@example.com", "123123123", "ul. Wiejska 6, 15-001 Białystok"),
                createCustomer("Paweł", "Mazur", "pawel.mazur@example.com", "456456456", "ul. Ogrodowa 18, 35-001 Rzeszów"),
                createCustomer("Joanna", "Krawczyk", "joanna.krawczyk@example.com", "789789789", "ul. Zamkowa 22, 10-001 Olsztyn"),
                createCustomer("Marek", "Piotrowski", "marek.piotrowski@example.com", "321321321", "ul. Rynkowa 11, 25-001 Kielce")
        );

        customerRepository.saveAll(customers);

        // Tworzenie testowych zamówień
        createTestOrders(customers);

        System.out.println("✅ Testowe dane zostały dodane do bazy!");
        System.out.println("📊 Dodano " + restaurantRepository.count() + " restauracji");
        System.out.println("🍽️ Dodano " + menuItemRepository.count() + " pozycji menu");
        System.out.println("👥 Dodano " + customerRepository.count() + " klientów");
    }

    private void createTestOrders(List<Customer> customers) {
        // Pobierz wszystkie restauracje i ich menu
        List<Restaurant> restaurants = restaurantRepository.findAll();

        // Zamówienie 1: Jan Kowalski - Pizza
        createOrder(customers.get(0), restaurants.get(0), "ul. Przykładowa 1, 00-001 Warszawa",
                OrderStatus.DELIVERED, -2,
                new OrderItemData(1L, 2), // 2x Pizza Margherita
                new OrderItemData(2L, 1)  // 1x Pizza Pepperoni
        );

        // Zamówienie 2: Anna Nowak - Sushi
        createOrder(customers.get(1), restaurants.get(1), "ul. Testowa 5, 00-002 Kraków",
                OrderStatus.DELIVERED, -5,
                new OrderItemData(11L, 1), // 1x California Roll
                new OrderItemData(12L, 1), // 1x Salmon Nigiri
                new OrderItemData(13L, 1)  // 1x Dragon Roll
        );

        // Zamówienie 3: Piotr Wiśniewski - Burger
        createOrder(customers.get(2), restaurants.get(2), "ul. Główna 10, 30-001 Kraków",
                OrderStatus.DELIVERED, -3,
                new OrderItemData(21L, 2), // 2x Classic Burger
                new OrderItemData(26L, 2), // 2x Frytki
                new OrderItemData(29L, 2)  // 2x Milkshake
        );

        // Zamówienie 4: Maria Wójcik - Thai
        createOrder(customers.get(3), restaurants.get(3), "ul. Kwiatowa 15, 50-001 Wrocław",
                OrderStatus.OUT_FOR_DELIVERY, 0,
                new OrderItemData(31L, 2), // 2x Pad Thai
                new OrderItemData(32L, 1), // 1x Green Curry
                new OrderItemData(35L, 1)  // 1x Spring Rolls
        );

        // Zamówienie 5: Tomasz Kamiński - Mexican
        createOrder(customers.get(4), restaurants.get(4), "ul. Słoneczna 20, 80-001 Gdańsk",
                OrderStatus.PREPARING, 0,
                new OrderItemData(39L, 3), // 3x Tacos al Pastor
                new OrderItemData(41L, 1), // 1x Quesadilla
                new OrderItemData(42L, 1)  // 1x Nachos Supreme
        );

        // Zamówienie 6: Karolina Lewandowska - Chinese
        createOrder(customers.get(5), restaurants.get(5), "ul. Leśna 7, 60-001 Poznań",
                OrderStatus.CONFIRMED, 0,
                new OrderItemData(47L, 1), // 1x Kung Pao Chicken
                new OrderItemData(48L, 1), // 1x Sweet & Sour Pork
                new OrderItemData(49L, 2)  // 2x Fried Rice
        );

        // Zamówienie 7: Michał Zieliński - Kebab
        createOrder(customers.get(6), restaurants.get(6), "ul. Parkowa 12, 90-001 Łódź",
                OrderStatus.PENDING, 0,
                new OrderItemData(55L, 2), // 2x Kebab w bułce
                new OrderItemData(56L, 1), // 1x Kebab w tortilli
                new OrderItemData(61L, 2)  // 2x Ayran
        );

        // Zamówienie 8: Magdalena Szymańska - Italian Pasta
        createOrder(customers.get(7), restaurants.get(7), "ul. Morska 3, 70-001 Szczecin",
                OrderStatus.DELIVERED, -1,
                new OrderItemData(62L, 1), // 1x Spaghetti Bolognese
                new OrderItemData(63L, 1), // 1x Fettuccine Alfredo
                new OrderItemData(68L, 2)  // 2x Bruschetta
        );

        // Zamówienie 9: Krzysztof Woźniak - Vegan
        createOrder(customers.get(8), restaurants.get(8), "ul. Górska 8, 40-001 Katowice",
                OrderStatus.DELIVERED, -4,
                new OrderItemData(70L, 2), // 2x Buddha Bowl
                new OrderItemData(71L, 1), // 1x Vegan Burger
                new OrderItemData(75L, 1)  // 1x Raw Cake
        );

        // Zamówienie 10: Agnieszka Dąbrowska - BBQ
        createOrder(customers.get(9), restaurants.get(9), "ul. Rzeczna 25, 85-001 Bydgoszcz",
                OrderStatus.OUT_FOR_DELIVERY, 0,
                new OrderItemData(78L, 1), // 1x Pulled Pork
                new OrderItemData(79L, 1), // 1x Ribs
                new OrderItemData(83L, 2), // 2x Coleslaw
                new OrderItemData(85L, 2)  // 2x Mac & Cheese
        );
    }

    @Getter
    @AllArgsConstructor
    private static class OrderItemData {
        private Long menuItemId;
        private Integer quantity;
    }

    private void createOrder(Customer customer, Restaurant restaurant, String deliveryAddress,
                             OrderStatus status, int daysOffset, OrderItemData... items) {
        Order order = Order.builder()
                .orderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .status(status)
                .orderDate(LocalDateTime.now().plusDays(daysOffset))
                .deliveryAddress(deliveryAddress)
                .customer(customer)
                .restaurant(restaurant)
                .orderItems(new ArrayList<>())
                .build();

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (OrderItemData itemData : items) {
            MenuItem menuItem = menuItemRepository.findById(itemData.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException("MenuItem not found: " + itemData.getMenuItemId()));

            BigDecimal itemPrice = menuItem.getPrice().multiply(BigDecimal.valueOf(itemData.getQuantity()));
            totalPrice = totalPrice.add(itemPrice);

            OrderItem orderItem = OrderItem.builder()
                    .quantity(itemData.getQuantity())
                    .price(menuItem.getPrice())
                    .order(order)
                    .menuItem(menuItem)
                    .build();

            order.getOrderItems().add(orderItem);
        }

        order.setTotalPrice(totalPrice);
        orderRepository.save(order);
    }

    private Restaurant createAndSaveRestaurant(String name, String description, String cuisineType,
                                               double rating, String imageUrl) {
        Restaurant restaurant = Restaurant.builder()
                .name(name)
                .description(description)
                .cuisineType(cuisineType)
                .rating(rating)
                .imageUrl(imageUrl)
                .build();
        return restaurantRepository.save(restaurant);
    }

    private MenuItem createMenuItem(String name, String description, String price,
                                    String category, Restaurant restaurant) {
        return MenuItem.builder()
                .name(name)
                .description(description)
                .price(new BigDecimal(price))
                .category(category)
                .available(true)
                .restaurant(restaurant)
                .build();
    }

    private Customer createCustomer(String firstName, String lastName, String email,
                                    String phone, String address) {
        return Customer.builder()
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .phone(phone)
                .address(address)
                .build();
    }
}