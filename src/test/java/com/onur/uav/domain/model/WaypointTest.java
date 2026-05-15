package com.onur.uav.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WaypointTest {
    @Test
    void shouldCreateWaypointWithValidValues(){
        Waypoint waypoint = new Waypoint(
                "WP-001",
                40.9923,
                29.1245,
                1200.0,
                1
        );

        assertEquals("WP-001", waypoint.getId());
        assertEquals(40.9923, waypoint.getLatitude());
        assertEquals(29.1245, waypoint.getLongitude());
        assertEquals(1200.0, waypoint.getTargetAltitudeMeters());
        assertEquals(1, waypoint.getSequenceNumber());
    }

    @Test
    void shouldThrowExceptionWhenLatitudeIsLessThanMinus90(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Waypoint("WP-001", -91.0, 29.1245, 1200.0, 1)
        );

        assertEquals("Latitude must be between -90 and 90", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenLatitudeIsGreaterThan90(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Waypoint("WP-001", 91.0, 29.1245, 1200.0, 1)
        );

        assertEquals("Latitude must be between -90 and 90", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenLongitudeIsLessThanMinus180(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Waypoint("WP-001", 40.9923, -181.0, 1200.0, 1)
        );

        assertEquals("Longitude must be between -180 and 180", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenLongitudeIsGreaterThan180(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Waypoint("WP-001", 40.9923, 181.0, 1200.0, 1)
        );

        assertEquals("Longitude must be between -180 and 180", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenAltitudeIsNegative(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Waypoint("WP-001", 40.9923, 29.1245, -100.0, 1)
        );

        assertEquals("Target altitude cannot be negative", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenSequenceNumberIsZeroOrNegative(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 0)
        );

        assertEquals("Sequence number must be greater than zero", exception.getMessage());
    }
}
