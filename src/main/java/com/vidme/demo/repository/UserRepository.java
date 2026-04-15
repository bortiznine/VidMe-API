package com.vidme.demo.repository;

import com.vidme.demo.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
@Query(value = "SELECT id FROM User WHERE emailAddress=: email")
    boolean existsByEmailAddress(@Param("email") String userEmailAddress);
    User findByEmailAddress(String userEmailAddress);
}
