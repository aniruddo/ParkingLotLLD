package com.parkinglot.operator;

/**
 * Abstract base class for all operators (human or automated) at a gate.
 */
public abstract class Operator {

    protected String operatorId;
    protected String gateId;

    public Operator() {}

    public Operator(String operatorId, String gateId) {
        this.operatorId = operatorId;
        this.gateId = gateId;
    }

    public String getOperatorId() { return operatorId; }
    public void setOperatorId(String operatorId) { this.operatorId = operatorId; }

    public String getGateId() { return gateId; }
    public void setGateId(String gateId) { this.gateId = gateId; }
}

