package com.designpatterns.learn.specification;

import com.designpatterns.learn.specification.search.CustomQueryBuilder;
import com.designpatterns.learn.specification.search.QueryBuilder;
import com.designpatterns.learn.specification.specs.QuerySpecs;

public class SearchService {
    public static void main(String[] args) {
        var customQueryBuilder = new CustomQueryBuilder();

        QuerySpecs first = q -> q.query(new QueryBuilder().queryString("Apple", "productName"));
        QuerySpecs second = q -> q.query(new QueryBuilder().queryString("Ball", "productName"));

        var finalSpec = first.and(second);
        finalSpec.applyTo(customQueryBuilder);

        System.out.println(customQueryBuilder.build());
    }
}
