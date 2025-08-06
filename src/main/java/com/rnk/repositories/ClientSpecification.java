package com.rnk.repositories;

import com.rnk.client.Client;

@FunctionalInterface
public interface ClientSpecification {
    boolean isSatisfiedBy(Client client);
}
