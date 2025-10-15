package com.example.demo.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Model.Person;

public interface PersonRepo extends JpaRepository<Person, Long> {

    // Step 1: Fetch IDs of persons who have matching friends
    @Query("SELECT DISTINCT p.id FROM Person p JOIN p.friends f WHERE f IN :friendNames")
    List<Long> findPersonIdsByFriendNames(@Param("friendNames") List<String> friendNames);

//    // Step 2: Delete persons by ID list
//    @Modifying
//    @Query("DELETE FROM Person p WHERE p.id IN :ids")
//    void deletePersonsByIds(@Param("ids") List<Long> ids);
}

