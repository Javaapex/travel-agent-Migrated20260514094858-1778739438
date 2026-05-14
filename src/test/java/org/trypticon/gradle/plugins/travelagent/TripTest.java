package org.trypticon.gradle.plugins.travelagent;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class TripTest {

    @Test
    public void testConstructor() {
        Trip trip = new Trip("en", "US", "America/New_York");
        assertEquals("en", trip.getLanguage());
        assertEquals("US", trip.getCountry());
        assertEquals("America/New_York", trip.getTimeZone());
    }

    @Test
    public void testConstructorNullLanguage() {
        assertThrows(NullPointerException.class, () -> new Trip(null, "US", "America/New_York"));
    }

    @Test
    public void testConstructorNullCountry() {
        assertThrows(NullPointerException.class, () -> new Trip("en", null, "America/New_York"));
    }

    @Test
    public void testConstructorNullTimeZone() {
        assertThrows(NullPointerException.class, () -> new Trip("en", "US", null));
    }

    @Test
    public void testGetLanguage() {
        Trip trip = new Trip("en", "US", "America/New_York");
        assertEquals("en", trip.getLanguage());
    }

    @Test
    public void testGetCountry() {
        Trip trip = new Trip("en", "US", "America/New_York");
        assertEquals("US", trip.getCountry());
    }

    @Test
    public void testGetTimeZone() {
        Trip trip = new Trip("en", "US", "America/New_York");
        assertEquals("America/New_York", trip.getTimeZone());
    }

    @Test
    public void testToCommandLineArguments() {
        Trip trip = new Trip("en", "US", "America/New_York");
        List<String> arguments = List.copyOf(trip.toCommandLineArguments());
        assertEquals(3, arguments.size());
        assertEquals("-Duser.language=en", arguments.get(0));
        assertEquals("-Duser.country=US", arguments.get(1));
        assertEquals("-Duser.timezone=America/New_York", arguments.get(2));
    }

    @Test
    public void testToCommandLineArgumentsEmpty() {
        Trip trip = new Trip("", "", "");
        List<String> arguments = List.copyOf(trip.toCommandLineArguments());
        assertEquals(3, arguments.size());
        assertEquals("-Duser.language=", arguments.get(0));
        assertEquals("-Duser.country=", arguments.get(1));
        assertEquals("-Duser.timezone=", arguments.get(2));
    }

    @Test
    public void testToCommandLineArgumentsNullValues() {
        assertThrows(NullPointerException.class, () -> new Trip(null, null, null).toCommandLineArguments());
    }
}