package com.nishakar.repository;

import com.nishakar.entity.Users;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Integer> {

    @Nullable
    Optional<Users> findByUsername(String username);

    @Nullable
    Optional<List<Users>> findByEmail(String email);
}
