package freemarker.core;

import defpackage.iq3;
import defpackage.qn2;
import defpackage.wk2;
import freemarker.template.TemplateException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final a d = new a();
    public static final b e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f21032a = 12;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f21033b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f21034c = 4;

    public static class a extends c {
        private BigDecimal l(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
            return bigDecimal.divide(bigDecimal2, Math.max(this.f21032a, Math.max(bigDecimal.scale(), bigDecimal2.scale())), this.f21034c);
        }

        @Override // freemarker.core.c
        public Number c(Number number, Number number2) {
            return c.i(number).add(c.i(number2));
        }

        @Override // freemarker.core.c
        public int d(Number number, Number number2) {
            int iA = wk2.a(number);
            int iA2 = wk2.a(number2);
            if (iA != iA2) {
                if (iA < iA2) {
                    return -1;
                }
                return iA > iA2 ? 1 : 0;
            }
            if (iA == 0 && iA2 == 0) {
                return 0;
            }
            if (number.getClass() == number2.getClass()) {
                if (number instanceof BigDecimal) {
                    return ((BigDecimal) number).compareTo((BigDecimal) number2);
                }
                if (number instanceof Integer) {
                    return ((Integer) number).compareTo((Integer) number2);
                }
                if (number instanceof Long) {
                    return ((Long) number).compareTo((Long) number2);
                }
                if (number instanceof Double) {
                    return ((Double) number).compareTo((Double) number2);
                }
                if (number instanceof Float) {
                    return ((Float) number).compareTo((Float) number2);
                }
                if (number instanceof Byte) {
                    return ((Byte) number).compareTo((Byte) number2);
                }
                if (number instanceof Short) {
                    return ((Short) number).compareTo((Short) number2);
                }
            }
            boolean z = number instanceof Double;
            if (z) {
                double dDoubleValue = number.doubleValue();
                if (Double.isInfinite(dDoubleValue)) {
                    if (wk2.b(number2)) {
                        return dDoubleValue == Double.NEGATIVE_INFINITY ? -1 : 1;
                    }
                    if (number2 instanceof Float) {
                        return Double.compare(dDoubleValue, number2.doubleValue());
                    }
                }
            }
            boolean z2 = number instanceof Float;
            if (z2) {
                float fFloatValue = number.floatValue();
                if (Float.isInfinite(fFloatValue)) {
                    if (wk2.b(number2)) {
                        return fFloatValue == Float.NEGATIVE_INFINITY ? -1 : 1;
                    }
                    if (number2 instanceof Double) {
                        return Double.compare(fFloatValue, number2.doubleValue());
                    }
                }
            }
            if (number2 instanceof Double) {
                double dDoubleValue2 = number2.doubleValue();
                if (Double.isInfinite(dDoubleValue2)) {
                    if (wk2.b(number)) {
                        return dDoubleValue2 == Double.NEGATIVE_INFINITY ? 1 : -1;
                    }
                    if (z2) {
                        return Double.compare(number.doubleValue(), dDoubleValue2);
                    }
                }
            }
            if (number2 instanceof Float) {
                float fFloatValue2 = number2.floatValue();
                if (Float.isInfinite(fFloatValue2)) {
                    if (wk2.b(number)) {
                        return fFloatValue2 == Float.NEGATIVE_INFINITY ? 1 : -1;
                    }
                    if (z) {
                        return Double.compare(number.doubleValue(), fFloatValue2);
                    }
                }
            }
            return c.i(number).compareTo(c.i(number2));
        }

        @Override // freemarker.core.c
        public Number e(Number number, Number number2) {
            return l(c.i(number), c.i(number2));
        }

        @Override // freemarker.core.c
        public Number f(Number number, Number number2) {
            return Long.valueOf(number.longValue() % number2.longValue());
        }

        @Override // freemarker.core.c
        public Number g(Number number, Number number2) {
            BigDecimal bigDecimalMultiply = c.i(number).multiply(c.i(number2));
            int iScale = bigDecimalMultiply.scale();
            int i = this.f21033b;
            return iScale > i ? bigDecimalMultiply.setScale(i, this.f21034c) : bigDecimalMultiply;
        }

        @Override // freemarker.core.c
        public Number h(Number number, Number number2) {
            return c.i(number).subtract(c.i(number2));
        }

        @Override // freemarker.core.c
        public Number k(String str) {
            return c.j(str);
        }
    }

    public static class b extends c {
        private static final Map f = l();

        private static Map l() {
            HashMap map = new HashMap(17);
            map.put(Byte.class, 0);
            map.put(Short.class, 0);
            map.put(Integer.class, 0);
            map.put(Long.class, 1);
            map.put(Float.class, 2);
            map.put(Double.class, 3);
            map.put(BigInteger.class, 4);
            map.put(BigDecimal.class, 5);
            return map;
        }

        private static int m(Number number) throws TemplateException {
            try {
                return ((Integer) f.get(number.getClass())).intValue();
            } catch (NullPointerException unused) {
                if (number == null) {
                    throw new _MiscTemplateException("The Number object was null.");
                }
                throw new _MiscTemplateException("Unknown number type ", number.getClass().getName());
            }
        }

        private static int n(Number number, Number number2) throws TemplateException {
            int iM = m(number);
            int iM2 = m(number2);
            int i = iM > iM2 ? iM : iM2;
            if (i == 2) {
                if (iM >= iM2) {
                    iM = iM2;
                }
                if (iM == 1) {
                    return 3;
                }
            } else if (i == 4) {
                if (iM >= iM2) {
                    iM = iM2;
                }
                if (iM == 3 || iM == 2) {
                    return 5;
                }
            }
            return i;
        }

        private static BigInteger o(Number number) {
            return number instanceof BigInteger ? (BigInteger) number : new BigInteger(number.toString());
        }

        @Override // freemarker.core.c
        public Number c(Number number, Number number2) throws TemplateException {
            int iN = n(number, number2);
            if (iN == 0) {
                int iIntValue = number.intValue();
                int iIntValue2 = number2.intValue();
                int i = iIntValue + iIntValue2;
                return Long.valueOf(((i ^ iIntValue) >= 0 || (i ^ iIntValue2) >= 0) ? Integer.valueOf(i).intValue() : Long.valueOf(((long) iIntValue) + ((long) iIntValue2)).longValue());
            }
            if (iN == 1) {
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                long j = jLongValue + jLongValue2;
                return ((jLongValue ^ j) >= 0 || (j ^ jLongValue2) >= 0) ? Long.valueOf(j) : o(number).add(o(number2));
            }
            if (iN == 2) {
                return Float.valueOf(number.floatValue() + number2.floatValue());
            }
            if (iN == 3) {
                return Double.valueOf(number.doubleValue() + number2.doubleValue());
            }
            if (iN == 4) {
                return o(number).add(o(number2));
            }
            if (iN == 5) {
                return c.i(number).add(c.i(number2));
            }
            throw new Error();
        }

        @Override // freemarker.core.c
        public int d(Number number, Number number2) throws TemplateException {
            int iN = n(number, number2);
            if (iN == 0) {
                int iIntValue = number.intValue();
                int iIntValue2 = number2.intValue();
                if (iIntValue < iIntValue2) {
                    return -1;
                }
                return iIntValue == iIntValue2 ? 0 : 1;
            }
            if (iN == 1) {
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                if (jLongValue < jLongValue2) {
                    return -1;
                }
                return jLongValue == jLongValue2 ? 0 : 1;
            }
            if (iN == 2) {
                float fFloatValue = number.floatValue();
                float fFloatValue2 = number2.floatValue();
                if (fFloatValue < fFloatValue2) {
                    return -1;
                }
                return fFloatValue == fFloatValue2 ? 0 : 1;
            }
            if (iN != 3) {
                if (iN == 4) {
                    return o(number).compareTo(o(number2));
                }
                if (iN == 5) {
                    return c.i(number).compareTo(c.i(number2));
                }
                throw new Error();
            }
            double dDoubleValue = number.doubleValue();
            double dDoubleValue2 = number2.doubleValue();
            if (dDoubleValue < dDoubleValue2) {
                return -1;
            }
            return dDoubleValue == dDoubleValue2 ? 0 : 1;
        }

        @Override // freemarker.core.c
        public Number e(Number number, Number number2) throws TemplateException {
            int iN = n(number, number2);
            if (iN == 0) {
                int iIntValue = number.intValue();
                int iIntValue2 = number2.intValue();
                return iIntValue % iIntValue2 == 0 ? Integer.valueOf(iIntValue / iIntValue2) : Double.valueOf(((double) iIntValue) / ((double) iIntValue2));
            }
            if (iN == 1) {
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                return jLongValue % jLongValue2 == 0 ? Long.valueOf(jLongValue / jLongValue2) : Double.valueOf(jLongValue / jLongValue2);
            }
            if (iN == 2) {
                return Float.valueOf(number.floatValue() / number2.floatValue());
            }
            if (iN == 3) {
                return Double.valueOf(number.doubleValue() / number2.doubleValue());
            }
            if (iN == 4) {
                BigInteger bigIntegerO = o(number);
                BigInteger bigIntegerO2 = o(number2);
                BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerO.divideAndRemainder(bigIntegerO2);
                return bigIntegerArrDivideAndRemainder[1].equals(BigInteger.ZERO) ? bigIntegerArrDivideAndRemainder[0] : new BigDecimal(bigIntegerO).divide(new BigDecimal(bigIntegerO2), this.f21032a, this.f21034c);
            }
            if (iN != 5) {
                throw new Error();
            }
            BigDecimal bigDecimalI = c.i(number);
            BigDecimal bigDecimalI2 = c.i(number2);
            return bigDecimalI.divide(bigDecimalI2, Math.max(this.f21032a, Math.max(bigDecimalI.scale(), bigDecimalI2.scale())), this.f21034c);
        }

        @Override // freemarker.core.c
        public Number f(Number number, Number number2) throws TemplateException {
            int iN = n(number, number2);
            if (iN == 0) {
                return Integer.valueOf(number.intValue() % number2.intValue());
            }
            if (iN == 1) {
                return Long.valueOf(number.longValue() % number2.longValue());
            }
            if (iN == 2) {
                return Float.valueOf(number.floatValue() % number2.floatValue());
            }
            if (iN == 3) {
                return Double.valueOf(number.doubleValue() % number2.doubleValue());
            }
            if (iN == 4) {
                return o(number).mod(o(number2));
            }
            if (iN != 5) {
                throw new BugException();
            }
            throw new _MiscTemplateException("Can't calculate remainder on BigDecimals");
        }

        @Override // freemarker.core.c
        public Number g(Number number, Number number2) throws TemplateException {
            int iN = n(number, number2);
            if (iN == 0) {
                int iIntValue = number.intValue();
                int iIntValue2 = number2.intValue();
                int i = iIntValue * iIntValue2;
                return (iIntValue == 0 || i / iIntValue == iIntValue2) ? Integer.valueOf(i) : Long.valueOf(((long) iIntValue) * ((long) iIntValue2));
            }
            if (iN == 1) {
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                long j = jLongValue * jLongValue2;
                return (jLongValue == 0 || j / jLongValue == jLongValue2) ? Long.valueOf(j) : o(number).multiply(o(number2));
            }
            if (iN == 2) {
                return Float.valueOf(number.floatValue() * number2.floatValue());
            }
            if (iN == 3) {
                return Double.valueOf(number.doubleValue() * number2.doubleValue());
            }
            if (iN == 4) {
                return o(number).multiply(o(number2));
            }
            if (iN != 5) {
                throw new Error();
            }
            BigDecimal bigDecimalMultiply = c.i(number).multiply(c.i(number2));
            int iScale = bigDecimalMultiply.scale();
            int i2 = this.f21033b;
            return iScale > i2 ? bigDecimalMultiply.setScale(i2, this.f21034c) : bigDecimalMultiply;
        }

        @Override // freemarker.core.c
        public Number h(Number number, Number number2) throws TemplateException {
            int iN = n(number, number2);
            if (iN == 0) {
                int iIntValue = number.intValue();
                int iIntValue2 = number2.intValue();
                int i = iIntValue - iIntValue2;
                return ((i ^ iIntValue) >= 0 || ((~iIntValue2) ^ i) >= 0) ? Integer.valueOf(i) : Long.valueOf(((long) iIntValue) - ((long) iIntValue2));
            }
            if (iN == 1) {
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                long j = jLongValue - jLongValue2;
                return ((jLongValue ^ j) >= 0 || ((~jLongValue2) ^ j) >= 0) ? Long.valueOf(j) : o(number).subtract(o(number2));
            }
            if (iN == 2) {
                return Float.valueOf(number.floatValue() - number2.floatValue());
            }
            if (iN == 3) {
                return Double.valueOf(number.doubleValue() - number2.doubleValue());
            }
            if (iN == 4) {
                return o(number).subtract(o(number2));
            }
            if (iN == 5) {
                return c.i(number).subtract(c.i(number2));
            }
            throw new Error();
        }

        @Override // freemarker.core.c
        public Number k(String str) {
            Number numberJ = c.j(str);
            return numberJ instanceof BigDecimal ? qn2.a(numberJ) : numberJ;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BigDecimal i(Number number) {
        if (number instanceof BigDecimal) {
            return (BigDecimal) number;
        }
        if ((number instanceof Integer) || (number instanceof Long) || (number instanceof Byte) || (number instanceof Short)) {
            return BigDecimal.valueOf(number.longValue());
        }
        if (number instanceof BigInteger) {
            return new BigDecimal((BigInteger) number);
        }
        try {
            return new BigDecimal(number.toString());
        } catch (NumberFormatException unused) {
            if (!wk2.c(number)) {
                throw new NumberFormatException("Can't parse this as BigDecimal number: " + iq3.F(number));
            }
            throw new NumberFormatException("It's impossible to convert an infinte value (" + number.getClass().getSimpleName() + " " + number + ") to BigDecimal.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Number j(String str) {
        if (str.length() > 2) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'I' && (str.equals("INF") || str.equals("Infinity"))) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            if (cCharAt == 'N' && str.equals("NaN")) {
                return Double.valueOf(Double.NaN);
            }
            if (cCharAt == '-' && str.charAt(1) == 'I' && (str.equals("-INF") || str.equals("-Infinity"))) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
        }
        return new BigDecimal(str);
    }

    public abstract Number c(Number number, Number number2) throws TemplateException;

    public abstract int d(Number number, Number number2) throws TemplateException;

    public abstract Number e(Number number, Number number2) throws TemplateException;

    public abstract Number f(Number number, Number number2) throws TemplateException;

    public abstract Number g(Number number, Number number2) throws TemplateException;

    public abstract Number h(Number number, Number number2) throws TemplateException;

    public abstract Number k(String str);
}
