package org.skypro.skyshop.search;

import java.util.UUID;

public interface Searchable {

    String getSearchTerm();

    String getContentType();

    String getObjectName();

    default String getStringRepresentation() {
        return getObjectName() + " - " + getContentType();
    }

    UUID getId();

    String getName();
}
