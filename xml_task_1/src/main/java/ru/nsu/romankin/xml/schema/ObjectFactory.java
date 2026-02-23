package ru.nsu.romankin.xml.schema;

import jakarta.xml.bind.annotation.XmlRegistry;



@XmlRegistry
public class ObjectFactory {



    public ObjectFactory() {
    }


    public People createPeople() {
        return new People();
    }


    public PersonType createPersonType() {
        return new PersonType();
    }


    public IdType createIdType() {
        return new IdType();
    }


    public ParentsType createParentsType() {
        return new ParentsType();
    }


    public ChildrenType createChildrenType() {
        return new ChildrenType();
    }


    public SiblingsType createSiblingsType() {
        return new SiblingsType();
    }

}
