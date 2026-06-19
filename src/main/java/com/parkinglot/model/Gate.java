package com.parkinglot.model;

import com.parkinglot.operator.Operator;

/**
 * Represents a physical entry or exit gate at the parking lot.
 * Called "Uti" in the diagram.
 */
public class Gate {

    private GateType gateType;
    private int gateNumber;
    private String name;
    private Operator operator;
    private OperatorUtility operatorUtility;

    public Gate() {}

    public Gate(int gateNumber, String name, GateType gateType, Operator operator) {
        this.gateNumber = gateNumber;
        this.name = name;
        this.gateType = gateType;
        this.operator = operator;
        this.operatorUtility = new OperatorUtility();
    }

    public GateType getGateType() { return gateType; }
    public void setGateType(GateType gateType) { this.gateType = gateType; }

    public int getGateNumber() { return gateNumber; }
    public void setGateNumber(int gateNumber) { this.gateNumber = gateNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Operator getOperator() { return operator; }
    public void setOperator(Operator operator) { this.operator = operator; }

    public OperatorUtility getOperatorUtility() { return operatorUtility; }
    public void setOperatorUtility(OperatorUtility operatorUtility) { this.operatorUtility = operatorUtility; }

    @Override
    public String toString() {
        return "Gate{gateNumber=" + gateNumber + ", name='" + name + "', type=" + gateType + "}";
    }
}
