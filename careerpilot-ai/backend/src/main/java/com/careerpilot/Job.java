package com.careerpilot;
import jakarta.persistence.*;
@Entity
public class Job {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String company;
 public String title;
 public String status;
 @Column(columnDefinition="text") public String description;
 @Column(columnDefinition="text") public String notes;
}
