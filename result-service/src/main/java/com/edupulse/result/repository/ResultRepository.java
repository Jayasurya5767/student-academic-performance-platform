
package com.edupulse.result.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.edupulse.result.entity.Result;

public interface ResultRepository
        extends JpaRepository<Result, Long> {

}
