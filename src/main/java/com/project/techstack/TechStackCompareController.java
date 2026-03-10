package com.project.techstack;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/tech-stack")
public class TechStackCompareController {

    private final TechStackCompareService techStackCompareService;

    public TechStackCompareController(TechStackCompareService techStackCompareService) {
        this.techStackCompareService = techStackCompareService;
    }

    @PostMapping("/compare")
    public ResponseEntity<TechStackCompareResponse> compare(
            @Valid @RequestBody TechStackCompareRequest request) {
        return ResponseEntity.ok(techStackCompareService.compare(request));
    }
}
