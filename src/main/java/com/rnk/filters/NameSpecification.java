package com.rnk.filters;

import com.rnk.client.Client;
import com.rnk.repositories.ClientSpecification;

public class NameSpecification implements ClientSpecification {
    private final String name;

    public NameSpecification(String name) {
        this.name = name;
    }

    /***
     *
     * @param client contains the client's properties to test
     * @return true if the property matches the filter
     * @throws IllegalArgumentException if the name is not legally defined
     */
    @Override
    public boolean isSatisfiedBy(Client client) {
        return client != null
                && client.getName() != null
                && !client.getName().isEmpty()
                && client.getName().equalsIgnoreCase(this.name);
    }
}
