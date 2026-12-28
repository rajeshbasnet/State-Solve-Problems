package com.designpatterns.learn;

import com.designpatterns.learn.strategypattern.FilingSearchStrategy;
import com.designpatterns.learn.strategypattern.FormSearchStrategy;
import com.designpatterns.learn.strategypattern.SearchContextService;
import com.designpatterns.learn.strategypattern.SearchStrategy;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        SearchStrategy formSearchStrategy = new FormSearchStrategy();
        SearchStrategy filingSearchStrategy = new FilingSearchStrategy();
        SearchContextService searchContextService = new SearchContextService();

        String term = "testing";

        searchContextService.setSearchStrategy(formSearchStrategy);
        List<String> results = searchContextService.searchDocumentsByTerm(term);
    }
}
