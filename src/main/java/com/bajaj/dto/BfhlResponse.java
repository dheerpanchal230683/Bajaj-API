package com.bajaj.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response DTO for the BFHL endpoint.
 * Contains categorized arrays, user identity, and computed values.
 */
public class BfhlResponse {

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("email")
    private String email;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("alphabets")
    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    @JsonProperty("sum_of_numbers")
    private int sumOfNumbers;

    @JsonProperty("alternating_caps_reverse")
    private String alternatingCapsReverse;

    public BfhlResponse() {
    }

    public BfhlResponse(String userId, String email, String rollNumber, boolean isSuccess, 
                        List<String> evenNumbers, List<String> oddNumbers, List<String> alphabets, 
                        List<String> specialCharacters, int sumOfNumbers, String alternatingCapsReverse) {
        this.userId = userId;
        this.email = email;
        this.rollNumber = rollNumber;
        this.isSuccess = isSuccess;
        this.evenNumbers = evenNumbers;
        this.oddNumbers = oddNumbers;
        this.alphabets = alphabets;
        this.specialCharacters = specialCharacters;
        this.sumOfNumbers = sumOfNumbers;
        this.alternatingCapsReverse = alternatingCapsReverse;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public boolean isSuccess() { return isSuccess; }
    public void setSuccess(boolean success) { isSuccess = success; }

    public List<String> getEvenNumbers() { return evenNumbers; }
    public void setEvenNumbers(List<String> evenNumbers) { this.evenNumbers = evenNumbers; }

    public List<String> getOddNumbers() { return oddNumbers; }
    public void setOddNumbers(List<String> oddNumbers) { this.oddNumbers = oddNumbers; }

    public List<String> getAlphabets() { return alphabets; }
    public void setAlphabets(List<String> alphabets) { this.alphabets = alphabets; }

    public List<String> getSpecialCharacters() { return specialCharacters; }
    public void setSpecialCharacters(List<String> specialCharacters) { this.specialCharacters = specialCharacters; }

    public int getSumOfNumbers() { return sumOfNumbers; }
    public void setSumOfNumbers(int sumOfNumbers) { this.sumOfNumbers = sumOfNumbers; }

    public String getAlternatingCapsReverse() { return alternatingCapsReverse; }
    public void setAlternatingCapsReverse(String alternatingCapsReverse) { this.alternatingCapsReverse = alternatingCapsReverse; }

    // Custom Builder Pattern
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String userId;
        private String email;
        private String rollNumber;
        private boolean isSuccess;
        private List<String> evenNumbers;
        private List<String> oddNumbers;
        private List<String> alphabets;
        private List<String> specialCharacters;
        private int sumOfNumbers;
        private String alternatingCapsReverse;

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder rollNumber(String rollNumber) {
            this.rollNumber = rollNumber;
            return this;
        }

        public Builder isSuccess(boolean isSuccess) {
            this.isSuccess = isSuccess;
            return this;
        }

        public Builder evenNumbers(List<String> evenNumbers) {
            this.evenNumbers = evenNumbers;
            return this;
        }

        public Builder oddNumbers(List<String> oddNumbers) {
            this.oddNumbers = oddNumbers;
            return this;
        }

        public Builder alphabets(List<String> alphabets) {
            this.alphabets = alphabets;
            return this;
        }

        public Builder specialCharacters(List<String> specialCharacters) {
            this.specialCharacters = specialCharacters;
            return this;
        }

        public Builder sumOfNumbers(int sumOfNumbers) {
            this.sumOfNumbers = sumOfNumbers;
            return this;
        }

        public Builder alternatingCapsReverse(String alternatingCapsReverse) {
            this.alternatingCapsReverse = alternatingCapsReverse;
            return this;
        }

        public BfhlResponse build() {
            return new BfhlResponse(userId, email, rollNumber, isSuccess, evenNumbers, oddNumbers, 
                                    alphabets, specialCharacters, sumOfNumbers, alternatingCapsReverse);
        }
    }
}
