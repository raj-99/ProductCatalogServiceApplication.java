package com.example.productcatalogservice.TableInheritanceExamples.SingleTable;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "tpc_instructor")
@DiscriminatorValue(value = "INSTRUCTOR")
public class Instructor extends User {
    String Company;
}
