package com.designpatterns.learn.strategypattern;

import java.util.Collections;
import java.util.List;

public class FilingSearchStrategy implements SearchStrategy {

    public static final String SEARCHABLE_ALIAS_NAME = "PUBLIC_FILINGS";

    @Override
    public List<String> search(String term) {
        // Search filings from OpenSearch using index name
        return Collections.emptyList();
    }
}
