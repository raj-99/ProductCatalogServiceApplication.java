package com.example.productcatalogservice.TableInheritanceExamples.JoinedClass;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "jc_user")
@Inheritance(strategy = InheritanceType.JOINED)
public class User {
    @Id
    @PrimaryKeyJoinColumn(name = "user_id")
    UUID id;

    String name;
}
