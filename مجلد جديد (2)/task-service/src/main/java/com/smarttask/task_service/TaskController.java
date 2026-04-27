package com.smarttask.task_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * هذا الكلاس يمثل نقطة الوصول لإدارة المهام
 * يستقبل الطلبات الخارجية ويوجهها للخدمة المختصة
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * نقطة نهاية (Endpoint) لإسناد مهمة لموظف معين
     * الرابط المستهدف: http://localhost:8082/api/tasks/assign
     */
   @GetMapping("/assign")
    public String assign(@RequestParam String taskId, @RequestParam String employeeId) {
        // استدعاء منطق العمل من الـ Service
        return taskService.assignTaskToEmployee(taskId, employeeId);
    }
}