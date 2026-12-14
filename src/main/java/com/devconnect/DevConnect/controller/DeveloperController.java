
package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.service.DeveloperService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    // Constructor Injection
    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    // GET: Retrieve all developers
    @GetMapping
    public ResponseEntity<List<DeveloperResponseDTO>> getAllDevelopers() {

        List<DeveloperResponseDTO> developers =
                developerService.getAllDevelopers();

        if (developers == null || developers.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(developers);
    }

    // GET: Retrieve developer by ID
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> getDeveloperByID(
            @PathVariable Long id) {

        DeveloperResponseDTO responseDTO =
                developerService.getDeveloperByID(id);

        if (responseDTO == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(responseDTO);
    }

    // GET: Search developers by skill
    @GetMapping("/search")
    public ResponseEntity<List<DeveloperResponseDTO>> getDevelopersBySkill(
            @RequestParam String skill) {

        List<DeveloperResponseDTO> developers =
                developerService.getDevelopersBySkill(skill);

        if (developers == null || developers.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(developers);
    }

    // POST: Create a developer
    @PostMapping
    public ResponseEntity<DeveloperResponseDTO> addDeveloper(
            @Valid @RequestBody CreateDeveloperRequestDTO request) {

        DeveloperResponseDTO responseDTO =
                developerService.addDeveloper(request);

        if (responseDTO == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    // PUT: Replace developer details
    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> replaceDeveloper(
            @PathVariable Long id,
            @Valid @RequestBody CreateDeveloperRequestDTO request) {

        DeveloperResponseDTO responseDTO =
                developerService.replaceDeveloper(id, request);

        if (responseDTO == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(responseDTO);
    }

    // PATCH: Partially update developer details
    @PatchMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> updateDeveloper(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updatedValues) {

        if (updatedValues == null || updatedValues.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        DeveloperResponseDTO responseDTO =
                developerService.updateDeveloper(id, updatedValues);

        if (responseDTO == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(responseDTO);
    }
}
