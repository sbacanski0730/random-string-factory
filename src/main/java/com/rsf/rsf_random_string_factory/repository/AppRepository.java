package com.rsf.rsf_random_string_factory.repository;

import com.rsf.rsf_random_string_factory.Permutations;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppRepository extends CrudRepository<Permutations, String> {
}
