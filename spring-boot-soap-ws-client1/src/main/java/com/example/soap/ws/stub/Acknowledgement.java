package com.example.soap.ws.stub;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Acknowledgement", propOrder = {"approved","message"})
@XmlRootElement(name = "Acknowledgement")
public class Acknowledgement {
    protected boolean approved;
    protected String message;

    public boolean isApproved() { return approved; }
    public void setApproved(boolean value) { this.approved = value; }

    public String getMessage() { return message; }
    public void setMessage(String value) { this.message = value; }
}
