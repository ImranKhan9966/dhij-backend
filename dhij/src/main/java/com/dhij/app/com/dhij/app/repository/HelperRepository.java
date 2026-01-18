package com.dhij.app.com.dhij.app.repository;
import com.dhij.app.com.dhij.app.model.Helper;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HelperRepository extends JpaRepository<Helper, Integer> {
    // No methods needed now, JpaRepository gives us all CRUD methods
}
