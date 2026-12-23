package com.google.firebase.firestore.model.mutation;

import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.v1.Value;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NumericTransformOperation implements TransformOperation {
    protected final Value operand;

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToRemoteDocument(Value value, Value value2) {
        return value2;
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value computeBaseValue(Value value) {
        return null;
    }

    public NumericTransformOperation(Value value) {
        Assert.hardAssert(Values.isNumber(value), "NumericTransformOperation expects a numeric operand", new Object[0]);
        this.operand = value;
    }

    public Value getOperand() {
        return this.operand;
    }

    protected double operandAsDouble() {
        return Values.getDouble(this.operand);
    }

    protected long operandAsLong() {
        return Values.getLong(this.operand);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.operand.equals(((NumericTransformOperation) obj).operand);
    }

    public int hashCode() {
        return (getClass().hashCode() * 31) + this.operand.hashCode();
    }
}
