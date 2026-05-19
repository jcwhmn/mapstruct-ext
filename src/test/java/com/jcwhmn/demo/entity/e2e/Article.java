package com.jcwhmn.demo.entity.e2e;

import java.util.List;
import java.util.Set;

public class Article {
    private Long id;
    private String title;
    private List<String> tags;
    private Set<String> categories;
    private String[] authors;
    private List<Long> viewCounts;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public Set<String> getCategories() { return categories; }
    public void setCategories(Set<String> categories) { this.categories = categories; }
    public String[] getAuthors() { return authors; }
    public void setAuthors(String[] authors) { this.authors = authors; }
    public List<Long> getViewCounts() { return viewCounts; }
    public void setViewCounts(List<Long> viewCounts) { this.viewCounts = viewCounts; }
}