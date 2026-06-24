package com.abc.demo.DoctorApp.Controller;
import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Service.DoctorService;
import com.abc.demo.DoctorApp.DTO.DoctorDTO;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	 @Autowired
	    DoctorService doctorService;

	    @PostMapping("/create")
	    public String recieveData(@RequestBody List<DoctorEntity> doctors)
	    {
	        return doctorService.createDoctors(doctors);
	    }

	    @GetMapping("/readAll")
	    public List<DoctorEntity> readDetails()
	    {
	        return doctorService.readAllDoctors();
	    }
	    @GetMapping("/read/{doctorId}")
	    public  List<Object> getDoctor(@PathVariable int doctorId)
	    {
	        return doctorService.readParticularDoctor(doctorId);
	    }
	
	    @DeleteMapping("/delete/{doctorId}")
	    public String deleteDoctor(@PathVariable int doctorId)
	    {
	        return doctorService.deleteParticularDoctor(doctorId);
	    }
}
