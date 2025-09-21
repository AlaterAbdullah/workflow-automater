package org.example.config;

import steps.FilteringStep;
import steps.MappingStep;
import steps.Step;

import java.util.HashMap;
import java.util.Map;

public class StepFactory {

    private static final Map<String, String> stepsMap = new HashMap<>();

    public static Step createStep(WorkflowStep step) {
        switch (step) {
            case HTTP_REQUEST: return new steps.HttpStep();
            case FILTER: return new FilteringStep();
            case MAP: return new MappingStep();
        }
        return new steps.HttpStep();
    }
}
