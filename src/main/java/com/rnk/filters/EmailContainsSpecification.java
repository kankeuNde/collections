package com.rnk.filters;

import com.rnk.client.Client;
import com.rnk.repositories.ClientSpecification;

public class EmailContainsSpecification implements ClientSpecification {
    private final String fragment;

    public EmailContainsSpecification(String fragment) {
        this.fragment = fragment;
    }

    /***
     *
     * @param client containing the property to test
     * @return true if the filter property matches
     * @throws IllegalArgumentException in case the email fragment given is not legal
     */
    @Override
    public boolean isSatisfiedBy(Client client) {
        return client != null
                && client.getEmail() != null
                && !client.getEmail().isEmpty()
                && client.getEmail().contains(this.fragment);
    }
}
