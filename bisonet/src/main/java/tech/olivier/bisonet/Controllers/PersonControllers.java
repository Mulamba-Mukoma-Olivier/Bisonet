package tech.olivier.bisonet.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.olivier.bisonet.Entities.Person;
import tech.olivier.bisonet.Services.PersonService;

import java.util.List;

@RestController
@RequestMapping("api/person")
public class PersonControllers {

    @Autowired
    private PersonService  personService;

    @GetMapping
    public List<Person> getAllPeople(){
        return this.personService.getAllPerson();
    }
}
