package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.model;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.annotation.DLineAnnotation;
import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.annotation.PriorityInput;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskItem {
    private String id;

    @NotBlank(message = "Tên công việc không được để trống!!")
    @Size(min = 5)
    private String title;

    @DLineAnnotation
    @NotNull(message = "Yêu cầu nhập!")
    private LocalDate deadline;

    @NotBlank(message = "Yêu cầu nhập!")
    @PriorityInput
    private String priority;

    public TaskItem() {
    }

    public TaskItem(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
