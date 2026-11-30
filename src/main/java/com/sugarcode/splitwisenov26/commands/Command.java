package com.sugarcode.splitwisenov26.commands;

public interface Command {
    public void execute(String input);

    public boolean matches(String input);
}
