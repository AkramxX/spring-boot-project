package com.project.techstack;

import jakarta.validation.constraints.NotBlank;

public record TechStackCompareRequest(

        @NotBlank(message = "First tech stack is required")
        String firstStack,

        @NotBlank(message = "Second tech stack is required")
        String secondStack
) {}
