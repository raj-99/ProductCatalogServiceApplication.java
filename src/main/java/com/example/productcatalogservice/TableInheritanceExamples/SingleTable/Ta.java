package com.example.productcatalogservice.TableInheritanceExamples.SingleTable;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "st_ta")
@DiscriminatorValue(value = "TA")
public class Ta extends User{
    String company;
}
