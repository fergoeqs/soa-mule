package org.fergoeqs.soap;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "FilterCondition", propOrder = {
    "field",
    "operator",
    "value"
})
public class FilterCondition {

    private static final ObjectMapper mapper = new ObjectMapper();
    
    protected String field;
    protected String operator;
    protected String value;

    @XmlElement(required = true)
    public String getField() {
        return field;
    }

    public void setField(String value) {
        this.field = value;
    }

    @XmlElement(required = true)
    public String getOperator() {
        return operator;
    }

    public void setOperator(String value) {
        this.operator = value;
    }

    @XmlElement(required = true)
    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
    
    public void setValueObject(Object obj) {
        if (obj == null) {
            this.value = null;
        } else if (obj instanceof String) {
            this.value = (String) obj;
        } else {
            try {
                this.value = mapper.writeValueAsString(obj);
            } catch (JsonProcessingException e) {
                this.value = obj.toString();
            }
        }
    }
}
