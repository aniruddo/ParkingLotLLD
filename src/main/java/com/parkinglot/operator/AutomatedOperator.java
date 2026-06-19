package com.parkinglot.operator;

import com.parkinglot.model.OperatorUtility;

/**
 * Automated (machine) operator at a gate; has an associated OperatorUtility.
 */
public class AutomatedOperator extends Operator {

    private OperatorUtility operatorUtility;

    public AutomatedOperator() {
        super();
        this.operatorUtility = new OperatorUtility();
    }

    public AutomatedOperator(String operatorId, String gateId) {
        super(operatorId, gateId);
        this.operatorUtility = new OperatorUtility();
    }

    public OperatorUtility getOperatorUtility() { return operatorUtility; }
    public void setOperatorUtility(OperatorUtility operatorUtility) { this.operatorUtility = operatorUtility; }
}
