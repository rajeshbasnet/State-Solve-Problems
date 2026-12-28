package com.designpatterns.learn.strategypattern;

import java.util.List;

public class SearchContextService {
    private SearchStrategy searchStrategy;

    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
    }

    public List<String> searchDocumentsByTerm(String term) {
        return searchStrategy.search(term);
    }
}
