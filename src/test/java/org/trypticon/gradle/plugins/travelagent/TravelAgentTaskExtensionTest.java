package org.trypticon.gradle.plugins.travelagent;

import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.provider.Provider;
import org.gradle.api.specs.Spec;
import org.gradle.api.specs.Specs;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TravelAgentTaskExtensionTest {

    @Mock
    private TravelAgentExtension globalExtension;

    @Mock
    private ObjectFactory objectFactory;

    @InjectMocks
    private TravelAgentTaskExtension travelAgentTaskExtension;

    @BeforeEach
    void setup() {
        when(globalExtension.getEnabled()).thenReturn(true);
        when(globalExtension.getAvailableTrips()).thenReturn(new ArrayList<>());
        when(objectFactory.property(any())).thenReturn(mock(Property.class));
        when(objectFactory.listProperty(any())).thenReturn(mock(ListProperty.class));
    }

    @Test
    void testGetEnabled() {
        Property<Boolean> enabled = travelAgentTaskExtension.getEnabled();
        assertEquals(true, enabled.get());
    }

    @Test
    void testGetAvailableTrips() {
        ListProperty<Trip> availableTrips = travelAgentTaskExtension.getAvailableTrips();
        assertTrue(availableTrips.get().isEmpty());
    }

    @Test
    void testGetAcceptableTrips() {
        Provider<List<Trip>> acceptableTrips = travelAgentTaskExtension.getAcceptableTrips();
        assertTrue(acceptableTrips.get().isEmpty());
    }

    @Test
    void testKnownFailing() {
        Spec<Trip> spec = mock(Spec.class);
        travelAgentTaskExtension.knownFailing(spec);
        verify(spec, times(1));
    }

    @Test
    void testSuggestTrip() {
        List<Trip> trips = new ArrayList<>();
        trips.add(mock(Trip.class));
        trips.add(mock(Trip.class));
        when(travelAgentTaskExtension.getAcceptableTrips().get()).thenReturn(trips);
        Trip suggestedTrip = travelAgentTaskExtension.suggestTrip();
        assertTrue(trips.contains(suggestedTrip));
    }

    @Test
    void testSuggestTripEmptyList() {
        when(travelAgentTaskExtension.getAcceptableTrips().get()).thenReturn(new ArrayList<>());
        assertThrows(IndexOutOfBoundsException.class, () -> travelAgentTaskExtension.suggestTrip());
    }

    @Test
    void testSuggestTripNullList() {
        when(travelAgentTaskExtension.getAcceptableTrips().get()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> travelAgentTaskExtension.suggestTrip());
    }
}