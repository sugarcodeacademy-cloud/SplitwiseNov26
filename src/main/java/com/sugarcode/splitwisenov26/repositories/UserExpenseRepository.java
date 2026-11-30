package com.sugarcode.splitwisenov26.repositories;

import com.sugarcode.splitwisenov26.models.User;
import com.sugarcode.splitwisenov26.models.UserExpense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserExpenseRepository extends JpaRepository<UserExpense, Long> {

    List<UserExpense> findByUser(User user);
}
