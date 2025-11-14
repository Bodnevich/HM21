package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable  {
    private final String article;
    private final String textArticle;
    private final UUID id;

    public Article(String article, String textArticle, UUID id) {
        this.article = article;
        this.textArticle = textArticle;
        this.id = id;
    }

    public String getArticle() {
        return article;
    }

    public String getTextArticle() {
        return textArticle;
    }

    @Override
    @JsonIgnore
    public String getSearchTerm() {
        return article + " " + textArticle;
    }

    @Override
    @JsonIgnore
    public String getContentType() {
        return "Article";
    }

    @Override
    public String getObjectName() {
        return article;
    }

    @Override
    public String getStringRepresentation() {
        return article + " — " + getContentType();
    }

    @Override
    public  String toString() {
        return article + "\n" + textArticle;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article1 = (Article) o;
        return Objects.equals(article, article1.article);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(article);
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public String getName() {
        return textArticle;
    }
}
