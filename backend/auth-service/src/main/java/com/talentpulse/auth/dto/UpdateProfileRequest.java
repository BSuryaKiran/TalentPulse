package com.talentpulse.auth.dto;

import java.util.List;

public class UpdateProfileRequest {

    private String fullName;
    private String phone;
    private String location;
    private String summary;
    private List<String> skills;
    private List<ExperienceDto> experiences;
    private List<EducationDto> educations;

    public UpdateProfileRequest() {
    }

    public UpdateProfileRequest(String fullName, String phone, String location, String summary, List<String> skills) {
        this.fullName = fullName;
        this.phone = phone;
        this.location = location;
        this.summary = summary;
        this.skills = skills;
    }

    public UpdateProfileRequest(String fullName, String phone, String location, String summary,
                                List<String> skills, List<ExperienceDto> experiences, List<EducationDto> educations) {
        this.fullName = fullName;
        this.phone = phone;
        this.location = location;
        this.summary = summary;
        this.skills = skills;
        this.experiences = experiences;
        this.educations = educations;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<ExperienceDto> getExperiences() {
        return experiences;
    }

    public void setExperiences(List<ExperienceDto> experiences) {
        this.experiences = experiences;
    }

    public List<EducationDto> getEducations() {
        return educations;
    }

    public void setEducations(List<EducationDto> educations) {
        this.educations = educations;
    }
}
