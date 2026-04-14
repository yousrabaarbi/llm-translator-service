package com.yousra.translator.service;

import com.yousra.translator.model.TranslationResponse;

public class TranslationService {

    private final LLMService llmService = new LLMService();

    public TranslationResponse translate(String text) {
        String translated = llmService.translateToDarija(text);
        return new TranslationResponse(text, translated);
    }
}