package freemarker.core;

import androidx.core.location.LocationRequestCompat;
import defpackage.iq3;
import defpackage.lu3;
import defpackage.pt3;
import defpackage.rl3;
import defpackage.wk2;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BigDecimal f21102a = new BigDecimal("1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigDecimal f21103b = BigDecimal.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigDecimal f21104c = BigDecimal.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);
    private static final BigInteger d = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger e = BigInteger.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);

    private static abstract class b extends x {
        private b() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) throws TemplateModelException {
            try {
                int iG = wk2.g(number);
                if (iG > 0) {
                    return new SimpleScalar(q0(iG));
                }
                throw new _TemplateModelException(this.g, "The left side operand of to ?", this.h, " must be at least 1, but was ", Integer.valueOf(iG), ".");
            } catch (ArithmeticException e) {
                throw new _TemplateModelException(this.g, "The left side operand value isn't compatible with ?", this.h, ": ", e.getMessage());
            }
        }

        protected abstract String q0(int i);
    }

    static class c extends x {
        c() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) throws TemplateModelException {
            if (number instanceof Integer) {
                int iIntValue = ((Integer) number).intValue();
                return iIntValue < 0 ? new SimpleNumber(-iIntValue) : lVar;
            }
            if (number instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) number;
                return bigDecimal.signum() < 0 ? new SimpleNumber(bigDecimal.negate()) : lVar;
            }
            if (number instanceof Double) {
                double dDoubleValue = ((Double) number).doubleValue();
                return dDoubleValue < 0.0d ? new SimpleNumber(-dDoubleValue) : lVar;
            }
            if (number instanceof Float) {
                float fFloatValue = ((Float) number).floatValue();
                return fFloatValue < 0.0f ? new SimpleNumber(-fFloatValue) : lVar;
            }
            if (number instanceof Long) {
                long jLongValue = ((Long) number).longValue();
                return jLongValue < 0 ? new SimpleNumber(-jLongValue) : lVar;
            }
            if (number instanceof Short) {
                short sShortValue = ((Short) number).shortValue();
                return sShortValue < 0 ? new SimpleNumber(-sShortValue) : lVar;
            }
            if (number instanceof Byte) {
                byte bByteValue = ((Byte) number).byteValue();
                return bByteValue < 0 ? new SimpleNumber(-bByteValue) : lVar;
            }
            if (!(number instanceof BigInteger)) {
                throw new _TemplateModelException("Unsupported number class: ", number.getClass());
            }
            BigInteger bigInteger = (BigInteger) number;
            return bigInteger.signum() < 0 ? new SimpleNumber(bigInteger.negate()) : lVar;
        }
    }

    static class d extends x {
        d() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return number instanceof Byte ? lVar : new SimpleNumber(Byte.valueOf(number.byteValue()));
        }
    }

    static class e extends x {
        e() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return new SimpleNumber(new BigDecimal(number.doubleValue()).divide(k2.f21102a, 0, 2));
        }
    }

    static class f extends x {
        f() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return number instanceof Double ? lVar : new SimpleNumber(number.doubleValue());
        }
    }

    static class g extends x {
        g() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return number instanceof Float ? lVar : new SimpleNumber(number.floatValue());
        }
    }

    static class h extends x {
        h() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return new SimpleNumber(new BigDecimal(number.doubleValue()).divide(k2.f21102a, 0, 3));
        }
    }

    static class i extends x {
        i() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return number instanceof Integer ? lVar : new SimpleNumber(number.intValue());
        }
    }

    static class j extends x {
        j() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) throws TemplateModelException {
            return wk2.c(number) ? freemarker.template.j.l0 : freemarker.template.j.j0;
        }
    }

    static class k extends x {
        k() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) throws TemplateModelException {
            return wk2.e(number) ? freemarker.template.j.l0 : freemarker.template.j.j0;
        }
    }

    static class l extends freemarker.core.o {
        l() {
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            freemarker.template.l lVarK = this.g.K(environment);
            if (!(lVarK instanceof lu3) && (lVarK instanceof pt3)) {
                return new SimpleNumber(d5.o((pt3) lVarK, this.g).getTime());
            }
            Number numberC0 = this.g.c0(lVarK, environment);
            return numberC0 instanceof Long ? lVarK : new SimpleNumber(numberC0.longValue());
        }
    }

    static class m extends b {
        m() {
            super();
        }

        @Override // freemarker.core.k2.b
        protected String q0(int i) {
            return iq3.c0(i);
        }
    }

    static class n extends x {
        private final int l;

        n(int i) {
            this.l = i;
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) throws TemplateModelException {
            return new rl3(new Date(k2.c(number)), this.l);
        }
    }

    static class o extends x {
        private static final BigDecimal l = new BigDecimal("0.5");

        o() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return new SimpleNumber(new BigDecimal(number.doubleValue()).add(l).divide(k2.f21102a, 0, 3));
        }
    }

    static class p extends x {
        p() {
        }

        @Override // freemarker.core.x
        freemarker.template.l p0(Number number, freemarker.template.l lVar) {
            return number instanceof Short ? lVar : new SimpleNumber(Short.valueOf(number.shortValue()));
        }
    }

    static class q extends b {
        q() {
            super();
        }

        @Override // freemarker.core.k2.b
        protected String q0(int i) {
            return iq3.d0(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c(Number number) throws TemplateModelException {
        if (number instanceof Double) {
            double dRound = Math.round(((Double) number).doubleValue());
            if (dRound > 9.223372036854776E18d || dRound < -9.223372036854776E18d) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", Double.valueOf(dRound));
            }
            return (long) dRound;
        }
        if (number instanceof Float) {
            float fRound = Math.round(((Float) number).floatValue());
            if (fRound > 9.223372E18f || fRound < -9.223372E18f) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", Float.valueOf(fRound));
            }
            return (long) fRound;
        }
        if (number instanceof BigDecimal) {
            BigDecimal scale = ((BigDecimal) number).setScale(0, 4);
            if (scale.compareTo(f21104c) > 0 || scale.compareTo(f21103b) < 0) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", scale);
            }
            return scale.longValue();
        }
        if (number instanceof BigInteger) {
            BigInteger bigInteger = (BigInteger) number;
            if (bigInteger.compareTo(e) > 0 || bigInteger.compareTo(d) < 0) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", bigInteger);
            }
            return bigInteger.longValue();
        }
        if ((number instanceof Long) || (number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            return number.longValue();
        }
        throw new _TemplateModelException("Unsupported number type: ", number.getClass());
    }
}
