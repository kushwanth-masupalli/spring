package com.kushwanth.demo.model;


import com.kushwanth.demo.utility.Slot;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection  = "doctors")
public class Doctor {


    @Id
    private String id ;

    private  String name ;
    private   String department;
    private   int experience ;
    private List<Slot> slots;

}
