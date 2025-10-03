package com.rsf.rsf_random_string_factory.service;

import com.rsf.rsf_random_string_factory.AppRequest;
import com.rsf.rsf_random_string_factory.Permutations;
import com.rsf.rsf_random_string_factory.exceptions.ResourceNotFoundException;

public interface IAppService {
    String generatePermutations(AppRequest request);

    Permutations getGeneratedPermutations(String id) throws ResourceNotFoundException;
}
