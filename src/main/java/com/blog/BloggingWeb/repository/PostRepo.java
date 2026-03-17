package com.blog.BloggingWeb.repository;

import com.blog.BloggingWeb.model.Post;
import jakarta.persistence.metamodel.SingularAttribute;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;

public interface PostRepo extends JpaRepository<Post,Integer> {
    Integer id(int id);

    @Nullable Object findById(SingularAttribute<AbstractPersistable, Serializable> id);
}
