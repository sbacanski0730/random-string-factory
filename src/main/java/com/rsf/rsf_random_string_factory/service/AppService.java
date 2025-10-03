package com.rsf.rsf_random_string_factory.service;

import com.rsf.rsf_random_string_factory.repository.AppRepository;

import io.netty.util.internal.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.rsf.rsf_random_string_factory.AppRequest;
import com.rsf.rsf_random_string_factory.Permutations;
import com.rsf.rsf_random_string_factory.exceptions.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AppService implements IAppService {
    @Autowired
    private final RedisTemplate<String, String> redisTemplate;

    @Autowired
    private final AppRepository appRepository;

    @Override
    public String generatePermutations(AppRequest request) {
        int[] lengths = createArrayOfAllLengths(request.getMin(), request.getMax());

        int numberOfPossiblePermutations = Arrays.stream(lengths)
                .map(length -> countPossiblePermutations(request.getCharacters().length(), length)).sum();

        List<String> permutations = Arrays.stream(lengths)
                .mapToObj(length -> createPermutations(request.getCharacters(), length))
                .flatMap(Collection::stream)
                .toList();

        List<String> randomPermutations = ThreadLocalRandom.current()
                .ints(0, permutations.size())
                .distinct()
                .limit(request.getCombinations())
                .mapToObj(permutations::get)
                .toList();

        Permutations dbEntity = new Permutations(randomPermutations);
        this.appRepository.save(dbEntity);
        return dbEntity.getId();
    }

    @Override
    public Permutations getGeneratedPermutations(String permutationsId) throws ResourceNotFoundException {

        return this.appRepository.findById(permutationsId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("Permutations with id: \"%s\" not found", permutationsId)));
    }

    private List<String> createPermutations(String chars, int length) {
        List<String> s = Arrays.asList(chars.split(""));

        if (chars.length() == 0 || length == 0)
            return s;
        if (length == 1)
            return s;

        if (chars.length() == 1) {
            s.forEach(e -> s.add(e));
            return s;
        }

        List<String> permutations = new ArrayList<>();

        for (int i = 0; i < s.size(); i++) {
            String curr = s.get(i);
            List<String> rest = s.stream().filter(e -> e != curr).toList();

            List<String> possiblePerm = createPermutations(String.join("", rest), length
                    - 1);

            possiblePerm.forEach(e -> permutations.add(e.concat(curr)));
        }
        return permutations;
    }

    private int[] createArrayOfAllLengths(int minLength, int maxLength) {
        if (minLength == maxLength) {
            return new int[] { minLength };
        }
        int[] lengthsArray = new int[maxLength - minLength + 1];
        for (int i = 0; i < lengthsArray.length; i++) {
            lengthsArray[i] = minLength + i;
        }
        return lengthsArray;
    }

    private int countPossiblePermutations(int charactersNumber, int permutationLength) {
        return factorial(charactersNumber) / factorial(charactersNumber - permutationLength);
    }

    private int factorial(int n) {
        return (n == 1 || n == 0) ? 1 : n * factorial(n - 1);
    }
}
