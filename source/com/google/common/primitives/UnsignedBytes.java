package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.PrivilegedExceptionAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import kotlin.UByte$$ExternalSyntheticBackport0;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
public final class UnsignedBytes {
    public static final byte MAX_POWER_OF_TWO = -128;
    public static final byte MAX_VALUE = -1;
    private static final int UNSIGNED_MASK = 255;

    private static byte flip(byte b) {
        return (byte) (b ^ 128);
    }

    private UnsignedBytes() {
    }

    public static int toInt(byte value) {
        return UByte$$ExternalSyntheticBackport0.m(value);
    }

    public static byte checkedCast(long value) {
        Preconditions.checkArgument((value >> 8) == 0, "out of range: %s", value);
        return (byte) value;
    }

    public static byte saturatedCast(long value) {
        if (value > UByte$$ExternalSyntheticBackport0.m((byte) -1)) {
            return (byte) -1;
        }
        if (value < 0) {
            return (byte) 0;
        }
        return (byte) value;
    }

    public static int compare(byte a, byte b) {
        return UByte$$ExternalSyntheticBackport0.m(a) - UByte$$ExternalSyntheticBackport0.m(b);
    }

    public static byte min(byte... array) {
        Preconditions.checkArgument(array.length > 0);
        int iM = UByte$$ExternalSyntheticBackport0.m(array[0]);
        for (int i = 1; i < array.length; i++) {
            int iM2 = UByte$$ExternalSyntheticBackport0.m(array[i]);
            if (iM2 < iM) {
                iM = iM2;
            }
        }
        return (byte) iM;
    }

    public static byte max(byte... array) {
        Preconditions.checkArgument(array.length > 0);
        int iM = UByte$$ExternalSyntheticBackport0.m(array[0]);
        for (int i = 1; i < array.length; i++) {
            int iM2 = UByte$$ExternalSyntheticBackport0.m(array[i]);
            if (iM2 > iM) {
                iM = iM2;
            }
        }
        return (byte) iM;
    }

    public static String toString(byte x) {
        return toString(x, 10);
    }

    public static String toString(byte x, int radix) {
        Preconditions.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        return Integer.toString(UByte$$ExternalSyntheticBackport0.m(x), radix);
    }

    public static byte parseUnsignedByte(String string) {
        return parseUnsignedByte(string, 10);
    }

    public static byte parseUnsignedByte(String string, int radix) {
        int i = Integer.parseInt((String) Preconditions.checkNotNull(string), radix);
        if ((i >> 8) == 0) {
            return (byte) i;
        }
        throw new NumberFormatException("out of range: " + i);
    }

    public static String join(String separator, byte... array) {
        Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(array.length * (separator.length() + 3));
        sb.append(UByte$$ExternalSyntheticBackport0.m(array[0]));
        for (int i = 1; i < array.length; i++) {
            sb.append(separator).append(toString(array[i]));
        }
        return sb.toString();
    }

    public static Comparator<byte[]> lexicographicalComparator() {
        return LexicographicalComparatorHolder.BEST_COMPARATOR;
    }

    static Comparator<byte[]> lexicographicalComparatorJavaImpl() {
        return LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
    }

    static final class LexicographicalComparatorHolder {
        static final String UNSAFE_COMPARATOR_NAME = LexicographicalComparatorHolder.class.getName() + "$UnsafeComparator";
        static final Comparator<byte[]> BEST_COMPARATOR = getBestComparator();

        interface LexicographicalComparator extends Comparator<byte[]> {
            boolean isFunctional();
        }

        enum UnsafeComparator implements LexicographicalComparator {
            INSTANCE;

            static final int OFFSET_UNSAFE_APPROACH_IS_UNAVAILABLE = -1;
            static final boolean BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
            static final Unsafe theUnsafe = getUnsafe();
            static final int BYTE_ARRAY_BASE_OFFSET = getByteArrayBaseOffset();

