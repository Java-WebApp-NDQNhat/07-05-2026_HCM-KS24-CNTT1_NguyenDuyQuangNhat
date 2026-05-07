package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.repository;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.model.TaskItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<TaskItem> taskItems;

    public TaskRepository() {
        taskItems = new ArrayList<>();
        taskItems.add(new TaskItem("T001", "task so 1", LocalDate.parse("2026-05-20"), "HIGH"));
    }

    public List<TaskItem> getTaskItems() {
        return taskItems;
    }

    public void add(TaskItem item) {
        if (item.getId() == null || item.getId().isBlank()) {
            item.setId(generateId());
        }
        taskItems.add(item);
    }

    private String generateId() {
        int next = taskItems.size() + 1;
        return String.format("T%03d", next);
    }
}
