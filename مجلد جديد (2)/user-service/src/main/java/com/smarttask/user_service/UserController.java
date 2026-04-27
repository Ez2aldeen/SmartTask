package com.smarttask.user_service;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

/**
 * هذا الكلاس يمثل نقطة الوصول (API) لجلب بيانات الموظفين
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    // قاعدة بيانات وهمية لتخزين بيانات الموظفين بشكل مؤقت
    private static final Map<String, Map<String, String>> employees = new HashMap<>();

    static {
        // إضافة موظف تجريبي لاختبار الربط
        Map<String, String> emp1 = new HashMap<>();
        emp1.put("id", "EMP-001");
        emp1.put("name", "أحمد منصور");
        emp1.put("email", "ahmed@company.com");
        emp1.put("position", "Software Engineer");
        employees.put("EMP-001", emp1);
    }

    /**
     * ميثود لجلب بيانات الموظف بناءً على الرقم التعريفي
     * سيتم مناداتها من قبل خدمة المهام (Task Service)
     */
    @GetMapping("/{id}")
    public Map<String, String> getEmployeeProfile(@PathVariable String id) {
        System.out.println("User-Service: يتم الآن جلب بيانات الموظف ذو الرقم: " + id);
        return employees.getOrDefault(id, null);
    }
}