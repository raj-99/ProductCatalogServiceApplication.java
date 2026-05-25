package com.example.productcatalogservice.TableInheritanceExamples.TablePerClass;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

import java.util.UUID;

@Entity(name = "tpc_instructor")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Instructor {
    @Id
    UUID id;
    String Company;
}
