package com.example.Construction.model;

import jakarta.persistence.*;

@Entity
@Table(name = "daily_reports")
public class DailyReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Project project;
    private String reportDate;
    private String summary;

    public DailyReport(){}
    public DailyReport(Project project, String reportDate, String summary){
        this.project=project; this.reportDate=reportDate; this.summary=summary;
    }
    public Long getId(){return id;}
    public Project getProject(){return project;}
    public void setProject(Project p){this.project=p;}
    public String getReportDate(){return reportDate;}
    public void setReportDate(String d){this.reportDate=d;}
    public String getSummary(){return summary;}
    public void setSummary(String s){this.summary=s;}
}
