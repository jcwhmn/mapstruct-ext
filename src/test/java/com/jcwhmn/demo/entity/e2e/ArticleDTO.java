package com.jcwhmn.demo.entity.e2e;

import com.jcwhmn.annotations.MapperAuto;

@MapperAuto(sourceEntity = Article.class)
public class ArticleDTO {
    private Long id;
    private String title;
    private String tagsStr;
    private String categoriesStr;
    private String authorsStr;
    private String viewCountsStr;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTagsStr() { return tagsStr; }
    public void setTagsStr(String tagsStr) { this.tagsStr = tagsStr; }
    public String getCategoriesStr() { return categoriesStr; }
    public void setCategoriesStr(String categoriesStr) { this.categoriesStr = categoriesStr; }
    public String getAuthorsStr() { return authorsStr; }
    public void setAuthorsStr(String authorsStr) { this.authorsStr = authorsStr; }
    public String getViewCountsStr() { return viewCountsStr; }
    public void setViewCountsStr(String viewCountsStr) { this.viewCountsStr = viewCountsStr; }
}