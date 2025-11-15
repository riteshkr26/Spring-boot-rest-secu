
package com.example.Spring_boot_rest_secu.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class JobPost {
@Id
    private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;
    private List<String> postTechStack;

    // No-arg constructor (Spring form binding ke liye)
    public JobPost() {
    }

    // All-args constructor (JobRepo me jobs initialize karne ke liye)
    public JobPost(int postId, String postProfile, String postDesc, int reqExperience, List<String> postTechStack) {
        this.postId = postId;
        this.postProfile = postProfile;
        this.postDesc = postDesc;
        this.reqExperience = reqExperience;
        this.postTechStack = postTechStack;
    }

    // Getters and Setters
    public int getPostId() { return postId; }
    public void setPostId(int postId) { this.postId = postId; }

    public String getPostProfile() { return postProfile; }
    public void setPostProfile(String postProfile) { this.postProfile = postProfile; }

    public String getPostDesc() { return postDesc; }
    public void setPostDesc(String postDesc) { this.postDesc = postDesc; }

    public int getReqExperience() { return reqExperience; }
    public void setReqExperience(int reqExperience) { this.reqExperience = reqExperience; }

    public List<String> getPostTechStack() { return postTechStack; }
    public void setPostTechStack(List<String> postTechStack) { this.postTechStack = postTechStack; }
}

/* package com.example.JobApp.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor        // ✅ Needed by Spring form binding
@AllArgsConstructor
public class JobPost {

    private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;      // ✅ primitive type, safer
    private List<String> postTechStack;


} */
