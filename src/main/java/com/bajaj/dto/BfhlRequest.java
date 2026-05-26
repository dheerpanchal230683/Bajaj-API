package com.bajaj.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Request DTO for the BFHL endpoint.
 * Accepts an array of mixed data (numbers, alphabets, special characters).
 */
public class BfhlRequest {

    @NotNull(message = "data field is required and must not be null")
    @JsonProperty("data")
    private List<String> data;

    public BfhlRequest() {
    }

    public BfhlRequest(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
