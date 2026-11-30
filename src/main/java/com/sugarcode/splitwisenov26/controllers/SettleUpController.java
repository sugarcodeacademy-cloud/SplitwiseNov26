package com.sugarcode.splitwisenov26.controllers;

import com.sugarcode.splitwisenov26.dtos.*;
import com.sugarcode.splitwisenov26.models.Expense;
import com.sugarcode.splitwisenov26.services.SettleUpService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class SettleUpController {

    private final SettleUpService settleUpService;
    public SettleUpController(SettleUpService settleUpService) {
        this.settleUpService = settleUpService;
    }

    public SettleUpResponseDto settleUp(SettleUpRequestDto requestDto){
        SettleUpResponseDto responseDto = null;
        try {
            List<Expense> expenses = settleUpService.settleUpUser(requestDto.getUserId());
            responseDto.setExpenseList(expenses);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        }
        catch (Exception e) {
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }

    //Group Settle up
    public GroupSettleUpResponseDto settleUpGroup(GroupSettleUpRequestDto requestDto){
        //TODO: implement the logic for the group settle up
        return null;
    }
}
