package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public class QuadrupleBuilder {
    static final int EXPONENT_BIAS = Integer.MAX_VALUE;
    static final long EXPONENT_OF_INFINITY = 4294967295L;
    static final long HIGHER_32_BITS = -4294967296L;
    static final long HIGH_BIT = Long.MIN_VALUE;
    static final long LOWER_32_BITS = 4294967295L;
    static final int MAX_EXP10 = 646456993;
    static final int MAX_MANTISSA_LENGTH = 59;
    static final int MIN_EXP10 = -646457032;
    static final double POW_2_31 = 2.147483648E9d;
    static final double TWO_POW_63_DIV_10 = 9.2233720368547763E17d;
    public int exponent;
    public long mantHi;
    public long mantLo;
    static final double LOG2_10 = Math.log(10.0d) / Math.log(2.0d);
    static final double LOG2_E = 1.0d / Math.log(2.0d);
    private static final long[][] POS_POWERS_OF_2 = {new long[]{1, 1844674407370955161L, -7378697629483820647L, -7378697629483820646L}, new long[]{1, 3689348814741910323L, 3689348814741910323L, 3689348814741910324L}, new long[]{1, 7378697629483820646L, 7378697629483820646L, 7378697629483820647L}, new long[]{2, 2951479051793528258L, -8116567392432202712L, -737869762948382064L}, new long[]{3, 4722366482869645213L, -5607810198407703692L, -4869940435459321626L}, new long[]{5, -6357485877563259869L, 1139270913992301907L, -3612610359395278588L}, new long[]{10, 7922816251426433759L, 6537434485812897421L, -7503133875254028946L}, new long[]{20, 3402823669209384634L, -6756192433053155999L, 434502812078806219L}, new long[]{39, 6277101735386680763L, -3029150484284406771L, 4980338030897529499L}, new long[]{78, 2135987035920910082L, 7286864317269821293L, 1470929914900401402L}, new long[]{155, 2473304014731045340L, -7285998863072907808L, -1249119937827942864L}, new long[]{309, 3316158518186977171L, 1610101194367568473L, 2505321366944869367L}, new long[]{617, 5961435402259919231L, 8541288306462491492L, -5529160668814206377L}, new long[]{1234, 1926557440885621868L, -8115982853534937961L, 4973663491106771606L}, new long[]{2467, 2012075170664720308L, 5203521067837755057L, 4252902708988064798L}, new long[]{4933, 2194667241128661798L, -8448831084921001245L, 2882452207710407228L}, new long[]{9865, 2611064738599533141L, 4667649273809606933L, 5480838552042273826L}, new long[]{19729, 3695860387023220540L, -6828522718492124016L, -2703632626649942104L}, new long[]{39457, 7404766904006053691L, -6286299805622229989L, 5501995613499181412L}, new long[]{78914, 2972371312984624324L, -8515209585904876538L, 3934513978629065883L}, new long[]{157827, 4789458338529041696L, 8874761816389274466L, -1112034990949293556L}, new long[]{315653, -6011535407699982084L, 53738705337609241L, 5451751215914427447L}, new long[]{631306, 8382748410739091470L, 5595760811601129281L, 5808897528453025485L}, new long[]{1262612, 3809369861530133413L, 7258727891356815428L, -5747969065174052023L}, new long[]{2525223, 7866590810795563528L, -6871261120780735632L, 1738499114246505760L}, new long[]{5050446, 3354697757892663011L, 3122677384963859433L, 1903788099230575219L}, new long[]{10100891, 6100804023648459231L, -2859688978956919665L, -5978941681206512582L}, new long[]{20201782, 2017689928707321463L, -7045750258458453972L, -2789149055805603761L}, new long[]{40403563, 2206932904874568912L, -8359968077355088794L, 7871099721466003992L}, new long[]{80807125, 2640331988754402584L, -952243349123318951L, -6373590220505338551L}, new long[]{161614249, 3779178039757925203L, 4593549380955514492L, 2162745452984644395L}, new long[]{323228497, 7742388900241556266L, 8212051283157458959L, -8084637243747679988L}, new long[]{646456994, 3249602512132054904L, 4645955491659115631L, 2401850457105738694L}};
    private static final long[][] NEG_POWERS_OF_2 = {new long[]{1, 1844674407370955161L, -7378697629483820647L, -7378697629483820646L}, new long[]{0, Long.MIN_VALUE, 0, 0}, new long[]{0, 4611686018427387904L, 0, 1}, new long[]{-1, -6917529027641081856L, 0, 0}, new long[]{-2, 7205759403792793600L, 0, 0}, new long[]{-4, 2814749767106560000L, 0, 1}, new long[]{-9, 4294967296000000000L, 0, 1}, new long[]{-19, -8446744073709551616L, 0, 0}, new long[]{-38, 5421010862427522170L, 687399551400673280L, 1}, new long[]{-77, -2515824962385028846L, 5327493063679123134L, -6154033176549089278L}, new long[]{-154, -4688533805412153853L, -6126209340986631942L, 6675599427733050225L}, new long[]{-308, -8185402070463610993L, 6273243709394548296L, 6440670082096085128L}, new long[]{-616, 5708060961156115120L, -9119784724436679254L, -4052321278278386442L}, new long[]{-1233, -784028200337326125L, -2428617583397857188L, 5356816969625239316L}, new long[]{-2466, -1534733435035406345L, 1614368466976504750L, 8601533998869527035L}, new long[]{-4932, -2941780016108734772L, -1721516453171399403L, -4395877029324825139L}, new long[]{-9864, -5414421975734615332L, -3129711901346405067L, 6308761762498734157L}, new long[]{-19728, 9207121787276552771L, 2686637268731583271L, 6864278666688451401L}, new long[]{-39456, 4595450084145690875L, 7667683976197477395L, 449294573396472465L}, new long[]{-78913, -6998565798188067393L, 3110751028328854690L, 1120171678522345134L}, new long[]{-157826, 7104819436125367673L, -3455495517457938314L, -1625794586193017604L}, new long[]{-315652, 2736442757499254003L, 4679685605244421446L, -6715649259643878554L}, new long[]{-631305, 4059317424879466168L, 1990423776449209129L, -4390560725205416457L}, new long[]{-1262611, 8932773117080711014L, 7396631747502695834L, -6799072885061151787L}, new long[]{-2525222, 4325665019387541401L, -3786588569225635136L, 5763493405214599753L}, new long[]{-5050445, -8303285810730435686L, 7822744214343089676L, 1615945487545495999L}, new long[]{-10100890, 5577664281657086504L, 2124849129118726579L, 8904011362647467789L}, new long[]{-20201781, -1581795595776273107L, -5148536553832158111L, -8267332123526187041L}, new long[]{-40403562, -3027953308963650998L, -6337049666019854160L, -6402029622670676866L}, new long[]{-80807124, -5558881169716582511L, -3931439961203463912L, 320416584029509902L}, new long[]{-161614248, 9004136966850474441L, 7308686012685280919L, 1358577080284203015L}, new long[]{-323228496, 4395056503947017296L, -4699306296890259343L, -2196499394335464780L}, new long[]{-646456993, -7975236692405855590L, 4273141307571403437L, -395829882139660876L}};
    private final long[] buffer4x64B = new long[4];
    private final long[] buffer6x32A = new long[6];
    private final long[] buffer6x32B = new long[6];
    private final long[] buffer6x32C = new long[6];
    private final long[] buffer12x32 = new long[12];

    public static QuadrupleBuilder parseDecimal(byte[] bArr, int i) {
        QuadrupleBuilder quadrupleBuilder = new QuadrupleBuilder();
        quadrupleBuilder.parse(bArr, i);
        return quadrupleBuilder;
    }

    private void parse(byte[] bArr, int i) {
        int i2;
        int length = i + (bArr.length - 1);
        this.exponent = 0;
        this.mantHi = 0L;
        this.mantLo = 0L;
        long[] jArr = this.buffer6x32C;
        int mantissa = parseMantissa(bArr, jArr);
        if (!(mantissa == 0 && isEmpty(jArr)) && (i2 = length + mantissa) >= MIN_EXP10) {
            if (i2 > MAX_EXP10) {
                this.exponent = -1;
            } else {
                findBinaryMantissa(i2, findBinaryExponent(i2, jArr), jArr);
            }
        }
    }

    private int parseMantissa(byte[] bArr, long[] jArr) {
        for (int i = 0; i < 6; i++) {
            jArr[i] = 0;
        }
        int i2 = 0;
        while (i2 < bArr.length && bArr[i2] == 0) {
            i2++;
        }
        if (i2 == bArr.length) {
            return 0;
        }
        int iAddCarry = -i2;
        if (bArr.length - i2 > MAX_MANTISSA_LENGTH) {
            boolean z = bArr[MAX_MANTISSA_LENGTH] >= 5;
            byte[] bArr2 = new byte[MAX_MANTISSA_LENGTH];
            for (int i3 = 0; i3 < MAX_MANTISSA_LENGTH; i3++) {
                bArr2[i3] = bArr[i3 + i2];
            }
            if (z) {
                iAddCarry += addCarry(bArr2);
            }
            i2 = 0;
            bArr = bArr2;
        }
        for (int length = bArr.length - 1; length >= i2; length--) {
            jArr[0] = jArr[0] | (((long) bArr[length]) << 32);
            divBuffBy10(jArr);
        }
        return iAddCarry;
    }

    private void divBuffBy10(long[] jArr) {
        int length = jArr.length;
        int i = 0;
        while (i < length) {
            long j = jArr[i];
            long j2 = j % 10;
            jArr[i] = j / 10;
            i++;
            if (i < length) {
                jArr[i] = jArr[i] + (j2 << 32);
            }
        }
    }

    private boolean isEmpty(long[] jArr) {
        for (long j : jArr) {
            if (j != 0) {
                return false;
            }
        }
        return true;
    }

    private int addCarry(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b = bArr[length];
            if (b == 9) {
                bArr[length] = 0;
            } else {
                bArr[length] = (byte) (b + 1);
                return 0;
            }
        }
        bArr[0] = 1;
        return 1;
    }

    private double findBinaryExponent(int i, long[] jArr) {
        return (long) Math.floor((((double) i) * LOG2_10) + log2(((jArr[0] << 31) | (jArr[1] >>> 1)) / TWO_POW_63_DIV_10));
    }

    private double log2(double d) {
        return LOG2_E * Math.log(d);
    }

    private void findBinaryMantissa(int i, double d, long[] jArr) {
        long[] jArr2 = this.buffer4x64B;
        powerOfTwo(-d, jArr2);
        long[] jArr3 = this.buffer12x32;
        multUnpacked6x32byPacked(jArr, jArr2, jArr3);
        multBuffBy10(jArr3);
        if (jArr2[0] != (-i)) {
            multBuffBy10(jArr3);
        }
        double dNormalizeMant = d + ((double) normalizeMant(jArr3)) + 2.147483647E9d;
        if (dNormalizeMant <= 0.0d) {
            return;
        }
        long jRoundUp = (long) (dNormalizeMant + ((double) roundUp(jArr3)));
        if (jRoundUp >= 4294967295L) {
            this.exponent = -1;
            return;
        }
        this.exponent = (int) jRoundUp;
        this.mantHi = (jArr3[0] << 32) + jArr3[1];
        this.mantLo = (jArr3[2] << 32) + jArr3[3];
    }

    private void powerOfTwo(double d, long[] jArr) {
        if (d == 0.0d) {
            array_copy(POS_POWERS_OF_2[0], jArr);
            return;
        }
        long[][] jArr2 = POS_POWERS_OF_2;
        if (d < 0.0d) {
            d = -d;
            jArr2 = NEG_POWERS_OF_2;
        }
        double d2 = POW_2_31;
        int i = 32;
        boolean z = true;
        while (d > 0.0d) {
            if (d >= d2) {
                if (z) {
                    array_copy(jArr2[i], jArr);
                    z = false;
                } else {
                    multPacked3x64_AndAdjustExponent(jArr, jArr2[i], jArr);
                }
                d -= d2;
            }
            i--;
            d2 *= 0.5d;
        }
    }

    private void array_copy(long[] jArr, long[] jArr2) {
        for (int i = 0; i < jArr2.length; i++) {
            jArr2[i] = jArr[i];
        }
    }

    private void multPacked3x64_AndAdjustExponent(long[] jArr, long[] jArr2, long[] jArr3) {
        multPacked3x64_simply(jArr, jArr2, this.buffer12x32);
        int iCorrectPossibleUnderflow = correctPossibleUnderflow(this.buffer12x32);
        pack_6x32_to_3x64(this.buffer12x32, jArr3);
        jArr3[0] = jArr[0] + jArr2[0] + ((long) iCorrectPossibleUnderflow);
    }

    private void multPacked3x64_simply(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < jArr3.length; i++) {
            jArr3[i] = 0;
        }
        unpack_3x64_to_6x32(jArr, this.buffer6x32A);
        unpack_3x64_to_6x32(jArr2, this.buffer6x32B);
        for (int i2 = 5; i2 >= 0; i2--) {
            for (int i3 = 5; i3 >= 0; i3--) {
                long j = this.buffer6x32A[i2] * this.buffer6x32B[i3];
                int i4 = i3 + i2;
                int i5 = i4 + 1;
                jArr3[i5] = jArr3[i5] + (j & 4294967295L);
                jArr3[i4] = jArr3[i4] + (j >>> 32);
            }
        }
        for (int i6 = 11; i6 >= 1; i6--) {
            int i7 = i6 - 1;
            jArr3[i7] = jArr3[i7] + (jArr3[i6] >>> 32);
            jArr3[i6] = jArr3[i6] & 4294967295L;
        }
    }

    private int correctPossibleUnderflow(long[] jArr) {
        int i = 0;
        while (isLessThanOne(jArr)) {
            multBuffBy10(jArr);
            i--;
        }
        return i;
    }

    private boolean isLessThanOne(long[] jArr) {
        long j = jArr[0];
        if (j < 429496729) {
            return true;
        }
        if (j > 429496729) {
            return false;
        }
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 < 2576980377L) {
                return true;
            }
            if (j2 > 2576980377L) {
                return false;
            }
        }
        return false;
    }

    private void multUnpacked6x32byPacked(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < jArr3.length; i++) {
            jArr3[i] = 0;
        }
        long[] jArr4 = this.buffer6x32B;
        unpack_3x64_to_6x32(jArr2, jArr4);
        int length = jArr.length - 1;
        for (int i2 = length; i2 >= 0; i2--) {
            for (int i3 = length; i3 >= 0; i3--) {
                long j = jArr[i2] * jArr4[i3];
                int i4 = i3 + i2;
                int i5 = i4 + 1;
                jArr3[i5] = jArr3[i5] + (j & 4294967295L);
                jArr3[i4] = jArr3[i4] + (j >>> 32);
            }
        }
        for (int i6 = 11; i6 >= 1; i6--) {
            int i7 = i6 - 1;
            jArr3[i7] = jArr3[i7] + (jArr3[i6] >>> 32);
            jArr3[i6] = jArr3[i6] & 4294967295L;
        }
    }

    private void multBuffBy10(long[] jArr) {
        int length = jArr.length;
        int i = length - 1;
        jArr[0] = jArr[0] & 4294967295L;
        jArr[i] = jArr[i] * 10;
        for (int i2 = length - 2; i2 >= 0; i2--) {
            int i3 = i2 + 1;
            jArr[i2] = (jArr[i2] * 10) + (jArr[i3] >>> 32);
            jArr[i3] = jArr[i3] & 4294967295L;
        }
    }

    private int normalizeMant(long[] jArr) {
        int iNumberOfLeadingZeros = 31 - Long.numberOfLeadingZeros(jArr[0]);
        if (iNumberOfLeadingZeros != 0) {
            divBuffByPower2(jArr, iNumberOfLeadingZeros);
        }
        return iNumberOfLeadingZeros;
    }

    private int roundUp(long[] jArr) {
        addToBuff(jArr, 5, 100L);
        addToBuff(jArr, 4, 2147483648L);
        if ((jArr[0] & (-8589934592L)) == 0) {
            return 0;
        }
        divBuffByPower2(jArr, 1);
        return 1;
    }

    private void pack_6x32_to_3x64(long[] jArr, long[] jArr2) {
        jArr2[1] = (jArr[0] << 32) + jArr[1];
        jArr2[2] = (jArr[2] << 32) + jArr[3];
        jArr2[3] = (jArr[4] << 32) + jArr[5];
    }

    private void unpack_3x64_to_6x32(long[] jArr, long[] jArr2) {
        long j = jArr[1];
        jArr2[0] = j >>> 32;
        jArr2[1] = j & 4294967295L;
        jArr2[2] = jArr[2] >>> 32;
        jArr2[3] = jArr[2] & 4294967295L;
        long j2 = jArr[3];
        jArr2[4] = j2 >>> 32;
        jArr2[5] = j2 & 4294967295L;
    }

    private void divBuffByPower2(long[] jArr, int i) {
        int length = jArr.length;
        int i2 = length - 1;
        long jAbs = 32 - Math.abs(i);
        int i3 = 1;
        if (i > 0) {
            long j = i;
            for (int i4 = length - 1; i4 >= 1; i4--) {
                jArr[i4] = (jArr[i4] >>> ((int) j)) | ((jArr[i4 - 1] << ((int) jAbs)) & 4294967295L);
            }
            jArr[0] = jArr[0] >>> ((int) j);
            return;
        }
        if (i < 0) {
            int i5 = -i;
            int i6 = (int) jAbs;
            jArr[0] = (jArr[1] >>> i6) | (jArr[0] << i5);
            while (i3 < i2) {
                int i7 = i3 + 1;
                jArr[i3] = ((jArr[i3] << i5) & 4294967295L) | (jArr[i7] >>> i6);
                i3 = i7;
            }
            jArr[i2] = (jArr[i2] << i5) & 4294967295L;
        }
    }

    private void addToBuff(long[] jArr, int i, long j) {
        jArr[i] = jArr[i] + j;
        while (i >= 1) {
            long j2 = jArr[i];
            if ((HIGHER_32_BITS & j2) == 0) {
                return;
            }
            jArr[i] = j2 & 4294967295L;
            int i2 = i - 1;
            jArr[i2] = jArr[i2] + 1;
            i--;
        }
    }
}
