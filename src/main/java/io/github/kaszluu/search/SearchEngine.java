package io.github.kaszluu.search;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import io.github.kaszluu.index.InvertedIndex;
import io.github.kaszluu.model.Document;
import io.github.kaszluu.text.Tokenizer;

public class SearchEngine {
    private InvertedIndex index;
    private Tokenizer tokenizer;
    private Map<Integer, Document> documents;
    private int nextDocId;


    public SearchEngine(InvertedIndex index) {
        this.index = Objects.requireNonNull(index, "The index must be not null");
        tokenizer = new Tokenizer();
        documents = new HashMap<>();
        nextDocId = 1;
    }

    public List<Document> search(List<String> queryTerms, int k) {
        if (queryTerms == null) return List.of();
        var scores = index.scoreQuery(queryTerms);
        List<Integer> topIds = index.topK(scores, k);
        List<Document> result = new ArrayList<>();
        for (int docId: topIds) {
            Document d = documents.get(docId);
            if (d==null) continue;
            result.add(d);
        }
        return result;
    }

    public List<Document> search(String query, int k) {
        List<String> terms = tokenizer.tokenize(query);
        return search(terms, k);
    }

    public List<String> searchFileNames(String query, int k) {
        List<Document> docs = search(query, k);
        List<String> result = new ArrayList<>();
        for (Document doc: docs) {
            result.add(doc.getFileName());
        }
        return result;
    }

    public void indexDocument(int docId, String content) {
        List<String> tokens = tokenizer.tokenize(content);
        index.addDocumentTokens(docId, tokens);
    }

    public void indexDirectory(Path path) throws IOException {
        if (path == null) throw new IllegalArgumentException("Path must be not null.");
        
        try (var paths = Files.list(path)) {
            for (Path file: paths.filter(Files::isRegularFile).toList()) {
                registerDocument(nextDocId, file);
                String content = Files.readString(file);
                indexDocument(nextDocId, content);
                nextDocId++;
            }
        }
    }

 

    public void registerDocument(int docId, Path path) {
        Document document = new Document(docId, path);
        documents.put(docId, document);
    }

    public Document getDocument(int docId) {
        return documents.get(docId);
    }

    public int getRegisteredCount() {
        return documents.size();
    }
}
