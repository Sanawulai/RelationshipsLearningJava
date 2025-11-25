package com.sanawulai.socialmediaapi.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity

public class SocialGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToMany(mappedBy = "groups")
    @JsonIgnore
    private Set<SocialUser> users = new HashSet<>();

    public SocialGroup() {
    }

    public SocialGroup(Long id, Set<SocialUser> users) {
        this.id = id;
        this.users = users;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<SocialUser> getUsers() {
        return users;
    }

    public void setUsers(Set<SocialUser> users) {
        this.users = users;
    }
}
