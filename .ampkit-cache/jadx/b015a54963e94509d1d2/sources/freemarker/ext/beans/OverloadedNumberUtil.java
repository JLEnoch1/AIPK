package freemarker.ext.beans;

import androidx.media2.session.SessionCommand;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.wk2;
import freemarker.template.utility.ClassUtil;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
class OverloadedNumberUtil {

    static final class BigIntegerOrByte extends BigIntegerOrPrimitive {
        BigIntegerOrByte(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    static final class BigIntegerOrDouble extends BigIntegerOrFPPrimitive {
        BigIntegerOrDouble(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    static abstract class BigIntegerOrFPPrimitive extends BigIntegerOrPrimitive {
        BigIntegerOrFPPrimitive(BigInteger bigInteger) {
            super(bigInteger);
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public double doubleValue() {
            return this.n.longValue();
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public float floatValue() {
            return this.n.longValue();
        }
    }

    static final class BigIntegerOrFloat extends BigIntegerOrFPPrimitive {
        BigIntegerOrFloat(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    static final class BigIntegerOrInteger extends BigIntegerOrPrimitive {
        BigIntegerOrInteger(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    static final class BigIntegerOrLong extends BigIntegerOrPrimitive {
        BigIntegerOrLong(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    static abstract class BigIntegerOrPrimitive extends NumberWithFallbackType {
        protected final BigInteger n;

        BigIntegerOrPrimitive(BigInteger bigInteger) {
            this.n = bigInteger;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }
    }

    static final class BigIntegerOrShort extends BigIntegerOrPrimitive {
        BigIntegerOrShort(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    static final class DoubleOrByte extends DoubleOrWholeNumber {
        private final byte w;

        DoubleOrByte(Double d, byte b2) {
            super(d);
            this.w = b2;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public byte byteValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.w;
        }
    }

    static final class DoubleOrFloat extends NumberWithFallbackType {
        private final Double n;

        DoubleOrFloat(Double d) {
            this.n = d;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public double doubleValue() {
            return this.n.doubleValue();
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public float floatValue() {
            return this.n.floatValue();
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }
    }

    static final class DoubleOrInteger extends DoubleOrWholeNumber {
        private final int w;

        DoubleOrInteger(Double d, int i) {
            super(d);
            this.w = i;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }
    }

    static final class DoubleOrIntegerOrFloat extends DoubleOrWholeNumber {
        private final int w;

        DoubleOrIntegerOrFloat(Double d, int i) {
            super(d);
            this.w = i;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }
    }

    static final class DoubleOrLong extends DoubleOrWholeNumber {
        private final long w;

        DoubleOrLong(Double d, long j) {
            super(d);
            this.w = j;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }
    }

    static final class DoubleOrShort extends DoubleOrWholeNumber {
        private final short w;

        DoubleOrShort(Double d, short s) {
            super(d);
            this.w = s;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.w;
        }
    }

    static abstract class DoubleOrWholeNumber extends NumberWithFallbackType {
        private final Double n;

        protected DoubleOrWholeNumber(Double d) {
            this.n = d;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public double doubleValue() {
            return this.n.doubleValue();
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }
    }

    static final class FloatOrByte extends FloatOrWholeNumber {
        private final byte w;

        FloatOrByte(Float f, byte b2) {
            super(f);
            this.w = b2;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public byte byteValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.w;
        }
    }

    static final class FloatOrInteger extends FloatOrWholeNumber {
        private final int w;

        FloatOrInteger(Float f, int i) {
            super(f);
            this.w = i;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }
    }

    static final class FloatOrShort extends FloatOrWholeNumber {
        private final short w;

        FloatOrShort(Float f, short s) {
            super(f);
            this.w = s;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.w;
        }
    }

    static abstract class FloatOrWholeNumber extends NumberWithFallbackType {
        private final Float n;

        FloatOrWholeNumber(Float f) {
            this.n = f;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public float floatValue() {
            return this.n.floatValue();
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }
    }

    static final class IntegerBigDecimal extends NumberWithFallbackType {
        private final BigDecimal n;

        IntegerBigDecimal(BigDecimal bigDecimal) {
            this.n = bigDecimal;
        }

        public BigInteger bigIntegerValue() {
            return this.n.toBigInteger();
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }
    }

    static class IntegerOrByte extends IntegerOrSmallerInteger {
        private final byte w;

        IntegerOrByte(Integer num, byte b2) {
            super(num);
            this.w = b2;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public byte byteValue() {
            return this.w;
        }
    }

    static class IntegerOrShort extends IntegerOrSmallerInteger {
        private final short w;

        IntegerOrShort(Integer num, short s) {
            super(num);
            this.w = s;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.w;
        }
    }

    static abstract class IntegerOrSmallerInteger extends NumberWithFallbackType {
        private final Integer n;

        protected IntegerOrSmallerInteger(Integer num) {
            this.n = num;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.n.intValue();
        }
    }

    static class LongOrByte extends LongOrSmallerInteger {
        private final byte w;

        LongOrByte(Long l, byte b2) {
            super(l);
            this.w = b2;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public byte byteValue() {
            return this.w;
        }
    }

    static class LongOrInteger extends LongOrSmallerInteger {
        private final int w;

        LongOrInteger(Long l, int i) {
            super(l);
            this.w = i;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public int intValue() {
            return this.w;
        }
    }

    static class LongOrShort extends LongOrSmallerInteger {
        private final short w;

        LongOrShort(Long l, short s) {
            super(l);
            this.w = s;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.w;
        }
    }

    static abstract class LongOrSmallerInteger extends NumberWithFallbackType {
        private final Long n;

        protected LongOrSmallerInteger(Long l) {
            this.n = l;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public long longValue() {
            return this.n.longValue();
        }
    }

    static abstract class NumberWithFallbackType extends Number implements Comparable {
        NumberWithFallbackType() {
        }

        @Override // java.lang.Number
        public byte byteValue() {
            return getSourceNumber().byteValue();
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            Object sourceNumber = getSourceNumber();
            if (sourceNumber instanceof Comparable) {
                return ((Comparable) sourceNumber).compareTo(obj);
            }
            throw new ClassCastException(sourceNumber.getClass().getName() + " is not Comparable.");
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return getSourceNumber().doubleValue();
        }

        public boolean equals(Object obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return getSourceNumber().equals(((NumberWithFallbackType) obj).getSourceNumber());
        }

        @Override // java.lang.Number
        public float floatValue() {
            return getSourceNumber().floatValue();
        }

        protected abstract Number getSourceNumber();

        public int hashCode() {
            return getSourceNumber().hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            return getSourceNumber().intValue();
        }

        @Override // java.lang.Number
        public long longValue() {
            return getSourceNumber().longValue();
        }

        @Override // java.lang.Number
        public short shortValue() {
            return getSourceNumber().shortValue();
        }

        public String toString() {
            return getSourceNumber().toString();
        }
    }

    static class ShortOrByte extends NumberWithFallbackType {
        private final Short n;
        private final byte w;

        protected ShortOrByte(Short sh, byte b2) {
            this.n = sh;
            this.w = b2;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public byte byteValue() {
            return this.w;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType
        protected Number getSourceNumber() {
            return this.n;
        }

        @Override // freemarker.ext.beans.OverloadedNumberUtil.NumberWithFallbackType, java.lang.Number
        public short shortValue() {
            return this.n.shortValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Number a(Number number, int i) {
        Class<?> cls = number.getClass();
        if (cls == BigDecimal.class) {
            BigDecimal bigDecimal = (BigDecimal) number;
            return ((i & MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_TCP_FAST_OPEN) == 0 || (i & MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_REF_LEVEL) == 0 || !wk2.d(bigDecimal)) ? bigDecimal : new IntegerBigDecimal(bigDecimal);
        }
        if (cls == Integer.class) {
            int iIntValue = number.intValue();
            return ((i & 4) == 0 || iIntValue > 127 || iIntValue < -128) ? ((i & 8) == 0 || iIntValue > 32767 || iIntValue < -32768) ? number : new IntegerOrShort((Integer) number, (short) iIntValue) : new IntegerOrByte((Integer) number, (byte) iIntValue);
        }
        if (cls == Long.class) {
            long jLongValue = number.longValue();
            return ((i & 4) == 0 || jLongValue > 127 || jLongValue < -128) ? ((i & 8) == 0 || jLongValue > 32767 || jLongValue < -32768) ? ((i & 16) == 0 || jLongValue > 2147483647L || jLongValue < -2147483648L) ? number : new LongOrInteger((Long) number, (int) jLongValue) : new LongOrShort((Long) number, (short) jLongValue) : new LongOrByte((Long) number, (byte) jLongValue);
        }
        boolean z = true;
        if (cls == Double.class) {
            double dDoubleValue = number.doubleValue();
            if ((i & MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_TCP_FAST_OPEN) != 0 && dDoubleValue <= 9.007199254740992E15d && dDoubleValue >= -9.007199254740992E15d) {
                long jLongValue2 = number.longValue();
                double d = dDoubleValue - jLongValue2;
                if (d != 0.0d) {
                    if (d > 0.0d) {
                        if (d >= 1.0E-6d) {
                            if (d > 0.999999d) {
                                jLongValue2++;
                            }
                        }
                        z = false;
                    } else {
                        if (d <= -1.0E-6d) {
                            if (d < -0.999999d) {
                                jLongValue2--;
                            }
                        }
                        z = false;
                    }
                    if ((i & 4) == 0 && jLongValue2 <= 127 && jLongValue2 >= -128) {
                        return new DoubleOrByte((Double) number, (byte) jLongValue2);
                    }
                    if ((i & 8) == 0 && jLongValue2 <= 32767 && jLongValue2 >= -32768) {
                        return new DoubleOrShort((Double) number, (short) jLongValue2);
                    }
                    if ((i & 16) == 0 && jLongValue2 <= 2147483647L && jLongValue2 >= -2147483648L) {
                        int i2 = (int) jLongValue2;
                        return ((i & 64) == 0 || i2 < -16777216 || i2 > 16777216) ? new DoubleOrInteger((Double) number, i2) : new DoubleOrIntegerOrFloat((Double) number, i2);
                    }
                    if ((i & 32) != 0) {
                        if (z) {
                            return new DoubleOrLong((Double) number, jLongValue2);
                        }
                        if (jLongValue2 >= -2147483648L && jLongValue2 <= 2147483647L) {
                            return new DoubleOrLong((Double) number, jLongValue2);
                        }
                    }
                } else {
                    if ((i & 4) == 0) {
                    }
                    if ((i & 8) == 0) {
                    }
                    if ((i & 16) == 0) {
                    }
                    if ((i & 32) != 0) {
                    }
                }
            }
            return ((i & 64) == 0 || dDoubleValue < -3.4028234663852886E38d || dDoubleValue > 3.4028234663852886E38d) ? number : new DoubleOrFloat((Double) number);
        }
        if (cls != Float.class) {
            if (cls == Byte.class) {
                return number;
            }
            if (cls == Short.class) {
                short sShortValue = number.shortValue();
                return ((i & 4) == 0 || sShortValue > 127 || sShortValue < -128) ? number : new ShortOrByte((Short) number, (byte) sShortValue);
            }
            if (cls == BigInteger.class && (i & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF) != 0) {
                BigInteger bigInteger = (BigInteger) number;
                int iBitLength = bigInteger.bitLength();
                if ((i & 4) != 0 && iBitLength <= 7) {
                    return new BigIntegerOrByte(bigInteger);
                }
                if ((i & 8) != 0 && iBitLength <= 15) {
                    return new BigIntegerOrShort(bigInteger);
                }
                if ((i & 16) != 0 && iBitLength <= 31) {
                    return new BigIntegerOrInteger(bigInteger);
                }
                if ((i & 32) != 0 && iBitLength <= 63) {
                    return new BigIntegerOrLong(bigInteger);
                }
                if ((i & 64) != 0 && (iBitLength <= 24 || (iBitLength == 25 && bigInteger.getLowestSetBit() >= 24))) {
                    return new BigIntegerOrFloat(bigInteger);
                }
                if ((i & 128) != 0 && (iBitLength <= 53 || (iBitLength == 54 && bigInteger.getLowestSetBit() >= 53))) {
                    return new BigIntegerOrDouble(bigInteger);
                }
            }
            return number;
        }
        float fFloatValue = number.floatValue();
        if ((i & MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_TCP_FAST_OPEN) != 0 && fFloatValue <= 1.6777216E7f && fFloatValue >= -1.6777216E7f) {
            int iIntValue2 = number.intValue();
            double d2 = fFloatValue - iIntValue2;
            if (d2 == 0.0d) {
                if ((i & 4) == 0) {
                }
                if ((i & 8) == 0) {
                }
                if ((i & 16) == 0) {
                }
            } else if (iIntValue2 >= -128 && iIntValue2 <= 127) {
                if (d2 > 0.0d) {
                    if (d2 >= 1.0E-5d) {
                        if (d2 > 0.99999d) {
                            iIntValue2++;
                        }
                    }
                    z = false;
                } else {
                    if (d2 <= -1.0E-5d) {
                        if (d2 < -0.99999d) {
                            iIntValue2--;
                        }
                    }
                    z = false;
                }
                if ((i & 4) == 0 && iIntValue2 <= 127 && iIntValue2 >= -128) {
                    return new FloatOrByte((Float) number, (byte) iIntValue2);
                }
                if ((i & 8) == 0 && iIntValue2 <= 32767 && iIntValue2 >= -32768) {
                    return new FloatOrShort((Float) number, (short) iIntValue2);
                }
                if ((i & 16) == 0) {
                    return new FloatOrInteger((Float) number, iIntValue2);
                }
                if ((i & 32) != 0) {
                    return z ? new FloatOrInteger((Float) number, iIntValue2) : new FloatOrByte((Float) number, (byte) iIntValue2);
                }
            }
        }
        return number;
    }

    static int b(Class cls, Class cls2) {
        Class clsN = ClassUtil.n(cls);
        Class clsN2 = ClassUtil.n(cls2);
        if (clsN == clsN2) {
            return 0;
        }
        if (clsN == Integer.class) {
            if (clsN2 == Long.class) {
                return 1;
            }
            if (clsN2 == Double.class) {
                return 4;
            }
            if (clsN2 == Float.class) {
                return 3;
            }
            if (clsN2 == Byte.class) {
                return -2;
            }
            if (clsN2 == Short.class) {
                return -1;
            }
            if (clsN2 == BigDecimal.class) {
                return 5;
            }
            return clsN2 == BigInteger.class ? 2 : 0;
        }
        if (clsN == Long.class) {
            if (clsN2 == Integer.class) {
                return -1;
            }
            if (clsN2 == Double.class) {
                return 3;
            }
            if (clsN2 == Float.class) {
                return 2;
            }
            if (clsN2 == Byte.class) {
                return -3;
            }
            if (clsN2 == Short.class) {
                return -2;
            }
            if (clsN2 == BigDecimal.class) {
                return 4;
            }
            return clsN2 == BigInteger.class ? 1 : 0;
        }
        if (clsN == Double.class) {
            if (clsN2 == Integer.class) {
                return -4;
            }
            if (clsN2 == Long.class) {
                return -3;
            }
            if (clsN2 == Float.class) {
                return -1;
            }
            if (clsN2 == Byte.class) {
                return -6;
            }
            if (clsN2 == Short.class) {
                return -5;
            }
            if (clsN2 == BigDecimal.class) {
                return 1;
            }
            return clsN2 == BigInteger.class ? -2 : 0;
        }
        if (clsN == Float.class) {
            if (clsN2 == Integer.class) {
                return -3;
            }
            if (clsN2 == Long.class) {
                return -2;
            }
            if (clsN2 == Double.class) {
                return 1;
            }
            if (clsN2 == Byte.class) {
                return -5;
            }
            if (clsN2 == Short.class) {
                return -4;
            }
            if (clsN2 == BigDecimal.class) {
                return 2;
            }
            return clsN2 == BigInteger.class ? -1 : 0;
        }
        if (clsN == Byte.class) {
            if (clsN2 == Integer.class) {
                return 2;
            }
            if (clsN2 == Long.class) {
                return 3;
            }
            if (clsN2 == Double.class) {
                return 6;
            }
            if (clsN2 == Float.class) {
                return 5;
            }
            if (clsN2 == Short.class) {
                return 1;
            }
            if (clsN2 == BigDecimal.class) {
                return 7;
            }
            return clsN2 == BigInteger.class ? 4 : 0;
        }
        if (clsN == Short.class) {
            if (clsN2 == Integer.class) {
                return 1;
            }
            if (clsN2 == Long.class) {
                return 2;
            }
            if (clsN2 == Double.class) {
                return 5;
            }
            if (clsN2 == Float.class) {
                return 4;
            }
            if (clsN2 == Byte.class) {
                return -1;
            }
            if (clsN2 == BigDecimal.class) {
                return 6;
            }
            return clsN2 == BigInteger.class ? 3 : 0;
        }
        if (clsN == BigDecimal.class) {
            if (clsN2 == Integer.class) {
                return -5;
            }
            if (clsN2 == Long.class) {
                return -4;
            }
            if (clsN2 == Double.class) {
                return -1;
            }
            if (clsN2 == Float.class) {
                return -2;
            }
            if (clsN2 == Byte.class) {
                return -7;
            }
            if (clsN2 == Short.class) {
                return -6;
            }
            return clsN2 == BigInteger.class ? -3 : 0;
        }
        if (clsN != BigInteger.class) {
            return 0;
        }
        if (clsN2 == Integer.class) {
            return -2;
        }
        if (clsN2 == Long.class) {
            return -1;
        }
        if (clsN2 == Double.class) {
            return 2;
        }
        if (clsN2 == Float.class) {
            return 1;
        }
        if (clsN2 == Byte.class) {
            return -4;
        }
        if (clsN2 == Short.class) {
            return -3;
        }
        return clsN2 == BigDecimal.class ? 3 : 0;
    }

    static int c(Class cls, Class cls2) {
        if (cls2 == cls) {
            return 0;
        }
        if (cls2 == Integer.class) {
            if (cls == IntegerBigDecimal.class) {
                return 31003;
            }
            if (cls == BigDecimal.class) {
                return 41003;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 10003;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == LongOrInteger.class) {
                return 21003;
            }
            if (cls == DoubleOrFloat.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class) {
                return 22003;
            }
            if (cls == DoubleOrLong.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IntegerOrByte.class) {
                return 0;
            }
            if (cls == DoubleOrByte.class) {
                return 22003;
            }
            if (cls == LongOrByte.class) {
                return 21003;
            }
            if (cls == Short.class) {
                return 10003;
            }
            if (cls == LongOrShort.class) {
                return 21003;
            }
            if (cls == ShortOrByte.class) {
                return 10003;
            }
            if (cls == FloatOrInteger.class || cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return 21003;
            }
            if (cls == BigIntegerOrInteger.class) {
                return 16003;
            }
            if (cls == BigIntegerOrLong.class || cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == BigIntegerOrByte.class) {
                return 16003;
            }
            if (cls == IntegerOrShort.class) {
                return 0;
            }
            if (cls == DoubleOrShort.class) {
                return 22003;
            }
            return cls == BigIntegerOrShort.class ? 16003 : Integer.MAX_VALUE;
        }
        if (cls2 == Long.class) {
            if (cls == Integer.class) {
                return 10004;
            }
            if (cls == IntegerBigDecimal.class) {
                return 31004;
            }
            if (cls == BigDecimal.class) {
                return 41004;
            }
            if (cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 10004;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == LongOrInteger.class) {
                return 0;
            }
            if (cls == DoubleOrFloat.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class || cls == DoubleOrLong.class) {
                return 21004;
            }
            if (cls == IntegerOrByte.class) {
                return 10004;
            }
            if (cls == DoubleOrByte.class) {
                return 21004;
            }
            if (cls == LongOrByte.class) {
                return 0;
            }
            if (cls == Short.class) {
                return 10004;
            }
            if (cls == LongOrShort.class) {
                return 0;
            }
            if (cls == ShortOrByte.class) {
                return 10004;
            }
            if (cls == FloatOrInteger.class || cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return 21004;
            }
            if (cls == BigIntegerOrInteger.class || cls == BigIntegerOrLong.class) {
                return 15004;
            }
            if (cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == BigIntegerOrByte.class) {
                return 15004;
            }
            if (cls == IntegerOrShort.class) {
                return 10004;
            }
            if (cls == DoubleOrShort.class) {
                return 21004;
            }
            return cls == BigIntegerOrShort.class ? 15004 : Integer.MAX_VALUE;
        }
        if (cls2 == Double.class) {
            if (cls == Integer.class) {
                return 20007;
            }
            if (cls == IntegerBigDecimal.class || cls == BigDecimal.class) {
                return 32007;
            }
            if (cls == Long.class) {
                return 30007;
            }
            if (cls == Float.class) {
                return SessionCommand.COMMAND_CODE_PLAYER_SKIP_TO_PLAYLIST_ITEM;
            }
            if (cls == Byte.class) {
                return 20007;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == LongOrInteger.class) {
                return 21007;
            }
            if (cls == DoubleOrFloat.class || cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class || cls == DoubleOrLong.class) {
                return 0;
            }
            if (cls == IntegerOrByte.class) {
                return 20007;
            }
            if (cls == DoubleOrByte.class) {
                return 0;
            }
            if (cls == LongOrByte.class) {
                return 21007;
            }
            if (cls == Short.class) {
                return 20007;
            }
            if (cls == LongOrShort.class) {
                return 21007;
            }
            if (cls == ShortOrByte.class) {
                return 20007;
            }
            if (cls == FloatOrInteger.class || cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return SessionCommand.COMMAND_CODE_PLAYER_SKIP_TO_PLAYLIST_ITEM;
            }
            if (cls == BigIntegerOrInteger.class) {
                return 20007;
            }
            if (cls == BigIntegerOrLong.class) {
                return 30007;
            }
            if (cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class || cls == BigIntegerOrByte.class || cls == IntegerOrShort.class) {
                return 20007;
            }
            if (cls == DoubleOrShort.class) {
                return 0;
            }
            return cls == BigIntegerOrShort.class ? 20007 : Integer.MAX_VALUE;
        }
        if (cls2 == Float.class) {
            if (cls == Integer.class) {
                return 30006;
            }
            if (cls == IntegerBigDecimal.class || cls == BigDecimal.class) {
                return 33006;
            }
            if (cls == Long.class) {
                return 40006;
            }
            if (cls == Double.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 20006;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == LongOrInteger.class || cls == DoubleOrFloat.class) {
                return 30006;
            }
            if (cls == DoubleOrIntegerOrFloat.class) {
                return 23006;
            }
            if (cls == DoubleOrInteger.class) {
                return 30006;
            }
            if (cls == DoubleOrLong.class) {
                return 40006;
            }
            if (cls == IntegerOrByte.class) {
                return 24006;
            }
            if (cls == DoubleOrByte.class) {
                return 23006;
            }
            if (cls == LongOrByte.class) {
                return 24006;
            }
            if (cls == Short.class) {
                return 20006;
            }
            if (cls == LongOrShort.class) {
                return 24006;
            }
            if (cls == ShortOrByte.class) {
                return 20006;
            }
            if (cls == FloatOrInteger.class || cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return 0;
            }
            if (cls == BigIntegerOrInteger.class) {
                return 30006;
            }
            if (cls == BigIntegerOrLong.class || cls == BigIntegerOrDouble.class) {
                return 40006;
            }
            if (cls == BigIntegerOrFloat.class || cls == BigIntegerOrByte.class || cls == IntegerOrShort.class) {
                return 24006;
            }
            if (cls == DoubleOrShort.class) {
                return 23006;
            }
            return cls == BigIntegerOrShort.class ? 24006 : Integer.MAX_VALUE;
        }
        if (cls2 == Byte.class) {
            if (cls == Integer.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IntegerBigDecimal.class) {
                return 35001;
            }
            if (cls == BigDecimal.class) {
                return 45001;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class || cls == BigInteger.class || cls == LongOrInteger.class || cls == DoubleOrFloat.class || cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class || cls == DoubleOrLong.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IntegerOrByte.class) {
                return 22001;
            }
            if (cls == DoubleOrByte.class) {
                return 25001;
            }
            if (cls == LongOrByte.class) {
                return 23001;
            }
            if (cls == Short.class || cls == LongOrShort.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == ShortOrByte.class) {
                return 21001;
            }
            if (cls == FloatOrInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == FloatOrByte.class) {
                return 23001;
            }
            return (cls == FloatOrShort.class || cls == BigIntegerOrInteger.class || cls == BigIntegerOrLong.class || cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class || cls != BigIntegerOrByte.class) ? Integer.MAX_VALUE : 18001;
        }
        if (cls2 == Short.class) {
            if (cls == Integer.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IntegerBigDecimal.class) {
                return 34002;
            }
            if (cls == BigDecimal.class) {
                return 44002;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 10002;
            }
            if (cls == BigInteger.class || cls == LongOrInteger.class || cls == DoubleOrFloat.class || cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class || cls == DoubleOrLong.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IntegerOrByte.class) {
                return 21002;
            }
            if (cls == DoubleOrByte.class) {
                return 24002;
            }
            if (cls == LongOrByte.class || cls == LongOrShort.class) {
                return 22002;
            }
            if (cls == ShortOrByte.class) {
                return 0;
            }
            if (cls == FloatOrInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return 22002;
            }
            if (cls == BigIntegerOrInteger.class || cls == BigIntegerOrLong.class || cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == BigIntegerOrByte.class) {
                return 17002;
            }
            if (cls == IntegerOrShort.class) {
                return 21002;
            }
            if (cls == DoubleOrShort.class) {
                return 24002;
            }
            return cls == BigIntegerOrShort.class ? 17002 : Integer.MAX_VALUE;
        }
        if (cls2 == BigDecimal.class) {
            if (cls == Integer.class) {
                return 20008;
            }
            if (cls == IntegerBigDecimal.class) {
                return 0;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class) {
                return 20008;
            }
            if (cls == BigInteger.class) {
                return SessionCommand.COMMAND_CODE_PLAYER_SKIP_TO_PREVIOUS_PLAYLIST_ITEM;
            }
            if (cls == LongOrInteger.class || cls == DoubleOrFloat.class || cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class || cls == DoubleOrLong.class || cls == IntegerOrByte.class || cls == DoubleOrByte.class || cls == LongOrByte.class || cls == Short.class || cls == LongOrShort.class || cls == ShortOrByte.class || cls == FloatOrInteger.class || cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return 20008;
            }
            if (cls == BigIntegerOrInteger.class || cls == BigIntegerOrLong.class || cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class || cls == BigIntegerOrByte.class) {
                return SessionCommand.COMMAND_CODE_PLAYER_SKIP_TO_PREVIOUS_PLAYLIST_ITEM;
            }
            if (cls == IntegerOrShort.class || cls == DoubleOrShort.class) {
                return 20008;
            }
            if (cls == BigIntegerOrShort.class) {
                return SessionCommand.COMMAND_CODE_PLAYER_SKIP_TO_PREVIOUS_PLAYLIST_ITEM;
            }
            return Integer.MAX_VALUE;
        }
        if (cls2 == BigInteger.class) {
            if (cls == Integer.class || cls == IntegerBigDecimal.class) {
                return 10005;
            }
            if (cls == BigDecimal.class) {
                return 40005;
            }
            if (cls == Long.class) {
                return 10005;
            }
            if (cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class || cls == LongOrInteger.class) {
                return 10005;
            }
            if (cls == DoubleOrFloat.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == DoubleOrIntegerOrFloat.class || cls == DoubleOrInteger.class || cls == DoubleOrLong.class) {
                return 21005;
            }
            if (cls == IntegerOrByte.class) {
                return 10005;
            }
            if (cls == DoubleOrByte.class) {
                return 21005;
            }
            if (cls == LongOrByte.class || cls == Short.class || cls == LongOrShort.class || cls == ShortOrByte.class) {
                return 10005;
            }
            if (cls == FloatOrInteger.class || cls == FloatOrByte.class || cls == FloatOrShort.class) {
                return 25005;
            }
            if (cls == BigIntegerOrInteger.class || cls == BigIntegerOrLong.class || cls == BigIntegerOrDouble.class || cls == BigIntegerOrFloat.class || cls == BigIntegerOrByte.class) {
                return 0;
            }
            if (cls == IntegerOrShort.class) {
                return 10005;
            }
            if (cls == DoubleOrShort.class) {
                return 21005;
            }
            if (cls == BigIntegerOrShort.class) {
                return 0;
            }
        }
        return Integer.MAX_VALUE;
    }
}
