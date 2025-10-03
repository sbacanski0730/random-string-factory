package com.rsf.rsf_random_string_factory;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@Data
@RedisHash("Permutation")
@NoArgsConstructor
public class Permutations {
    @Id
    private String id;
    private List<String> permutations;

    public Permutations(List<String> content) {
        this.permutations = content;
    }
}
