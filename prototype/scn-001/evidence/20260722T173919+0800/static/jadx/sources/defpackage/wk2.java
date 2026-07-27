package defpackage;

import freemarker.template.utility.ClassUtil;
import freemarker.template.utility.UnsupportedNumberClassException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class wk2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BigDecimal f27448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigDecimal f27449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f27450c;
    private static final BigInteger d;

    static {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(-2147483648L);
        f27448a = bigDecimalValueOf;
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(2147483647L);
        f27449b = bigDecimalValueOf2;
        f27450c = bigDecimalValueOf.toBigInteger();
        d = bigDecimalValueOf2.toBigInteger();
    }

    public static int a(Number number) throws ArithmeticException {
        if (number instanceof Integer) {
            int iIntValue = ((Integer) number).intValue();
            if (iIntValue > 0) {
                return 1;
            }
            return iIntValue == 0 ? 0 : -1;
        }
        if (number instanceof BigDecimal) {
            return ((BigDecimal) number).signum();
        }
        if (number instanceof Double) {
            double dDoubleValue = ((Double) number).doubleValue();
            if (dDoubleValue > 0.0d) {
                return 1;
            }
            if (dDoubleValue == 0.0d) {
                return 0;
            }
            if (dDoubleValue < 0.0d) {
                return -1;
            }
            throw new ArithmeticException("The signum of " + dDoubleValue + " is not defined.");
        }
        if (number instanceof Float) {
            float fFloatValue = ((Float) number).floatValue();
            if (fFloatValue > 0.0f) {
                return 1;
            }
            if (fFloatValue == 0.0f) {
                return 0;
            }
            if (fFloatValue < 0.0f) {
                return -1;
            }
            throw new ArithmeticException("The signum of " + fFloatValue + " is not defined.");
        }
        if (number instanceof Long) {
            long jLongValue = ((Long) number).longValue();
            if (jLongValue > 0) {
                return 1;
            }
            return jLongValue == 0 ? 0 : -1;
        }
        if (number instanceof Short) {
            short sShortValue = ((Short) number).shortValue();
            if (sShortValue > 0) {
                return 1;
            }
            return sShortValue == 0 ? 0 : -1;
        }
        if (!(number instanceof Byte)) {
            if (number instanceof BigInteger) {
                return ((BigInteger) number).signum();
            }
            throw new UnsupportedNumberClassException(number.getClass());
        }
        byte bByteValue = ((Byte) number).byteValue();
        if (bByteValue > 0) {
            return 1;
        }
        return bByteValue == 0 ? 0 : -1;
    }

    public static boolean b(Number number) {
        return (number instanceof Integer) || (number instanceof BigDecimal) || (number instanceof Long) || (number instanceof Short) || (number instanceof Byte) || (number instanceof BigInteger);
    }

    public static boolean c(Number number) {
        if (number instanceof Double) {
            return ((Double) number).isInfinite();
        }
        if (number instanceof Float) {
            return ((Float) number).isInfinite();
        }
        if (b(number)) {
            return false;
        }
        throw new UnsupportedNumberClassException(number.getClass());
    }

    public static boolean d(BigDecimal bigDecimal) {
        return bigDecimal.scale() <= 0 || bigDecimal.setScale(0, 1).compareTo(bigDecimal) == 0;
    }

    public static boolean e(Number number) {
        if (number instanceof Double) {
            return ((Double) number).isNaN();
        }
        if (number instanceof Float) {
            return ((Float) number).isNaN();
        }
        if (b(number)) {
            return false;
        }
        throw new UnsupportedNumberClassException(number.getClass());
    }

    private static ArithmeticException f(Number number, Class cls) {
        return new ArithmeticException("Can't convert " + number + " to type " + ClassUtil.g(cls) + " without loss.");
    }

    public static int g(Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return number.intValue();
        }
        if (number instanceof Long) {
            long jLongValue = number.longValue();
            int i = (int) jLongValue;
            if (jLongValue == i) {
                return i;
            }
            throw f(number, Integer.class);
        }
        if ((number instanceof Double) || (number instanceof Float)) {
            double dDoubleValue = number.doubleValue();
            if (dDoubleValue % 1.0d != 0.0d || dDoubleValue < -2.147483648E9d || dDoubleValue > 2.147483647E9d) {
                throw f(number, Integer.class);
            }
            return (int) dDoubleValue;
        }
        if (number instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) number;
            if (!d(bigDecimal) || bigDecimal.compareTo(f27449b) > 0 || bigDecimal.compareTo(f27448a) < 0) {
                throw f(number, Integer.class);
            }
            return bigDecimal.intValue();
        }
        if (!(number instanceof BigInteger)) {
            throw new UnsupportedNumberClassException(number.getClass());
        }
        BigInteger bigInteger = (BigInteger) number;
        if (bigInteger.compareTo(d) > 0 || bigInteger.compareTo(f27450c) < 0) {
            throw f(number, Integer.class);
        }
        return bigInteger.intValue();
    }
}
