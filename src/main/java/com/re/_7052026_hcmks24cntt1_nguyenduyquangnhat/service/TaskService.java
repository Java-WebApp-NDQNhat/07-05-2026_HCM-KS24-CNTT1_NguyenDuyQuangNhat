package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.service;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.model.TaskItem;
import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private TaskRepository repository;

    @Autowired
    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskItem> getAll() {
        return repository.getTaskItems();
    }

    public void add(TaskItem item) {
        repository.add(item);
    }

}
