package com.example.productcatalogservice.TableInheritanceExamples.JoinedClass;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "tpc_ta")
@PrimaryKeyJoinColumn(name = "user_id")
public class Ta  extends User{
    String company;
}
