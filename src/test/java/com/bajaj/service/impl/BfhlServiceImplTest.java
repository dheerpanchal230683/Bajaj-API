package com.bajaj.service.impl;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BfhlServiceImpl.
 */
class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    @Test
    @DisplayName("Should categorize mixed input correctly")
    void testProcessData_MixedInput() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("1", "2", "3", "a", "b", "@"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("dheer_panchal_07112005", response.getUserId());
        assertEquals(List.of("2"), response.getEvenNumbers());
        assertEquals(Arrays.asList("1", "3"), response.getOddNumbers());
        assertEquals(Arrays.asList("A", "B"), response.getAlphabets());
        assertEquals(List.of("@"), response.getSpecialCharacters());
        assertEquals(6, response.getSumOfNumbers());
    }

    @Test
    @DisplayName("Should return correct even and odd arrays")
    void testProcessData_NumberCategorization() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("10", "15", "20", "25", "30"));
        BfhlResponse response = service.processData(request);

        assertEquals(Arrays.asList("10", "20", "30"), response.getEvenNumbers());
        assertEquals(Arrays.asList("15", "25"), response.getOddNumbers());
        assertEquals(100, response.getSumOfNumbers());
    }

    @Test
    @DisplayName("Should convert alphabets to uppercase")
    void testProcessData_AlphabetsUppercase() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "B", "c", "D"));
        BfhlResponse response = service.processData(request);

        assertEquals(Arrays.asList("A", "B", "C", "D"), response.getAlphabets());
    }

    @Test
    @DisplayName("Should identify special characters")
    void testProcessData_SpecialCharacters() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("@", "#", "$", "!", "1", "a"));
        BfhlResponse response = service.processData(request);

        assertEquals(Arrays.asList("@", "#", "$", "!"), response.getSpecialCharacters());
    }

    @Test
    @DisplayName("Should compute sum of numbers correctly")
    void testProcessData_SumOfNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("5", "10", "15", "a", "@"));
        BfhlResponse response = service.processData(request);

        assertEquals(30, response.getSumOfNumbers());
    }

    @Test
    @DisplayName("Should return zero sum when no numbers present")
    void testProcessData_NoNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "b", "@"));
        BfhlResponse response = service.processData(request);

        assertEquals(0, response.getSumOfNumbers());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getOddNumbers().isEmpty());
    }

    @Test
    @DisplayName("Should handle empty data list")
    void testProcessData_EmptyList() {
        BfhlRequest request = new BfhlRequest(Collections.emptyList());
        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals(0, response.getSumOfNumbers());
        assertEquals("", response.getAlternatingCapsReverse());
    }

    @Test
    @DisplayName("Should generate alternating caps in reverse order")
    void testProcessData_AlternatingCapsReverse() {
        // Input alphabets: a, b, c -> concatenated: "abc" -> reversed: "cba" -> alternating: "cBa"
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "b", "c"));
        BfhlResponse response = service.processData(request);

        assertEquals("cBa", response.getAlternatingCapsReverse());
    }

    @Test
    @DisplayName("Should generate alternating caps reverse with longer input")
    void testProcessData_AlternatingCapsReverse_Longer() {
        // Input: a, b, c, d -> concatenated: "abcd" -> reversed: "dcba" -> alternating: "dCbA"
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "b", "c", "d"));
        BfhlResponse response = service.processData(request);

        assertEquals("dCbA", response.getAlternatingCapsReverse());
    }

    @Test
    @DisplayName("Should always include user identity fields")
    void testProcessData_UserIdentity() {
        BfhlRequest request = new BfhlRequest(List.of("1"));
        BfhlResponse response = service.processData(request);

        assertEquals("dheer_panchal_07112005", response.getUserId());
        assertEquals("dheerpanchal230683@acropolis.in", response.getEmail());
        assertEquals("0827CI231035", response.getRollNumber());
    }

    @Test
    @DisplayName("Should handle negative numbers")
    void testProcessData_NegativeNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("-2", "-3", "4"));
        BfhlResponse response = service.processData(request);

        assertEquals(Arrays.asList("-2", "4"), response.getEvenNumbers());   // Both -2 and 4 are even
        assertTrue(response.getOddNumbers().contains("-3"));
        assertEquals(-1, response.getSumOfNumbers());
    }

    @Test
    @DisplayName("Should handle only special characters")
    void testProcessData_OnlySpecialCharacters() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("@", "#", "$", "!!", "**"));
        BfhlResponse response = service.processData(request);

        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals(5, response.getSpecialCharacters().size());
    }
}
