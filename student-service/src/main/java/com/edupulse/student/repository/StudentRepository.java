
package com.edupulse.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.edupulse.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
