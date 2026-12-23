package com.google.firebase.firestore.model.mutation;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.v1.Value;

/* JADX INFO: loaded from: classes5.dex */
public class NumericIncrementTransformOperation extends NumericTransformOperation {
    private long safeIncrement(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j3) & (j2 ^ j3)) >= 0) {
            return j3;
        }
        return j3 >= 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
    }

    private int safeIncrementInt32(int i, int i2) {
        int i3 = i + i2;
        if (((i ^ i3) & (i2 ^ i3)) >= 0) {
            return i3;
        }
        return i3 >= 0 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
    }

    public NumericIncrementTransformOperation(Value value) {
        super(value);
    }

    @Override // com.google.firebase.firestore.model.mutation.NumericTransformOperation, com.google.firebase.firestore.model.mutation.TransformOperation
    public Value computeBaseValue(Value value) {
        return Values.isNumber(value) ? value : Value.newBuilder().setIntegerValue(0L).build();
    }

    @Override // com.google.firebase.firestore.model.mutation.TransformOperation
    public Value applyToLocalView(Value value, Timestamp timestamp) {
        Value valueComputeBaseValue = computeBaseValue(value);
        if (Values.isDecimal128Value(valueComputeBaseValue) || Values.isDecimal128Value(this.operand)) {
            return decimal128Value(Values.getDouble(valueComputeBaseValue) + operandAsDouble());
        }
        if (Values.isInt32Value(valueComputeBaseValue)) {
            int integerValue = (int) valueComputeBaseValue.getMapValue().getFieldsOrThrow(Values.RESERVED_INT32_KEY).getIntegerValue();
            if (Values.isDouble(this.operand)) {
                return Value.newBuilder().setDoubleValue(((double) integerValue) + this.operand.getDoubleValue()).build();
            }
            if (Values.isInteger(this.operand)) {
                return Value.newBuilder().setIntegerValue(safeIncrement(integerValue, this.operand.getIntegerValue())).build();
            }
            if (Values.isInt32Value(this.operand)) {
                return Values.getInt32(safeIncrementInt32(integerValue, (int) this.operand.getMapValue().getFieldsOrThrow(Values.RESERVED_INT32_KEY).getIntegerValue()));
            }
            throw Assert.fail("Unexpected operand type: " + this.operand, new Object[0]);
        }
        if (Values.isInteger(valueComputeBaseValue) && (Values.isInteger(this.operand) || Values.isInt32Value(this.operand))) {
            return Value.newBuilder().setIntegerValue(safeIncrement(valueComputeBaseValue.getIntegerValue(), operandAsLong())).build();
        }
        if (Values.isInteger(valueComputeBaseValue)) {
            return Value.newBuilder().setDoubleValue(valueComputeBaseValue.getIntegerValue() + operandAsDouble()).build();
        }
        return Value.newBuilder().setDoubleValue(valueComputeBaseValue.getDoubleValue() + operandAsDouble()).build();
    }

    private static Value decimal128Value(double d) {
        if (Double.isNaN(d)) {
            return Values.getDecimal128("NaN");
        }
        if (d == Double.POSITIVE_INFINITY) {
            return Values.getDecimal128("Infinity");
        }
        if (d == Double.NEGATIVE_INFINITY) {
            return Values.getDecimal128("-Infinity");
        }
        if (Double.doubleToRawLongBits(d) == Double.doubleToRawLongBits(-0.0d)) {
            return Values.getDecimal128("-0");
        }
        long j = (long) d;
        if (j == d) {
            return Values.getDecimal128(String.valueOf(j));
        }
        return Values.getDecimal128(Double.toString(d));
    }
}
