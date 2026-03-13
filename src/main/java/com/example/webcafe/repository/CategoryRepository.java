package com.example.webcafe.repository;
import com.example.webcafe.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Long> {    
}