package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {
    String getName();

    String getSearchTerm();

    String getTypeContent();

    default String getStringRepresentation() {
        return (getName() + ". " + getTypeContent());
    }

    UUID getId();
}