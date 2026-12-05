package edu.najah.stu.presentation;

import edu.najah.stu.domain.Restaurant;
import edu.najah.stu.repository.RestaurantRepository;

import java.io.PrintStream;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Lets the admin pick any restaurant from a numbered list.
 */
public class RestaurantPicker {

    private final RestaurantRepository restaurants;
    private final ConsoleIO io;

    /**
     * Creates the picker.
     *
     * @param restaurants where the restaurants are stored; must not be null
     * @param in          where answers are read from; must not be null
     * @param out         where text is printed; must not be null
     */
    public RestaurantPicker(RestaurantRepository restaurants, Scanner in, PrintStream out) {
        if (restaurants == null) {
            throw new IllegalArgumentException("Restaurant repository must not be null");
        }
        this.restaurants = restaurants;
        this.io = new ConsoleIO(in, out);
    }

    /**
     * Shows every restaurant and reads the admin's choice.
     *
     * @return the chosen restaurant, or empty if the admin went back or typed a wrong number
     */
    public Optional<Restaurant> pick() {
        List<Restaurant> all = restaurants.findAll();
        if (all.isEmpty()) {
            io.println("There are no restaurants.");
            return Optional.empty();
        }
        io.println("Restaurants:");
        for (int i = 0; i < all.size(); i++) {
            io.println(" " + (i + 1) + ") " + all.get(i).getName() + " (" + all.get(i).getId() + ")");
        }
        String answer = io.answer("Choose a restaurant number (press Enter to go back):");
        if (answer.isEmpty()) {
            return Optional.empty();
        }
        try {
            int number = Integer.parseInt(answer);
            if (number >= 1 && number <= all.size()) {
                return Optional.of(all.get(number - 1));
            }
        } catch (NumberFormatException e) {
            // falls through to the error below
        }
        io.println("Error: Please choose a number from 1 to " + all.size());
        return Optional.empty();
    }
}
