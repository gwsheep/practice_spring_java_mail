package com.devgwon.practice.javaMail.repository;

import com.devgwon.practice.javaMail.entity.Pages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagesRepository extends JpaRepository<Pages, Long> {
}
