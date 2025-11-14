package com.example.Application.Controlller;

import com.example.Application.Services.AppServices;
import com.example.Application.model.Form;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
public class AppController {
    @Autowired
    private AppServices appservices;

    @GetMapping("/Hello")
    public String hello(){
        return "Hello";
    }

    @PostMapping("/create")
    public ResponseEntity<Form> Createdata (@RequestBody Form form){
        System.out.println(form);
        return new ResponseEntity<>(appservices.create(form), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Form> getbyId (@PathVariable Long id){
        return new ResponseEntity<>(appservices.getId(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Form>> get () {
        return new ResponseEntity<>(appservices.getAll(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Form> Update (@PathVariable Long id, @RequestBody Form form) {
        return new ResponseEntity<>(appservices.update(id,form), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        appservices.deleteId(id);
        return ResponseEntity.ok("Deleted successfully");
    }


    @DeleteMapping
    public void deleteAll(){
        appservices.delete();
    }
}
