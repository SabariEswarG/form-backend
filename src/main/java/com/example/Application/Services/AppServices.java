package com.example.Application.Services;

import com.example.Application.Repo.AppRepo;
import com.example.Application.model.Form;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppServices {
    @Autowired
    private AppRepo apprepo;

    public Form create (Form form){
        return apprepo.save(form);
    }

    public Form getId (Long id){
        return apprepo.findById(id).orElseThrow(()->new RuntimeException("Component Not Found"));
    }

    public List<Form> getAll(){
        return apprepo.findAll();
    }

    public Form update(Long id, Form form) {

        Form existing = apprepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));

        // name (fname)
        if (form.getName() != null) existing.setName(form.getName());

        if (form.getEmail() != null) existing.setEmail(form.getEmail());

        // phone → phno
        if (form.getPhno() != null) existing.setPhno(form.getPhno());

        if (form.getDob() != null) existing.setDob(form.getDob());

        if (form.getAddress() != null) existing.setAddress(form.getAddress());
        if (form.getCountry() != null) existing.setCountry(form.getCountry());
        if (form.getState() != null) existing.setState(form.getState());
        if (form.getCity() != null) existing.setCity(form.getCity());
        if (form.getZip() != null) existing.setZip(form.getZip());
        if (form.getGender() != null) existing.setGender(form.getGender());

        // qual → qualification
        if (form.getQual() != null) existing.setQual(form.getQual());

        // institution → inst
        if (form.getInst() != null) existing.setInst(form.getInst());

        if (form.getYear() != null) existing.setYear(form.getYear());
        if (form.getPercentage() != null) existing.setPercentage(form.getPercentage());
        if (form.getCourse() != null) existing.setCourse(form.getCourse());
        if (form.getMode() != null) existing.setMode(form.getMode());
        if (form.getDuration() != null) existing.setDuration(form.getDuration());

        // startdate → predate
        if (form.getPredate() != null) existing.setPredate(form.getPredate());

        // additional → notes
        if (form.getNotes() != null) existing.setNotes(form.getNotes());

        return apprepo.save(existing);
    }



    public void deleteId(Long Id){
        apprepo.deleteById(Id);
    }

    public void delete(){
        apprepo.deleteAll();
    }
}
