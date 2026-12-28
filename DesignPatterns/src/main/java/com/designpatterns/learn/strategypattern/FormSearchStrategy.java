package com.designpatterns.learn.strategypattern;

import java.util.Collections;
import java.util.List;

public class FormSearchStrategy implements SearchStrategy {

    public static final String SEARCHABLE_ALIAS_NAME = "PUBLIC_FORMS";

    @Override
    public List<String> search(String term) {
        // Search forms from OpenSearch using index
        return Collections.emptyList();
    }
}
