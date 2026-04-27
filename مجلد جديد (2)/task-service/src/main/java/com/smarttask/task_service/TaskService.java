package com.smarttask.task_service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;

/**
 * هذه الخدمة مسؤولة عن منطق ربط المهام بالموظفين
 * وتستخدم RestTemplate للتواصل مع خدمة المستخدمين
 */
@Service
public class TaskService {

    @Autowired
    private RestTemplate restTemplate;

    public String assignTaskToEmployee(String taskId, String employeeId) {
        // عنوان خدمة المستخدمين (التي تعمل على منفذ 8081)
        String userServiceUrl = "http://localhost:8081/api/users/" + employeeId;
        
        try {
            // إرسال طلب جلب بيانات الموظف من الخدمة الأخرى
            Map profile = restTemplate.getForObject(userServiceUrl, Map.class);

            if (profile != null) {
                String employeeName = (String) profile.get("name");
                return "تمت العملية بنجاح: المهمة رقم [" + taskId + "] أُسندت للموظف: " + employeeName;
            } else {
                return "فشل: لم يتم العثور على موظف بهذا الرقم في نظام المستخدمين.";
            }
        } catch (Exception e) {
            // في حال كانت الخدمة الأولى مغلقة أو تعذر الوصول إليها
            return "خطأ في التواصل: تأكد من أن خدمة المستخدمين (User Service) تعمل على المنفذ 8081.";
        }
    }
}