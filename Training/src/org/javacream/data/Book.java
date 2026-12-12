package org.javacream.data;

import java.util.Objects;

/**
 *
 * @param isbn a unique identifier
 * @param title book title
 * @param price price
 * @param pages pages
 */
public record Book(String isbn, String title, Double price, Integer pages) {}
