package com.parkinglot.operator;

import com.parkinglot.model.OperatorUtility;

/**
 * Human operator at a gate; has personal details and an OperatorUtility.
 */
public class HumanOperator extends Operator {

    private OperatorUtility operatorUtility;
    private String name;
    private String otherDetails;

    public HumanOperator() {
        super();
        this.operatorUtility = new OperatorUtility();
    }

    public HumanOperator(String operatorId, String gateId, String name, String otherDetails) {
        super(operatorId, gateId);
        this.name = name;
        this.otherDetails = otherDetails;
        this.operatorUtility = new OperatorUtility();
    }

    public OperatorUtility getOperatorUtility() { return operatorUtility; }
    public void setOperatorUtility(OperatorUtility operatorUtility) { this.operatorUtility = operatorUtility; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOtherDetails() { return otherDetails; }
    public void setOtherDetails(String otherDetails) { this.otherDetails = otherDetails; }
}
