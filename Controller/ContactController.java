package vikas.Controller;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import vikas.Entity.Message;
import vikas.Repository.MessageRepository;
import vikas.dto.ContactFormDTO;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*") // Allow requests from your frontend (adjust if needed)
public class ContactController {

    @Autowired
    private MessageRepository messageRepository;

    @PostMapping
    public ResponseEntity<Map<String, Object>> submitMessage(@RequestBody ContactFormDTO form) {
        Map<String, Object> response = new HashMap<>();

        // Basic validation
        if (form.getName() == null || form.getName().trim().isEmpty() ||
            form.getEmail() == null || form.getEmail().trim().isEmpty() ||
            form.getMessage() == null || form.getMessage().trim().isEmpty()) {

            response.put("success", false);
            response.put("message", "Name, email, and message are required.");
            return ResponseEntity.badRequest().body(response);
        }

        // Save to database
        Message message = new Message();
        message.setName(form.getName());
        message.setEmail(form.getEmail());
        message.setProject(form.getProject());
        message.setMessage(form.getMessage());

        messageRepository.save(message);

        response.put("success", true);
        response.put("message", "Thank you! Your message has been saved.");
        return ResponseEntity.ok(response);
    }
}