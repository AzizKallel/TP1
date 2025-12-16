package com.example.soap.ws.stub;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CustomerRequest", propOrder = {"customerId","loanAmount"})
@XmlRootElement(name = "CustomerRequest")
public class CustomerRequest {
    protected int customerId;
    protected double loanAmount;

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int value) { this.customerId = value; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double value) { this.loanAmount = value; }
}
