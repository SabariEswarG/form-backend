package com.example.Application.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="form")
@Data
public class Form {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("fname")   // ⬅ frontend sends fname
    private String name;

    private String email;

    @JsonProperty("phone")   // ⬅ frontend sends phone
    private String phno;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    private String address;
    private String country;
    private String state;
    private String city;
    private Integer zip;
    private String gender;

    @JsonProperty("qualification")   // ⬅ frontend sends qualification
    private String qual;

    @JsonProperty("institution")     // ⬅ frontend sends institution
    private String inst;

    private String year;
    private Double percentage;
    private String course;
    private String mode;
    private String duration;

    @JsonProperty("startdate")       // ⬅ frontend sends startdate
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate predate;

    @JsonProperty("additional")      // ⬅ frontend sends additional
    private String notes;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
