package com.abc.demo.DoctorApp.Service;

import java.util.ArrayList;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Repository.DoctorRepository;
import org.springframework.web.client.RestTemplate;
import com.abc.demo.DoctorApp.DTO.HospitalDTO;
//import org.springframework.web.reactive.function.client.WebClient;

@Service
public class DoctorService {
	
	@Autowired
    DoctorRepository doctorRepo;
	
	@Autowired
	RestTemplate template;
	
//	@Autowired
	//WebClient webClient;
	public String createDoctors(List<DoctorEntity> doctors)
	{
	    doctorRepo.saveAll(doctors);
	    return "Doctors inserted successfully";
	}
	 public List<DoctorEntity> readAllDoctors()
	 {
		 return doctorRepo.findAll();
	 }
/*	 
	 public DoctorEntity  readParticularDoctor(int doctorId)
	 {
		 return doctorRepo.findById(doctorId).get();
	 }
*/	 
	 public  List<Object>  readParticularDoctor(int doctorId)
	 {
		 DoctorEntity doctorInfo = doctorRepo.findById(doctorId).get();
		 DoctorDTO dto = new DoctorDTO();
		 dto.setDoctorId(doctorInfo.getDoctorId());
		 dto.setDoctorName(doctorInfo.getDoctorName());
		 dto.setDoctorAge(doctorInfo.getDoctorAge());
		 dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());
		 dto.setHospitalId(doctorInfo.getHospitalId());
		 
		 int receivedHospitalId = dto.getHospitalId();
		 //RestTemplate template = new RestTemplate();
		 HospitalDTO hospitalDetails = template.getForEntity("http://HospitalApp/hospital/read/"+receivedHospitalId,HospitalDTO.class).getBody();
		 
		 
		 
		 List<Object> allDetails = new ArrayList();
		 allDetails.add(doctorInfo);
		 allDetails.add(hospitalDetails);
		 
		 return allDetails;
	 }
	 /*
	  public  List<Object>  readParticularDoctor(int doctorId)
	 {
		 DoctorEntity doctorInfo = doctorRepo.findById(doctorId).get();
		 DoctorDTO dto = new DoctorDTO();
		 dto.setDoctorId(doctorInfo.getDoctorId());
		 dto.setDoctorName(doctorInfo.getDoctorName());
		 dto.setDoctorAge(doctorInfo.getDoctorAge());
		 dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());
		 dto.setHospitalId(doctorInfo.getHospitalId());
		 
		 int receivedHospitalId = dto.getHospitalId();
		 HospitalDTO hospitalDetails = WebClient.create().get().uri("http://localhost:8081/hospital/read/"+receivedHospitalId).retrieve().bodyToMono(HospitalDTO.class).block();
		 
		 
		 List<Object> allDetails = new ArrayList();
		 allDetails.add(doctorInfo);
		 allDetails.add(hospitalDetails);
		 
		 return allDetails;
	 }
	 */
	 public String deleteParticularDoctor(int doctorId)
	 {
		doctorRepo.deleteById(doctorId);
		 return "deleted succefully";
	 }
}
