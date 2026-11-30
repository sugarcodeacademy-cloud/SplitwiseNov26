package com.sugarcode.splitwisenov26.dtos;

import com.sugarcode.splitwisenov26.models.Expense;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SettleUpResponseDto {
    private List<Expense> expenseList;
    private ResponseStatus  responseStatus;
}
