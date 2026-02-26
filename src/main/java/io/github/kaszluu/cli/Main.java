package io.github.kaszluu.cli;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

import io.github.kaszluu.index.InvertedIndex;
import io.github.kaszluu.search.SearchEngine;

public class Main {
    public static void main(String[] args) throws IOException {
        InvertedIndex index = new InvertedIndex();
        SearchEngine engine = new SearchEngine(index);
        engine.indexDirectory(Paths.get("docs"));

        int k = 5;

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Search => ");
            
            String query = sc.nextLine().trim();

            if (query.equals("exit")) break;
            if (query.isEmpty()) continue;

            System.out.println(engine.searchFileNames(query, k) + "\n");
        }

        sc.close();
    }
}