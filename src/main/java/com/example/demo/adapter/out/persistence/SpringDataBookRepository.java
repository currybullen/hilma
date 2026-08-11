package com.example.demo.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

interface SpringDataBookRepository extends JpaRepository<BookJpaEntity, Long> {

    List<BookJpaEntity> findByAuthor(String author);

    List<BookJpaEntity> findByPublishedYear(Integer publishedYear);

    List<BookJpaEntity> findByTitleContainingIgnoreCase(String title);
}
