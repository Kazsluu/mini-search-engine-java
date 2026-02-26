package io.github.kaszluu.index;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class InvertedIndex {
    private Map<String, Map<Integer, Integer>> index;
    private int documentCount;


    public InvertedIndex() {
        index = new HashMap<>();
        documentCount = 0;
    }

    public int getDocumentCount() {
        return documentCount;
    }

    public void addTerm(String term, int docId) {
        if (term == null || term.trim().isEmpty()) return;

        if (!index.containsKey(term)) {
            index.put(term, new HashMap<>());
        }
        Map<Integer, Integer> postings = index.get(term);
        int current = postings.getOrDefault(docId, 0);
        postings.put(docId, current + 1);
    }

    public void addDocumentTokens(int docId, List<String> tokens) {
        if (tokens != null) {
            documentCount++;
            for (String token: tokens) {
                addTerm(token, docId);
            }
            
        }
    }
    
    public Set<Integer> getDocuments(String term) {
        if (!index.containsKey(term)) {
            return new HashSet<>();
        } 
        return new HashSet<>(index.get(term).keySet());
    }
 
    public Map<Integer, Integer> getPostings(String term) {
        if (!index.containsKey(term)) return new HashMap<>();
        return new HashMap<>(index.get(term));
    }

    public int df(String term) {
        if (!index.containsKey(term)) return 0;
        return index.get(term).size();
    }

    public double idf(String term) {
        if (documentCount == 0) return 0.0;
        return Math.log((documentCount + 1.0)/(df(term) + 1.0)) + 1.0;
    }

    public Map<Integer, Double> scoreQuery(List<String> queryTerms) {
        if (queryTerms == null) return new HashMap<>();
        
        Map<Integer, Double> scores = new HashMap<>();
        
        for (String term: queryTerms) {
            if (term == null || term.trim().isEmpty()) continue;
            
            double idf = idf(term);
            Map<Integer, Integer> postings = getPostings(term);

            for (Map.Entry<Integer,Integer> m: postings.entrySet()) {
                int docId = m.getKey();
                int tf = m.getValue();

                double currentScore = scores.getOrDefault(docId, 0.0);
                scores.put(docId, currentScore + tf * idf);
            }
        }
        return scores;
    }

    public List<Integer> topK(Map<Integer, Double> scores, int k) {
        if (scores == null || k <= 0 ) return new ArrayList<>();

        List<Map.Entry<Integer, Double>> entries = new ArrayList<>(scores.entrySet());
        entries.sort((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()));

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < Math.min(k, entries.size()); i++) {
            result.add(entries.get(i).getKey());
        }

        return result;
    }

}
