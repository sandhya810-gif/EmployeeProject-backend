package com.sss.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sss.springboot.dto.employees;

@Repository
public interface EmployeesRepository extends JpaRepository<employees, Long> {

}
