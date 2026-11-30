package com.sugarcode.splitwisenov26.commands;

import java.util.List;

public class CommandExecutor {
    private List<Command> commandList;
    public CommandExecutor(List<Command> commandList) {
        this.commandList = commandList;
    }
    public void addCommand(Command command) {
        this.commandList.add(command);
    }
    public void removeCommand(Command command) {
        this.commandList.remove(command);
    }
    public void execute(String input) {
        for(Command command : commandList) {
            if(command.matches(input)){
                command.execute(input);
                return;
            }
        }
    }
}
