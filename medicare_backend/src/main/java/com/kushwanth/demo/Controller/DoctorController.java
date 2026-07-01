package com.kushwanth.demo.Controller;

import com.kushwanth.demo.Serivce.DoctorService;
import com.kushwanth.demo.model.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {


    @Autowired
    DoctorService doctorService ;

    @GetMapping("/allDoctors")
    public List<Doctor>  getAllDoctors(){
       return  doctorService.getAllDoctors();
    }

    @PostMapping("/addDoctor")
    public Doctor addDoctor(@RequestBody Doctor d){
        return doctorService.addDoctor(d);
    }

}
