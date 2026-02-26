package io.github.kaszluu.model;

import java.nio.file.Path;
import java.util.Objects;

public class Document {
    private Path path;
    private int id;

    public Document(int id, Path path) {
        this.id = id;
        this.path = Objects.requireNonNull(path, "Path must be not null");
    }

    public int getId() {
        return id;
    }
    
    public Path getPath() {
        return path;
    }
    
    public String getFileName() {
       return path.getFileName().toString();
    }
    
    @Override
    public String toString() {
        return "Document{id=" + id + ", name=" + getFileName() + ", path=" + path + "}";
    }
}
