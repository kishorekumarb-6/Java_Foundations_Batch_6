package com.cmdd.model;

import com.cmdd.util.StringUtils;

public class Customer {

    private String email;

    public Customer(String email) {

        this.email = StringUtils.cleanEmail(email);
    }

    // Comparing two Customer objects
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Customer other = (Customer) obj;

        return email.equals(other.email);
    }

    // Generating hash code
    @Override
    public int hashCode() {

        return email.hashCode();
    }

    // Converting object into String
    @Override
    public String toString() {

        return "Customer{email='" + email + "'}";
    }
}
