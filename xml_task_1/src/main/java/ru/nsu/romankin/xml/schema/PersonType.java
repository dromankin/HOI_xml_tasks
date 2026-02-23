package ru.nsu.romankin.xml.schema;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlID;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.CollapsedStringAdapter;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;



@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "person-type", propOrder = {
        "spouse",
        "parents",
        "siblings",
        "children"
})
public class PersonType {

    protected IdType spouse;
    protected ParentsType parents;
    protected SiblingsType siblings;
    protected ChildrenType children;
    @XmlAttribute(name = "id", required = true)
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    @XmlID
    @XmlSchemaType(name = "ID")
    protected String id;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "gender", required = true)
    protected GenderType gender;


    public IdType getSpouse() {
        return spouse;
    }


    public void setSpouse(IdType value) {
        this.spouse = value;
    }

    public ParentsType getParents() {
        return parents;
    }


    public void setParents(ParentsType value) {
        this.parents = value;
    }


    public SiblingsType getSiblings() {
        return siblings;
    }


    public void setSiblings(SiblingsType value) {
        this.siblings = value;
    }


    public ChildrenType getChildren() {
        return children;
    }


    public void setChildren(ChildrenType value) {
        this.children = value;
    }


    public String getId() {
        return id;
    }

    public void setId(String value) {
        this.id = value;
    }


    public String getName() {
        return name;
    }


    public void setName(String value) {
        this.name = value;
    }


    public GenderType getGender() {
        return gender;
    }


    public void setGender(GenderType value) {
        this.gender = value;
    }

}
