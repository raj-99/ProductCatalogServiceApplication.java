package com.example.productcatalogservice.TableInheritanceExamples.JoinedClass;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "jc_instructor")
@PrimaryKeyJoinColumn(name = "user_id")
public class Instructor extends User{
    String Company;
}
