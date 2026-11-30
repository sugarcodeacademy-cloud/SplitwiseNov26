package com.sugarcode.splitwisenov26.commands;

import com.sugarcode.splitwisenov26.controllers.SettleUpController;
import com.sugarcode.splitwisenov26.dtos.SettleUpRequestDto;

public class SettleUpCommand implements Command{
    private final SettleUpController settleUpController;
    private final SettleUpRequestDto  settleUpRequestDto;

    public SettleUpCommand(SettleUpController settleUpController, SettleUpRequestDto settleUpRequestDto) {
        this.settleUpController = settleUpController;
        this.settleUpRequestDto = settleUpRequestDto;
    }

    @Override
    public void execute(String input) {
        String[] words =  input.split(" ");
        Long userId = Long.parseLong(words[1]);
        settleUpRequestDto.setUserId(userId);
        settleUpController.settleUp(settleUpRequestDto);
    }

    @Override
    public boolean matches(String input) {
        String[] words =  input.split(" ");
        return words.length == 2 && words[0].equals(CommandKeywords.SETTLE_UP);
    }
}
