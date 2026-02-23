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
@XmlType(name = "children-type", propOrder = {
        "childId"
})
public class ChildrenType {

    @XmlElement(name = "child-id")
    protected List<IdType> childId;
    @XmlAttribute(name = "count", required = true)
    protected BigInteger count;


    public List<IdType> getChildId() {
        if (childId == null) {
            childId = new ArrayList<IdType>();
        }
        return this.childId;
    }


    public BigInteger getCount() {
        return count;
    }


    public void setCount(BigInteger value) {
        this.count = value;
    }

}