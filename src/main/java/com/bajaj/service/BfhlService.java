package com.bajaj.service;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;

/**
 * Service interface for BFHL operations.
 * Defines the contract for processing input arrays.
 */
public interface BfhlService {

    /**
     * Processes the input array and returns categorized results.
     *
     * @param request the incoming request containing the data array
     * @return BfhlResponse with categorized data and computed values
     */
    BfhlResponse processData(BfhlRequest request);
}
