package com.designpatterns.learn.builderpattern;

public class SearchRequestFluent {
    private String tenantId;
    private int pageNumber;
    private int pageSize;
    private String searchText;

    SearchRequestFluent() {
        tenantId = "";
        pageNumber = 0;
        pageSize = 0;
        searchText = "";
    }

    public SearchRequestFluent tenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public SearchRequestFluent pageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public SearchRequestFluent pageSize(int pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public SearchRequestFluent searchText(String searchText) {
        this.searchText = searchText;
        return this;
    }

    public String getTenantId() {
        return tenantId;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public String getSearchText() {
        return searchText;
    }
}


class Main {
    public static void main(String[] args) {
        SearchRequestFluent request1 = new SearchRequestFluent()
                .tenantId("166326")
                .pageNumber(1)
                .pageSize(5000)
                .searchText("hello world");


        SearchRequestFluent request2 = new SearchRequestFluent()
                .tenantId("166326")
                .pageNumber(1)
                .pageSize(5000)
                .searchText("hello world");

        System.out.println(request1);
        System.out.println(request2);
    }
}