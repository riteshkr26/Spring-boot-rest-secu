package com.example.Spring_boot_rest_secu.service;

import com.example.Spring_boot_rest_secu.model.JobPost;
import com.example.Spring_boot_rest_secu.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {
    @Autowired
    public JobRepo repo;

    //method to return all JobPosts
    public List<JobPost> getAllJobs() {
        return repo.findAll();

    }

    // method to add a jobPost
    public void addJob(JobPost jobPost) {
        repo.save(jobPost);

    }

    //method to get job by id
    public JobPost getJob(int postId) {

       // int id = 10/0;
        return repo.findById(postId).orElse(new JobPost());
    }

    //method to update job with job post object
    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);

    }

    //method to delete job post by id
    public void deleteJob(int postId) {
        repo.deleteById(postId);

    }

    public void load() {
        // arrayList to store  JobPost objects
        List<JobPost> jobs =
                new ArrayList<>(List.of(
                        new JobPost(1, "Software Engineer", "Exciting opportunity for a skilled software engineer.", 3, List.of("Java", "Spring", "SQL")),
                        new JobPost(2, "Data Scientist", "Join our data science team and work on cutting-edge projects.", 5, List.of("Python", "Machine Learning", "TensorFlow")),
                        new JobPost(3, "Frontend Developer", "Create amazing user interfaces with our talented frontend team.", 2, List.of("JavaScript", "React", "CSS")),
                        new JobPost(4, "Network Engineer", "Design and maintain our robust network infrastructure.", 4, List.of("Cisco", "Routing", "Firewalls")),
                        new JobPost(5, "UX Designer", "Shape the user experience with your creative design skills.", 3, List.of("UI/UX Design", "Adobe XD", "Prototyping")),
                        new JobPost(6, "Mobile App Developer", "Experience in Android/iOS app development", 3, List.of("Android", "iOS", "Flutter", "React Native")),
                        new JobPost(7, "DevOps Engineer", "Knowledge of CI/CD and cloud deployment", 4, List.of("Docker", "Kubernetes", "Jenkins", "AWS")),
                        new JobPost(8, "Database Administrator", "Experience managing SQL and NoSQL databases", 4, List.of("MySQL", "Oracle", "MongoDB", "PostgreSQL")),
                        new JobPost(9, "Cloud Engineer", "Hands-on experience with cloud platforms", 3, List.of("AWS", "Azure", "Google Cloud", "Terraform")),
                        new JobPost(10, "AI Engineer", "Strong expertise in AI/ML and deep learning", 5, List.of("Python", "TensorFlow", "PyTorch", "Keras")),
                        new JobPost(11, "Cybersecurity Analyst", "Monitor and secure enterprise systems from threats", 4, List.of("Network Security", "Firewalls", "SIEM", "Penetration Testing")),
                        new JobPost(12, "System Administrator", "Manage servers, networks, and IT infrastructure", 3, List.of("Linux", "Windows Server", "Shell Scripting", "VMware")),
                        new JobPost(13, "Full Stack Developer", "Work on both frontend and backend systems", 4, List.of("Java", "Spring Boot", "React", "MySQL")),
                        new JobPost(14, "UI/UX Designer", "Design engaging user interfaces and experiences", 3, List.of("Figma", "Adobe XD", "Sketch", "Prototyping")),
                        new JobPost(15, "Data Analyst", "Analyze datasets and generate actionable insights", 3, List.of("SQL", "Excel", "Tableau", "Power BI"))

                ));

        repo.saveAll(jobs);

    }

    public List<JobPost> search(String keyword) {

        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
    /* Used where you reuire by searching through all filelds
     public List<JobPost> search(String keyword) {
        return repo.searchAllFields(keyword);
    }
*/




    /* " Without Database Implementation Use this to uncomment " method to return all JobPosts
    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();

    }

    // method to add a jobPost
    public void addJob(JobPost jobPost) {
        repo.addJob(jobPost);

    }

    public JobPost getJob(int postId) {

        return repo.getJob(postId);
    }

    public void updateJob(JobPost jobPost) {
        repo.updateJob(jobPost);

    }

    public void deleteJob(int postId) {
        repo.deleteJob(postId);

    } */


}



