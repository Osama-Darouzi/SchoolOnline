package com.bootcamp.onlineschool.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public abstract class User {
    
    protected String id;
    protected String name;
    protected String email;

    protected User(String id, String name, String email) 
    {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public abstract String getRole();

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if(obj == null || getClass() != obj.getClass())
            return false;

        User other = (User)obj;
        return id.equals(other.id)
                && name.equals(other.name)
                && email.equals(other.email);
    }

    @Override
    public int hashCode()
    {
        int hash = 13;
        hash = hash * 31 + id.hashCode();
        hash = hash * 31 + name.hashCode();
        hash = hash * 31 + email.hashCode();
        return hash;
    }

    @Override
    public String toString() 
    {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {return "Failed to convert User to JSON";}
    }
}
