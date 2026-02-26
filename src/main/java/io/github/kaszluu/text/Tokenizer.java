package io.github.kaszluu.text;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Tokenizer {
    Set<String> stopwords = Set.of("is", "the", "and", "le" , "la", "un" ,"de" ,"des");
    
    public List<String> tokenize(String text) {
        if (text == null) return List.of();
        text = text.toLowerCase();
        text = text.replaceAll("[^a-z0-9]", " ");
        String[] parts = text.split("\\s+");
        List<String> result = new ArrayList<>();

        for (String word: parts) {
            if (word.isEmpty() || stopwords.contains(word)) continue;
            result.add(word);
        }
        return result;
    }
}
