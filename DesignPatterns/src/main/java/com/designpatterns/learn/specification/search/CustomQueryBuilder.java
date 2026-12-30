package com.designpatterns.learn.specification.search;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class CustomQueryBuilder implements SearchQueryBuilder {

    private final Map<String, List<QueryBuilder>> source = new HashMap<>();
    private final List<QueryBuilder> queries = new LinkedList<QueryBuilder>();

    public CustomQueryBuilder query(QueryBuilder queryBuilder) {
        queries.add(queryBuilder);
        return this;
    }

    public CustomQueryBuilder build() {
        source.put("query", queries);
        return this;
    }

    @Override
    public String toString() {
        return source.toString();
    }
}
