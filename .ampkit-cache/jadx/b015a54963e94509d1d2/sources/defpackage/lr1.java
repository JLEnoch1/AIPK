package defpackage;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class lr1 extends zq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23999a;

    public lr1(Boolean bool) {
        this.f23999a = a.b(bool);
    }

    private static boolean u(lr1 lr1Var) {
        Object obj = lr1Var.f23999a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // defpackage.zq1
    public int a() {
        return v() ? s().intValue() : Integer.parseInt(j());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lr1.class != obj.getClass()) {
            return false;
        }
        lr1 lr1Var = (lr1) obj;
        if (this.f23999a == null) {
            return lr1Var.f23999a == null;
        }
        if (u(this) && u(lr1Var)) {
            return s().longValue() == lr1Var.s().longValue();
        }
        Object obj2 = this.f23999a;
        if (!(obj2 instanceof Number) || !(lr1Var.f23999a instanceof Number)) {
            return obj2.equals(lr1Var.f23999a);
        }
        double dDoubleValue = s().doubleValue();
        double dDoubleValue2 = lr1Var.s().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f23999a == null) {
            return 31;
        }
        if (u(this)) {
            jDoubleToLongBits = s().longValue();
        } else {
            Object obj = this.f23999a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(s().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // defpackage.zq1
    public long i() {
        return v() ? s().longValue() : Long.parseLong(j());
    }

    @Override // defpackage.zq1
    public String j() {
        return v() ? s().toString() : t() ? ((Boolean) this.f23999a).toString() : (String) this.f23999a;
    }

    public boolean o() {
        return t() ? ((Boolean) this.f23999a).booleanValue() : Boolean.parseBoolean(j());
    }

    public double p() {
        return v() ? s().doubleValue() : Double.parseDouble(j());
    }

    public Number s() {
        Object obj = this.f23999a;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    public boolean t() {
        return this.f23999a instanceof Boolean;
    }

    public boolean v() {
        return this.f23999a instanceof Number;
    }

    public boolean x() {
        return this.f23999a instanceof String;
    }

    public lr1(Number number) {
        this.f23999a = a.b(number);
    }

    public lr1(String str) {
        this.f23999a = a.b(str);
    }
}
