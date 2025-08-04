package com.api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hari")
public class User {
    @Id
    private String id;
    private String name;
    private String mobile;
    private String email;
    private String highestEducation;
    private String photoPath;
    private String resumePath;

    public User() {}

    public User(String id, String name, String mobile, String email, String highestEducation, String photoPath, String resumePath) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.highestEducation = highestEducation;
        this.photoPath = photoPath;
        this.resumePath = resumePath;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getHighestEducation() { return highestEducation; }
    public void setHighestEducation(String highestEducation) { this.highestEducation = highestEducation; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }
}
