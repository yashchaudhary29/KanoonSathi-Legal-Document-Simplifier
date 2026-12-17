package com.example.KanoonSathiBackend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.KanoonSathiBackend.model.Analysis;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AiAnalysisService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Analysis generateAnalysis(Long documentId, String docType, String extractedText) {
        Analysis analysis = new Analysis();
        analysis.setDocumentId(documentId);

        try {
            if (apiKey == null || apiKey.isBlank()) {
                throw new RuntimeException("GEMINI API Key application.properties me nahi mili");
            }

            // Bade document ko truncate karo, warna Gemini 400 dega
            String safeText = extractedText == null ? "" : extractedText;
            if (safeText.length() > 12000) {
                safeText = safeText.substring(0, 12000);
            }

            String prompt = """
                    Tum ek legal document helper ho. Niche diye gaye %s document ka simple Hindi mein analysis karo.
                    Sirf valid JSON return karo (no markdown, no extra text) is format mein:
                    {
                      "summaryHindi": "max 450 chars simple Hindi summary",
                      "redFlags": "max 450 chars main red flags / risky points in Hindi",
                      "importDate": "YYYY-MM-DD"
                    }

                    Document Text:
                    %s
                    """.formatted(docType, safeText);

            String jsonString = callLlmApi(prompt);
            JsonNode node = objectMapper.readTree(jsonString);

            String summary = node.path("summaryHindi").asText("Summary available nahi hai.");
            String flags = node.path("redFlags").asText("Koi khas red flag nahi mila.");
            String dateStr = node.path("importDate").asText("");

            analysis.setSummaryHindi(summary.length() > 500 ? summary.substring(0, 500) : summary);
            analysis.setRedFlags(flags.length() > 500 ? flags.substring(0, 500) : flags);

            try {
                if (dateStr == null || dateStr.isBlank() || dateStr.equals("null")) {
                    analysis.setImportDates(LocalDate.now());
                } else {
                    analysis.setImportDates(LocalDate.parse(dateStr.trim()));
                }
            } catch (Exception ex) {
                analysis.setImportDates(LocalDate.now());
            }
        } catch (Exception e) {
            e.printStackTrace(); // Debugging ke liye, production me log use karna
            analysis.setSummaryHindi("AI analysis generate karne mein dikkat aayi.");
            analysis.setRedFlags("Please document dobara check karein.");
            analysis.setImportDates(LocalDate.now());
        }

        return analysis;
    }

    private String callLlmApi(String prompt) {
        // Model update: 2.5-flash abhi bhi chalta hai, naya model chahiye toh gemini-2.0-flash ya gemini-3-flash use karo
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

        Map<String, Object> body = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(
                    Map.of("text", prompt)
                ))
            ),
            "generationConfig", Map.of(
                "responseMimeType", "application/json",
                "temperature", 0.2
            )
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // Nayi AQ. wali key ke liye header zaroori hai
        headers.set("x-goog-api-key", apiKey);

        // FIX 1: Yahi pe error tha - HttpEntity> ki jagah HttpEntity<Map<String, Object>>
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
        try {
            JsonNode root = objectMapper.readTree(response.getBody());

            // Agar API ne error bheja ho toh
            if (root.has("error")) {
                throw new RuntimeException("Gemini Error: " + root.path("error").path("message").asText());
            }

            JsonNode candidates = root.path("candidates");
            if (candidates.isMissingNode() || !candidates.isArray() || candidates.size() == 0) {
                throw new RuntimeException("Gemini se koi response nahi aaya, content block ho gaya hoga");
            }

            String rawText = candidates.get(0)
                                 .path("content").path("parts").get(0)
                                 .path("text").asText("{}");

            // Agar phir bhi ```json aa jaye toh saaf karo
            rawText = rawText.replaceAll("```json", "").replaceAll("```", "").trim();

            // Agar AI ne aage-peeche extra text likh diya ho toh sirf { ... } wala part nikalo
            int start = rawText.indexOf("{");
            int end = rawText.lastIndexOf("}");
            if (start != -1 && end != -1 && end > start) {
                rawText = rawText.substring(start, end + 1);
            }

            return rawText;
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse LLM response: " + e.getMessage(), e);
        }
    }
}