package tech.olivier.bisonet.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.olivier.bisonet.Entities.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
