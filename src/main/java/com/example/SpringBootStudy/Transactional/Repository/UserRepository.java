package com.example.SpringBootStudy.Transactional.Repository;

import com.example.SpringBootStudy.Transactional.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
