package com.designpatterns.learn.specification.search;

import java.util.HashMap;
import java.util.Map;

public class QueryBuilder {
    final Map<String, String> queryString = new HashMap<>();

    public QueryBuilder queryString(String query, String defaultField) {
        queryString.put("default_field", defaultField);
        queryString.put("query", query);
        return this;
    }

    @Override
    public String toString() {
        return queryString.toString();
    }
}
