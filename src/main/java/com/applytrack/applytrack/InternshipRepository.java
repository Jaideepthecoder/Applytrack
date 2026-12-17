package com.applytrack.applytrack;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InternshipRepository extends JpaRepository<Internship, Long> {
    long countByStatus(String status);
}