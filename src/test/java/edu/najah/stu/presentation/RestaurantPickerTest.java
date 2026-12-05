package edu.najah.stu.presentation;

import edu.najah.stu.OrderTestData;
import edu.najah.stu.domain.Restaurant;
import edu.najah.stu.repository.InMemoryRestaurantRepository;
import edu.najah.stu.repository.RestaurantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The admin picks any restaurant from a numbered list.
 */
class RestaurantPickerTest {

    private String printed;

    private Optional<Restaurant> pick(RestaurantRepository restaurants, String answer) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Optional<Restaurant> chosen = new RestaurantPicker(restaurants, new Scanner(answer + "\n"),
                new PrintStream(output, true, StandardCharsets.UTF_8)).pick();
        printed = output.toString(StandardCharsets.UTF_8);
        return chosen;
    }

    @Test
    void listsEveryRestaurantAndPicksByNumber() {
        Optional<Restaurant> chosen = pick(OrderTestData.restaurants(), "2");

        assertTrue(printed.contains(" 1) Jaltah (manual-04)"), printed);
        assertTrue(printed.contains(" 2) Night Grill (manual-05)"), printed);
        assertTrue(printed.contains(" 3) Nafas (manual-06)"), printed);
        assertEquals("manual-05", chosen.orElseThrow().getId());
    }

    @Test
    void pressingEnterGoesBack() {
        assertEquals(Optional.empty(), pick(OrderTestData.restaurants(), ""));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "4", "two"})
    void aWrongAnswerShowsAnError(String answer) {
        assertEquals(Optional.empty(), pick(OrderTestData.restaurants(), answer));
        assertTrue(printed.contains("Error: Please choose a number from 1 to 3"), printed);
    }

    @Test
    void noRestaurantsMeansNothingToPick() {
        assertEquals(Optional.empty(), pick(new InMemoryRestaurantRepository(), "1"));
        assertTrue(printed.contains("There are no restaurants."));
    }

    @Test
    void needsARepository() {
        Scanner in = new Scanner("");
        PrintStream out = System.out;
        assertThrows(IllegalArgumentException.class, () -> new RestaurantPicker(null, in, out));
    }
}
