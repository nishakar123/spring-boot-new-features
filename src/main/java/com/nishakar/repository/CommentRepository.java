package com.nishakar.repository;

import com.nishakar.entity.Comments;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comments, Long> {

    Page<Comments> findAll(Pageable pageable);

    Page<Comments> findByName(String name,  Pageable pageable);

    @Query("select c from Comments c where (:cursor is null or c.id > :cursor) order by c.id asc")
    List<Comments> findNextPage(@Param("cursor") Long cursor, Pageable pageable);
}
