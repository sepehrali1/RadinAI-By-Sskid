package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public final class Quadruple implements Comparable<Quadruple> {
    private static final int HASH_NAN = -961;
    private final int biasedExponent;
    private final long mantHi;
    private final long mantLo;
    private final boolean negative;
    public static final Quadruple POSITIVE_ZERO = new Quadruple(false, 0, 0, 0);
    public static final Quadruple NEGATIVE_ZERO = new Quadruple(true, 0, 0, 0);
    public static final Quadruple NaN = new Quadruple(false, -1, Long.MIN_VALUE, 0);
    public static final Quadruple NEGATIVE_INFINITY = new Quadruple(true, -1, 0, 0);
    public static final Quadruple POSITIVE_INFINITY = new Quadruple(false, -1, 0, 0);
    private static final Quadruple MIN_LONG = new Quadruple(true, bias(63), 0, 0);
    private static final Quadruple POSITIVE_ONE = new Quadruple(false, bias(0), 0, 0);
    private static final Quadruple NEGATIVE_ONE = new Quadruple(true, bias(0), 0, 0);

    private static final int bias(int i) {
        return i + Integer.MAX_VALUE;
    }

    public Quadruple(boolean z, int i, long j, long j2) {
        this.negative = z;
        this.biasedExponent = i;
        this.mantHi = j;
        this.mantLo = j2;
    }

    public boolean negative() {
        return this.negative;
    }

    public int biasedExponent() {
        return this.biasedExponent;
    }

    public long mantHi() {
        return this.mantHi;
    }

    public long mantLo() {
        return this.mantLo;
    }

    public int exponent() {
        return this.biasedExponent - Integer.MAX_VALUE;
    }

    public boolean isZero() {
        return this.biasedExponent == 0 && this.mantHi == 0 && this.mantLo == 0;
    }

    public boolean isInfinite() {
        return this.biasedExponent == -1 && this.mantHi == 0 && this.mantLo == 0;
    }

    public boolean isNaN() {
        if (this.biasedExponent == -1) {
            return (this.mantHi == 0 && this.mantLo == 0) ? false : true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Quadruple)) {
            return false;
        }
        Quadruple quadruple = (Quadruple) obj;
        if (isNaN()) {
            return quadruple.isNaN();
        }
        return this.negative == quadruple.negative && this.biasedExponent == quadruple.biasedExponent && this.mantHi == quadruple.mantHi && this.mantLo == quadruple.mantLo;
    }

    public int hashCode() {
        if (isNaN()) {
            return HASH_NAN;
        }
        int i = (((this.negative ? 1231 : 1237) * 31) + this.biasedExponent) * 31;
        long j = this.mantHi;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.mantLo;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // java.lang.Comparable
    public int compareTo(Quadruple quadruple) {
        int i = 1;
        if (isNaN()) {
            return !quadruple.isNaN() ? 1 : 0;
        }
        int i2 = -1;
        if (quadruple.isNaN()) {
            return -1;
        }
        if (this.negative) {
            if (!quadruple.negative) {
                return -1;
            }
        } else {
            if (quadruple.negative) {
                return 1;
            }
            i2 = 1;
            i = -1;
        }
        int iCompare = Integer.compare(this.biasedExponent - Integer.MIN_VALUE, quadruple.biasedExponent - Integer.MIN_VALUE);
        if (iCompare >= 0) {
            if (iCompare <= 0) {
                int iCompare2 = Long.compare(this.mantHi - Long.MIN_VALUE, quadruple.mantHi - Long.MIN_VALUE);
                if (iCompare2 >= 0) {
                    if (iCompare2 <= 0) {
                        int iCompare3 = Long.compare(this.mantLo - Long.MIN_VALUE, quadruple.mantLo - Long.MIN_VALUE);
                        if (iCompare3 >= 0) {
                            if (iCompare3 <= 0) {
                                return 0;
                            }
                        }
                    }
                }
            }
            return i2;
        }
        return i;
    }

    public static Quadruple fromLong(long j) {
        if (j == Long.MIN_VALUE) {
            return MIN_LONG;
        }
        if (j == 0) {
            return POSITIVE_ZERO;
        }
        if (j == 1) {
            return POSITIVE_ONE;
        }
        if (j == -1) {
            return NEGATIVE_ONE;
        }
        boolean z = j < 0;
        if (z) {
            j = -j;
        }
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j);
        return new Quadruple(z, bias(63 - iNumberOfLeadingZeros), j << (iNumberOfLeadingZeros + 1), 0L);
    }

    public static Quadruple fromDouble(double d) {
        if (Double.isNaN(d)) {
            return NaN;
        }
        if (Double.isInfinite(d)) {
            return d < 0.0d ? NEGATIVE_INFINITY : POSITIVE_INFINITY;
        }
        if (Double.compare(d, 0.0d) == 0) {
            return POSITIVE_ZERO;
        }
        if (Double.compare(d, -0.0d) == 0) {
            return NEGATIVE_ZERO;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        long j = jDoubleToLongBits << 12;
        long j2 = (jDoubleToLongBits >>> 52) & 2047;
        if (j2 == 0) {
            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j);
            j = iNumberOfLeadingZeros < 63 ? j << (iNumberOfLeadingZeros + 1) : 0L;
            j2 = -iNumberOfLeadingZeros;
        }
        return new Quadruple(d < 0.0d, bias((int) (j2 - 1023)), j, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Quadruple fromString(String str) {
        int i;
        boolean z;
        int i2;
        int i3;
        char c;
        if (str.equals("NaN")) {
            return NaN;
        }
        if (str.equals("-Infinity")) {
            return NEGATIVE_INFINITY;
        }
        if (str.equals("Infinity") || str.equals("+Infinity")) {
            return POSITIVE_INFINITY;
        }
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[charArray.length];
        int length = charArray.length;
        int i4 = 1;
        if (length <= 0) {
            i = 0;
            z = i;
        } else {
            char c2 = charArray[0];
            if (c2 == '-') {
                i = 1;
                z = i;
            } else if (c2 == '+') {
                z = 0;
                i = 1;
            } else {
                i = 0;
                z = i;
            }
        }
        int i5 = 0;
        while (i < length && Character.isDigit(charArray[i])) {
            bArr[i5] = (byte) (charArray[i] - '0');
            i5++;
            i++;
        }
        if (i >= length || charArray[i] != '.') {
            i2 = i5;
            i3 = 0;
        } else {
            int i6 = i + 1;
            i2 = i5;
            int i7 = i6;
            while (i7 < length && Character.isDigit(charArray[i7])) {
                bArr[i2] = (byte) (charArray[i7] - '0');
                i2++;
                i7++;
            }
            int i8 = i7;
            i3 = i6 - i7;
            i = i8;
        }
        if (i < length && ((c = charArray[i]) == 'e' || c == 'E')) {
            int i9 = i + 1;
            if (i9 < length) {
                char c3 = charArray[i9];
                if (c3 == '-') {
                    i9 = i + 2;
                    i4 = -1;
                } else if (c3 == '+') {
                    i9 = i + 2;
                }
            }
            int i10 = 0;
            i = i9;
            while (i < length && Character.isDigit(charArray[i])) {
                int i11 = i + 1;
                i10 = ((i10 * 10) + charArray[i]) - 48;
                if (i11 - i9 > 9) {
                    throw new NumberFormatException("Exponent too large " + str);
                }
                i = i11;
            }
            if (i == i9) {
                throw new NumberFormatException("Invalid number " + str);
            }
            i3 += i10 * i4;
        }
        if (i2 == 0 || i != length) {
            throw new NumberFormatException("Invalid number " + str);
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        QuadrupleBuilder decimal = QuadrupleBuilder.parseDecimal(bArr2, i3);
        return new Quadruple(z, decimal.exponent, decimal.mantHi, decimal.mantLo);
    }
}
