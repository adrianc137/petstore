package org.logius.petstore;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/pets")
public class PetController {

    @Operation(summary = "Get a list of pets", description = "Retrieve a list of pets available in the store",
        security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "A list of pets"),
        @ApiResponse(responseCode = "401", description = "Unauthorized"),
        @ApiResponse(responseCode = "403", description = "Forbidden"),
        @ApiResponse(responseCode = "404", description = "Not Found"),
        @ApiResponse(responseCode = "406", description = "Not Acceptable"),
        @ApiResponse(responseCode = "429", description = "Too Many Requests")
    })
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getPets(
            @RequestHeader(value = "Authorization", required = true) String authorizationHeader
    ) {
        if (!isValidBearerToken(authorizationHeader)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Unauthorized", 401));
        }

        List<Pet> pets = Arrays.asList(
                new Pet(1, "Charlie", "dog"),
                new Pet(2, "Mittens", "cat"),
                new Pet(3, "Tweety", "bird")
        );

        return ResponseEntity.ok(pets);
    }

    private boolean isValidBearerToken(String header) {
        if (header == null || !header.startsWith("Bearer ")) return false;
        String token = header.substring(7);
        return "example-secure-token".equals(token); // Replace with secure check in real app
    }
} 
