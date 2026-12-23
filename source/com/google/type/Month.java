package com.google.type;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes6.dex */
public enum Month implements Internal.EnumLite {
    MONTH_UNSPECIFIED(0),
    JANUARY(1),
    FEBRUARY(2),
    MARCH(3),
    APRIL(4),
    MAY(5),
    JUNE(6),
    JULY(7),
    AUGUST(8),
    SEPTEMBER(9),
    OCTOBER(10),
    NOVEMBER(11),
    DECEMBER(12),
    UNRECOGNIZED(-1);

    public static final int APRIL_VALUE = 4;
    public static final int AUGUST_VALUE = 8;
    public static final int DECEMBER_VALUE = 12;
    public static final int FEBRUARY_VALUE = 2;
    public static final int JANUARY_VALUE = 1;
    public static final int JULY_VALUE = 7;
    public static final int JUNE_VALUE = 6;
    public static final int MARCH_VALUE = 3;
    public static final int MAY_VALUE = 5;
    public static final int MONTH_UNSPECIFIED_VALUE = 0;
    public static final int NOVEMBER_VALUE = 11;
    public static final int OCTOBER_VALUE = 10;
    public static final int SEPTEMBER_VALUE = 9;
    private static final Internal.EnumLiteMap<Month> internalValueMap = new Internal.EnumLiteMap<Month>() { // from class: com.google.type.Month.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public Month findValueByNumber(int i) {
            return Month.forNumber(i);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            return Internal.throwCannotGetNumberOfUnrecognized();
        }
        return this.value;
    }

    @Deprecated
    public static Month valueOf(int i) {
        return forNumber(i);
    }

    public static Month forNumber(int i) {
        switch (i) {
            case 0:
                return MONTH_UNSPECIFIED;
            case 1:
                return JANUARY;
            case 2:
                return FEBRUARY;
            case 3:
                return MARCH;
            case 4:
                return APRIL;
            case 5:
                return MAY;
            case 6:
                return JUNE;
            case 7:
                return JULY;
            case 8:
                return AUGUST;
            case 9:
                return SEPTEMBER;
            case 10:
                return OCTOBER;
            case 11:
                return NOVEMBER;
            case 12:
                return DECEMBER;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<Month> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return MonthVerifier.INSTANCE;
    }

    private static final class MonthVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new MonthVerifier();

        private MonthVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return Month.forNumber(i) != null;
        }
    }

    Month(int i) {
        this.value = i;
    }
}
