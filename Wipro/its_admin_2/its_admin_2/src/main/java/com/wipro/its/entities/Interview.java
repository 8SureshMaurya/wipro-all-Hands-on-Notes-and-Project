package com.wipro.its.entities;

import javax.persistence.*;

@Entity
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String date;
    private String time;
    private String panelType; // HR, TECH
    @OneToOne
    private InterviewPanel panel;
    @OneToOne
    private Applicant candidate;
    private String result;
    private String rating;
    private String remark; // HIRED, NOT_HIRED
    private Boolean published;

    public Interview() {
    }

    public Interview(Long id, String date, String time, String panelType, InterviewPanel panel, Applicant candidate, String result, String rating, String remark, Boolean published) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.panelType = panelType;
        this.panel = panel;
        this.candidate = candidate;
        this.result = result;
        this.rating = rating;
        this.remark = remark;
        this.published = published;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public InterviewPanel getPanel() {
        return panel;
    }

    public void setPanel(InterviewPanel panel) {
        this.panel = panel;
    }

    public Applicant getCandidate() {
        return candidate;
    }

    public void setCandidate(Applicant candidate) {
        this.candidate = candidate;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getPanelType() {
        return panelType;
    }

    public void setPanelType(String panelType) {
        this.panelType = panelType;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Boolean getPublished() {
        return published;
    }

    public void setPublished(Boolean published) {
        this.published = published;
    }
}
