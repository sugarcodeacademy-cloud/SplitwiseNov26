package com.sugarcode.splitwisenov26.models;

import com.sugarcode.splitwisenov26.models.enums.ExpenseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel {
    private String description;

    @ManyToOne
    private User createdBy;
    private double amount;

    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;

    @OneToMany
    private List<UserExpense> userExpenses;

    //New expense type is added
}
