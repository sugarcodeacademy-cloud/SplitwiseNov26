package com.sugarcode.splitwisenov26.repositories;

import com.sugarcode.splitwisenov26.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
