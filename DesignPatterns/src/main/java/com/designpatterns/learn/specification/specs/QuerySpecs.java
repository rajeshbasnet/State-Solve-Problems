package com.designpatterns.learn.specification.specs;

import com.designpatterns.learn.specification.search.CustomQueryBuilder;

@FunctionalInterface
public interface QuerySpecs {
    void applyTo(CustomQueryBuilder queryBuilder);

    default QuerySpecs and(QuerySpecs querySpecs) {
        return query -> {
            this.applyTo(query);
            querySpecs.applyTo(query);
        };
    }

    static QuerySpecs none() {
        return query -> {};
    }
}