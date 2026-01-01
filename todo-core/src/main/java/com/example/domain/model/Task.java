package com.example.domain.model;

import com.example.domain.constant.TaskStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class Task {
    private Long id;
    private String name;
    private String description;
    private TaskStatus status;
    private LocalDate startDay;
    private LocalDate endDay;
    private LocalTime startTime;
    private LocalTime endTime;
}
