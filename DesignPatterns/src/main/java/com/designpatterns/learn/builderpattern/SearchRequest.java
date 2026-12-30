package com.designpatterns.learn.builderpattern;

public class SearchRequest {
    private final String tenantId;
    private final int pageNumber;
    private final int pageSize;
    private final String applicationId;
    private final String searchText;

    private SearchRequest(Builder builder) {
        tenantId = builder.tenantId;
        pageNumber = builder.pageNumber;
        pageSize = builder.pageSize;
        applicationId = builder.applicationId;
        searchText = builder.searchText;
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

    public String getApplicationId() {
        return applicationId;
    }

    public String getSearchText() {
        return searchText;
    }

    public static class Builder {
        private String tenantId;
        private int pageNumber;
        private int pageSize;
        private String applicationId;
        private String searchText;

        public Builder() {
            tenantId = "";
            pageNumber = 0;
            pageSize = 0;
            applicationId = "";
            searchText = "";
        }

        public Builder tenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        public Builder pageNumber(int pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder applicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }

        public Builder searchText(String searchText) {
            this.searchText = searchText;
            return this;
        }

        public SearchRequest build() {
            return new SearchRequest(this);
        }
    }
}

class Java {
    public static void main(String[] args) {
        SearchRequest request = new SearchRequest.Builder()
                .tenantId("123")
                .pageNumber(1)
                .pageSize(5000)
                .searchText("testing")
                .applicationId("APPID")
                .build();

        System.out.println(request.getTenantId());
    }
}
