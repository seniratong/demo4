package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository
        extends BaseRepository<Student, Long>, JpaSpecificationExecutor<Student> {

    Page<Student> findAll(Pageable pageable);

    Page<Student> findByClassName(String className, Pageable pageable);
}