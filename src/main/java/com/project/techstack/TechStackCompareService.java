package com.project.techstack;

import com.project.AiService;
import org.springframework.stereotype.Service;

@Service
public class TechStackCompareService {

    private final AiService aiService;

    public TechStackCompareService(AiService aiService) {
        this.aiService = aiService;
    }

    public TechStackCompareResponse compare(TechStackCompareRequest request) {
        String prompt = """
                You are a senior software architect with deep knowledge of industry trends.
                Compare the following two tech stacks for a software developer choosing what to learn:

                Tech Stack A: %s
                Tech Stack B: %s

                Provide a structured comparison covering:

                1. OVERVIEW
                   - Brief summary of each stack and its primary use case

                2. PROS & CONS
                   - 3 key advantages and 2 key disadvantages for each

                3. JOB MARKET
                   - Current demand, average salary range, and top industries hiring for each

                4. LEARNING CURVE
                   - Difficulty to get started, time to become productive, and available learning resources

                5. VERDICT
                   - A clear recommendation on which to choose based on different goals
                     (e.g. fastest job, long-term career, startup vs enterprise)

                Be direct and practical. Avoid generic advice.
                """.formatted(request.firstStack(), request.secondStack());

        String aiResponse = aiService.chat(prompt);
        return new TechStackCompareResponse(
                request.firstStack(),
                request.secondStack(),
                aiResponse
        );
    }
}
