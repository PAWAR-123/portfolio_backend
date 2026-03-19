package vikas.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String project;
    private String message;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt = LocalDateTime.now();

    // Constructors
    public Message() {}

    // Getters and Setters
    public Long getId() { 
    	return id; 
    	
    }
    
    public void setId(Long id) { 
    	this.id = id;
    	}

    public String getName() { 
    	
    	return name;
    	}
    public void setName(String name) { 
    	this.name = name; 
    	}

    public String getEmail() { 
    	return email; 
    	}
    
    public void setEmail(String email) { 
    	this.email = email;
    	}

    public String getProject() { 
    	return project;
    	}
    public void setProject(String project) { 
    	this.project = project;
    	}

    public String getMessage() {
    	return message; 
    	}
    
    public void setMessage(String message) {
    	this.message = message;
    	}

    public LocalDateTime getSubmittedAt() { 
    	return submittedAt;
    	}
    
    public void setSubmittedAt(LocalDateTime submittedAt) { 
    	this.submittedAt = submittedAt; 
    	}
}