package org.example;

import org.example.config.StepFactory;
import org.example.config.WorkflowStep;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, could you please enter your targeted steps. Click Enter when you finish entering");
        Scanner scanner = new Scanner(System.in);
        List<String> steps = new ArrayList<>();
        while (true) {
            String input = scanner.nextLine();
            if (input.isEmpty())
                break;
            else {
                steps.add(input);
            }
        }
        for (int i = 0; i < steps.size(); i++) {
            steps.Step step = StepFactory.createStep(getWorkflowStepFromString(steps.get(i)));
            step.configure();
        }
    }

    private static WorkflowStep getWorkflowStepFromString(String input) {
        return switch (input) {
            case "map" -> WorkflowStep.MAP;
            case "filter" -> WorkflowStep.FILTER;
            default -> WorkflowStep.HTTP_REQUEST;
        };
    }
}


