package com.designpatterns.learn.strategypattern;

import java.util.List;

public interface SearchStrategy {
    List<String> search(String term);
}
