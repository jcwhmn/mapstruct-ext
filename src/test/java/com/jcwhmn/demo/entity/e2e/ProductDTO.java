package com.jcwhmn.demo.entity.e2e;

import com.jcwhmn.annotations.MapperAuto;

@MapperAuto(sourceEntity = Product.class)
public class ProductDTO {
    private Long id;
    private String name;
    private String priceStr;
    private String stockStr;
    private String weightStr;
    private String viewsStr;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPriceStr() { return priceStr; }
    public void setPriceStr(String priceStr) { this.priceStr = priceStr; }
    public String getStockStr() { return stockStr; }
    public void setStockStr(String stockStr) { this.stockStr = stockStr; }
    public String getWeightStr() { return weightStr; }
    public void setWeightStr(String weightStr) { this.weightStr = weightStr; }
    public String getViewsStr() { return viewsStr; }
    public void setViewsStr(String viewsStr) { this.viewsStr = viewsStr; }
}