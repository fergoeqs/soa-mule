package org.fergoeqs.soap;

import javax.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "", propOrder = {
    "result"
})
@XmlRootElement(name = "OrderOrganizationsResponse", namespace = "http://fergoeqs.org/orgdirectory")
public class OrderOrganizationsResponse {

    protected String result;

    @XmlElement(namespace = "http://fergoeqs.org/orgdirectory", name = "result")
    public String getResult() {
        return result;
    }

    public void setResult(String value) {
        this.result = value;
    }
}
