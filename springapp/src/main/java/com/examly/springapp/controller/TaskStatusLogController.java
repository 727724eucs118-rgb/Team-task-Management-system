package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    @Autowired
    private TaskStatusLogService service;

    // POST /api/status-logs
    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog log) {
        TaskStatusLog saved = service.addStatusLog(log);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/status-logs
    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        return ResponseEntity.ok(service.getAllStatusLogs());
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        TaskStatusLog log = service.getStatusLogById(id);
        if (log == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(log);
    }

    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(service.getLogsByTask(taskId));
    }

    
    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getLogsByOldStatus(@PathVariable String oldStatus) {

        List<TaskStatusLog> logs = service.getLogsByOldStatus(oldStatus);

        if (logs == null || logs.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No logs found with oldStatus: " + oldStatus);
        }

        return ResponseEntity.ok(logs);
    }
}
