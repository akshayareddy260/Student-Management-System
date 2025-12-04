package com.sms.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sms.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

	List<Student> findByclassName(Integer className);
}
