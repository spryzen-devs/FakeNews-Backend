package com.example.Test.Repository;

import com.example.Test.Entity.Rules;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RuleRepository extends JpaRepository<Rules, Long> {
}
