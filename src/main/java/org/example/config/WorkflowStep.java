package org.example.config;

public enum WorkflowStep {
    HTTP_REQUEST,
    PARSE,
    MAP,
    FILTER;


    @Override
    public String toString() {
        return switch (this) {
            case HTTP_REQUEST -> "http";
            case MAP -> "map";
            case PARSE -> "parse";
            case FILTER -> "filter";
        };
    }
}
