package ru.nsu.romankin.xml.schema;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "parents-type", propOrder = {
        "parentId"
})
public class ParentsType {

    @XmlElement(name = "parent-id")
    protected List<IdType> parentId;


    public List<IdType> getParentId() {
        if (parentId == null) {
            parentId = new ArrayList<IdType>();
        }
        return this.parentId;
    }

}
