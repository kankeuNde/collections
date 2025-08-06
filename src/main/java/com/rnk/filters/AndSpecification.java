package com.rnk.filters;

import com.rnk.client.Client;
import com.rnk.repositories.ClientSpecification;

public class AndSpecification implements ClientSpecification {
    private final ClientSpecification left, right;

    public AndSpecification(ClientSpecification left, ClientSpecification right) {
        this.left = left;
        this.right = right;
    }

    /***
     *
     * @param client properties fields to test
     * @return true if the property matches the filter otherwise false
     */
    @Override
    public boolean isSatisfiedBy(Client client) {
        return client != null &&
                left.isSatisfiedBy(client) && right.isSatisfiedBy(client);
    }
}
