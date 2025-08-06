package com.rnk.client;

public class Client {
    private long id;
    private String name;
    private String firstname;
    private String email;

    public Client(long id, String name, String firstname, String email) {
        this.id = id;
        this.name = name;
        this.firstname = firstname;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return this.name;
    }

    public String getEmail(){
        return this.email;
    }

    public String getFirstname(){
        return this.firstname;
    }
}
