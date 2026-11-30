package com.sugarcode.splitwisenov26;

import com.sugarcode.splitwisenov26.commands.CommandExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class SplitwiseNov26Application implements CommandLineRunner {
    private final CommandExecutor commandExecutor;

    @Autowired
    public SplitwiseNov26Application(CommandExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
    }

    public static void main(String[] args) {
        SpringApplication.run(SplitwiseNov26Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while(sc.hasNextLine()){
            String input = sc.nextLine().trim();
            if(input.isEmpty()){
                continue;
            }
            commandExecutor.execute(input);
            if(input.equals("exit")){
                break;
            }
        }
    }
}
