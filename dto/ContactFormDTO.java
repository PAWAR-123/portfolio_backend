package vikas.dto;


public class ContactFormDTO {
    private String name;
    private String email;
    private String project;
    private String message;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProject() { return project; }
    public void setProject(String project) { this.project = project; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}