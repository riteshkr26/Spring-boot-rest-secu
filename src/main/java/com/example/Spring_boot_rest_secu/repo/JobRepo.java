package com.example.Spring_boot_rest_secu.repo;

import com.example.Spring_boot_rest_secu.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//JPA DATA SPRING USED HERE TO STORE IN DATABASE WITH HELP OF HIBERNATE
@Repository
public interface JobRepo extends JpaRepository <JobPost, Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

/* I f try to search for all fields use this
    @Query("SELECT j FROM JobPost j " +
            "WHERE LOWER(j.postProfile) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(j.postDesc) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR CAST(j.reqExperience AS string) LIKE CONCAT('%', :keyword, '%') " +
            "OR EXISTS (SELECT t FROM j.postTechStack t WHERE LOWER(t) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<JobPost> searchAllFields(@Param("keyword") String keyword);
*/

   /*  " Without Database Implementation like No Connection to Database " private List<JobPost> jobs = new ArrayList<>();

    // Constructor -> Initialize jobs directly
    public JobRepo() {
        jobs.add(new JobPost(1, "Java Developer", "Must have good experience in core Java and Spring Boot", 2,
                List.of("Core Java", "Spring Boot", "Hibernate", "J2EE")));
        jobs.add(new JobPost(2, "Frontend Developer", "Experience in building responsive web applications", 3,
                List.of("HTML", "CSS", "JavaScript", "React")));
        jobs.add(new JobPost(3, "Backend Developer", "Experience in REST API and databases", 3,
                List.of("Java", "Spring", "MySQL", "MongoDB")));
        jobs.add(new JobPost(4, "Full Stack Developer", "Hands-on with both frontend and backend technologies", 4,
                List.of("JavaScript", "Node.js", "React", "Spring Boot")));
        jobs.add(new JobPost(5, "Data Scientist", "Strong background in machine learning and AI", 5,
                List.of("Python", "Machine Learning", "Deep Learning", "Data Analysis")));
        jobs.add(new JobPost(6, "Mobile App Developer", "Experience in Android/iOS app development", 3,
                List.of("Android", "iOS", "Flutter", "React Native")));
        jobs.add(new JobPost(7, "DevOps Engineer", "Knowledge of CI/CD and cloud deployment", 4,
                List.of("Docker", "Kubernetes", "Jenkins", "AWS")));
        jobs.add(new JobPost(8, "Database Administrator", "Experience managing SQL and NoSQL databases", 4,
                List.of("MySQL", "Oracle", "MongoDB", "PostgreSQL")));
        jobs.add(new JobPost(9, "Cloud Engineer", "Hands-on experience with cloud platforms", 3,
                List.of("AWS", "Azure", "Google Cloud", "Terraform")));
        jobs.add(new JobPost(10, "AI Engineer", "Strong expertise in AI/ML and deep learning", 5,
                List.of("Python", "TensorFlow", "PyTorch", "Keras")));
        jobs.add(new JobPost(11, "Network Engineer", "Design and manage computer networks", 3,
                List.of("Cisco", "Routing", "Switching", "Firewall")));
        jobs.add(new JobPost(12, "Cyber Security Analyst", "Protect systems against threats and vulnerabilities", 4,
                List.of("Ethical Hacking", "Penetration Testing", "CISSP", "CompTIA Security+")));
        jobs.add(new JobPost(13, "QA Engineer", "Experience in manual and automation testing", 2,
                List.of("Selenium", "JUnit", "TestNG", "Cucumber")));
        jobs.add(new JobPost(14, "Business Analyst", "Ability to gather requirements and analyze business processes", 3,
                List.of("Requirement Gathering", "Process Modeling", "JIRA", "Confluence")));

    }

    // method to return all JobPosts
    public List<JobPost> getAllJobs() {
        return jobs;
    }

    // method to save a job post object into arrayList
    public void addJob(JobPost job) {
        jobs.add(job);

    }

    //method to get a job by postId
    public JobPost getJob(int postId) {
        for (JobPost job : jobs) {
            if (job.getPostId() == postId) {
                return job;
            }
        }

        return null;
    }

    public void updateJob(JobPost jobPost) {
        for (JobPost jobPost1 : jobs) {
            if (jobPost1.getPostId() == jobPost.getPostId()) {

                jobPost1.setPostProfile(jobPost.getPostProfile());
                jobPost1.setPostDesc(jobPost.getPostDesc());
                jobPost1.setReqExperience(jobPost.getReqExperience());
                jobPost.setPostTechStack(jobPost.getPostTechStack());

            }
        }


    }


    public void deleteJob(int postId) {
        for (JobPost jobPost : jobs) {
            if (jobPost.getPostId() == postId) {
                jobs.remove(jobPost);

            }
        }



    } */


}
