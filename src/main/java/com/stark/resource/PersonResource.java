package com.stark.resource;

import com.stark.entity.PersonEntity;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/person")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PersonResource {

    @GET
    public List<PersonEntity> getPerson() {
        return PersonEntity.listAll();
    }

    @GET
    @Path("/findBy")
    public List<PersonEntity> getByData(
            @HeaderParam(value = "name") final String name,
            @HeaderParam(value = "age") final String age,
            @HeaderParam(value = "year-of-birth") final String year) {

        if (name != null)
            return PersonEntity.findByName(name);
        if (age != null)
            return PersonEntity.findByAge(Integer.parseInt(age));
        if (year != null)
            return PersonEntity.findByYear(Integer.parseInt(year));

        return List.of();
    }

    @POST
    @Transactional
    public PersonEntity createPerson(PersonEntity personEntity) {

        personEntity.id = null;
        personEntity.persistAndFlush();

        return personEntity;
    }

    @PUT
    @Transactional
    public PersonEntity updatePerson(PersonEntity personEntity) {

        final PersonEntity person = PersonEntity.findById(personEntity.id);
        person.name = personEntity.name;
        person.age = personEntity.age;
        person.yearBirth = personEntity.yearBirth;

        person.persistAndFlush();

        return person;
    }

    @DELETE
    @Transactional
    public void removePerson(@QueryParam("id") int id) {

        PersonEntity.deleteById(id);
    }
}