            private static int getByteArrayBaseOffset() {
                Unsafe unsafe = theUnsafe;
                if (unsafe == null) {
                    return -1;
                }
                try {
                    int iArrayBaseOffset = unsafe.arrayBaseOffset(byte[].class);
                    int iArrayIndexScale = unsafe.arrayIndexScale(byte[].class);
                    if (Objects.equals(System.getProperty("sun.arch.data.model"), "64") && iArrayBaseOffset % 8 == 0 && iArrayIndexScale == 1) {
                        return iArrayBaseOffset;
                    }
                    return -1;
                } catch (UnsupportedOperationException unused) {
                }
            }

            private static Unsafe getUnsafe() {
                try {
                    return Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    try {
                        PrivilegedExceptionAction privilegedExceptionAction = new PrivilegedExceptionAction() { // from class: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator$$ExternalSyntheticLambda0
                            @Override // java.security.PrivilegedExceptionAction
                            public final Object run() {
                                return UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.lambda$getUnsafe$0();
                            }
                        };
                        try {
                            return (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, privilegedExceptionAction);
                        } catch (Exception unused2) {
                            return (Unsafe) privilegedExceptionAction.run();
                        }
                    } catch (Exception unused3) {
                        return null;
                    }
                }
            }

            static /* synthetic */ Unsafe lambda$getUnsafe$0() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                return null;
            }

            @Override // com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.LexicographicalComparator
            public boolean isFunctional() {
                return BYTE_ARRAY_BASE_OFFSET != -1;
            }

            @Override // java.util.Comparator
            public int compare(byte[] left, byte[] right) {
                Unsafe unsafe = (Unsafe) Objects.requireNonNull(theUnsafe);
                int iMin = Math.min(left.length, right.length);
                int i = iMin & (-8);
                int i2 = 0;
                while (i2 < i) {
                    int i3 = BYTE_ARRAY_BASE_OFFSET;
                    long j = i2;
                    long j2 = unsafe.getLong(left, ((long) i3) + j);
                    long j3 = unsafe.getLong(right, ((long) i3) + j);
                    if (j2 != j3) {
                        if (BIG_ENDIAN) {
                            return Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE);
                        }
                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2 ^ j3) & (-8);
                        return ((int) ((j2 >>> iNumberOfTrailingZeros) & 255)) - ((int) (255 & (j3 >>> iNumberOfTrailingZeros)));
                    }
                    i2 += 8;
                }
                while (i2 < iMin) {
                    int iCompare = UnsignedBytes.compare(left[i2], right[i2]);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    i2++;
                }
                return left.length - right.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }
        }

        enum PureJavaComparator implements Comparator<byte[]> {
            INSTANCE;

            @Override // java.util.Comparator
            public int compare(byte[] left, byte[] right) {
                int iMin = Math.min(left.length, right.length);
                for (int i = 0; i < iMin; i++) {
                    int iCompare = UnsignedBytes.compare(left[i], right[i]);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                }
                return left.length - right.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
            }
        }

        static Comparator<byte[]> getBestComparator() {
            try {
                LexicographicalComparator lexicographicalComparator = ((LexicographicalComparator[]) Objects.requireNonNull((LexicographicalComparator[]) Class.forName(UNSAFE_COMPARATOR_NAME).asSubclass(LexicographicalComparator.class).getEnumConstants()))[0];
                return lexicographicalComparator.isFunctional() ? lexicographicalComparator : UnsignedBytes.lexicographicalComparatorJavaImpl();
            } catch (Throwable unused) {
                return UnsignedBytes.lexicographicalComparatorJavaImpl();
            }
        }

        private LexicographicalComparatorHolder() {
        }
    }

    public static void sort(byte[] array) {
        Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(byte[] array, int fromIndex, int toIndex) {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = flip(array[i]);
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = flip(array[fromIndex]);
            fromIndex++;
        }
    }

    public static void sortDescending(byte[] array) {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(byte[] array, int fromIndex, int toIndex) {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = (byte) (array[i] ^ 127);
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = (byte) (array[fromIndex] ^ 127);
            fromIndex++;
        }
    }
}
