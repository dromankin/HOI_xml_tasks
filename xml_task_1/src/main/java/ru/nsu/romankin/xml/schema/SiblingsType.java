package ru.nsu.romankin.xml.schema;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;




@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "siblings-type", propOrder = {
        "siblingId"
})
public class SiblingsType {

    @XmlElement(name = "sibling-id")
    protected List<IdType> siblingId;
    @XmlAttribute(name = "count", required = true)
    protected BigInteger count;


    public List<IdType> getSiblingId() {
        if (siblingId == null) {
            siblingId = new ArrayList<IdType>();
        }
        return this.siblingId;
    }


    public void setCount(BigInteger value) {
        this.count = value;
    }


    public BigInteger getCount() {
        return count;
    }

}