package com.google.firebase.firestore.model.mutation;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.v1.Value;

/* JADX INFO: loaded from: classes5.dex */
public class NumericMinimumTransformOperation extends NumericTransformOperation {
    public NumericMinimumTransformOperation(Value value) {
        super(value);
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToLocalView(Value value, Timestamp timestamp) {
        if (!Values.isNumber(value)) {
            return this.operand;
        }
        if (!isNan(value)) {
            if (isNan(this.operand)) {
                return this.operand;
            }
            if (Values.compare(this.operand, value) < 0) {
                return this.operand;
            }
        }
        return value;
    }

    private static boolean isNan(Value value) {
        return Values.isNanValue(value) || Values.isDecimal128Nan(value);
    }
}
