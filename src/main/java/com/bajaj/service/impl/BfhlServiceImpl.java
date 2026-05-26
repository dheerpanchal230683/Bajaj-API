package com.bajaj.service.impl;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;
import com.bajaj.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the BfhlService interface.
 * Contains the core business logic for processing input arrays.
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "dheer_panchal_07112005";
    private static final String EMAIL = "dheerpanchal230683@acropolis.in";
    private static final String ROLL_NUMBER = "0827CI231035";

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        int sumOfNumbers = 0;
        StringBuilder alphaChars = new StringBuilder();

        for (String item : data) {
            if (item == null || item.isEmpty()) {
                continue;
            }

            // Check if the item is a number (integer)
            if (isNumber(item)) {
                int num = Integer.parseInt(item);
                sumOfNumbers += num;
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabet(item)) {
                // Single alphabet character
                alphabets.add(item.toUpperCase());
                alphaChars.append(item);
            } else {
                // Everything else is a special character
                specialCharacters.add(item);
            }
        }

        // Build alternating caps reverse string
        String alternatingCapsReverse = buildAlternatingCapsReverse(alphaChars.toString());

        return BfhlResponse.builder()
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .isSuccess(true)
                .evenNumbers(evenNumbers)
                .oddNumbers(oddNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sumOfNumbers(sumOfNumbers)
                .alternatingCapsReverse(alternatingCapsReverse)
                .build();
    }

    /**
     * Checks if a string represents a valid integer number.
     */
    private boolean isNumber(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Checks if a string is a single alphabetical character.
     */
    private boolean isAlphabet(String s) {
        return s.length() == 1 && Character.isLetter(s.charAt(0));
    }

    /**
     * Concatenates all alphabetical characters, reverses the order,
     * and applies alternating caps (first char lowercase, second uppercase, etc.)
     *
     * Example: input "a,b,c" -> reversed "cba" -> alternating caps "cBa"
     */
    private String buildAlternatingCapsReverse(String alphaStr) {
        if (alphaStr == null || alphaStr.isEmpty()) {
            return "";
        }

        // Reverse the string
        String reversed = new StringBuilder(alphaStr).reverse().toString();

        // Apply alternating caps
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toLowerCase(c));
            } else {
                result.append(Character.toUpperCase(c));
            }
        }
        return result.toString();
    }
}
