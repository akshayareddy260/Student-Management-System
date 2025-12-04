package com.sms.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sms.entity.Teacher;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher,Integer> {

	List<Teacher> findByclassAssign(Integer classAssign );
}
