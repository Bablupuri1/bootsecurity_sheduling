package com.example.demo.Model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "persons")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    private String name; // Person's name

    // List of friend names stored in a separate table
    @ElementCollection
    @CollectionTable(
        name = "person_friends",
        joinColumns = @JoinColumn(name = "person_id")
    )
    @Column(name = "friend_name")
    private List<String> friends = new ArrayList<>();

    // Constructors
    public Person() {}

    public Person(String name, List<String> friends) {
        this.name = name;
        this.friends = friends;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getFriends() {
        return friends;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFriends(List<String> friends) {
        this.friends = friends;
    }

    // Utility method to add a friend
    public void addFriend(String friendName) {
        this.friends.add(friendName);
    }

    // Utility method to remove a friend
    public void removeFriend(String friendName) {
        this.friends.removeIf(f -> f.equals(friendName));
    }
}
