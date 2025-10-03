package com.rsf.rsf_random_string_factory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rsf.rsf_random_string_factory.exceptions.ResourceNotFoundException;
import com.rsf.rsf_random_string_factory.service.IAppService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AppController {
    private final IAppService appService;

    @PostMapping("/generate-strings")
    public ResponseEntity<ApiResponse> acceptRequest(@RequestBody AppRequest request) {
        try {
            String permutations = this.appService.generatePermutations(request);
            return ResponseEntity.ok(new ApiResponse("Permutations accessible.", permutations));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @GetMapping("/currently-running-operations")
    public ResponseEntity<String> returnCurrentlyRunningServerOperations() {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("This endpoint is not implemented");
    }

    @GetMapping("/return-generated-strings/{permutationsId}")
    public ResponseEntity<ApiResponse> returnCreatedPermutations(@PathVariable String permutationsId) {
        try {
            Permutations permutations = this.appService.getGeneratedPermutations(permutationsId);
            return ResponseEntity.ok(new ApiResponse("Permutations found", permutations));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(e.getMessage(), null));
        }
    }
}
