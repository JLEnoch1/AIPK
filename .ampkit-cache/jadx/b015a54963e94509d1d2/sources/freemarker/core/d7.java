package freemarker.core;

import defpackage.iq3;
import defpackage.j12;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.io.Writer;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
final class d7 extends w5 {
    private final f5 j;
    private final boolean k;
    private final int l;
    private final int m;
    private final j12 n;
    private volatile a o;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final NumberFormat f21042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Locale f21043b;

        a(NumberFormat numberFormat, Locale locale) {
            this.f21042a = numberFormat;
            this.f21043b = locale;
        }
    }

    d7(f5 f5Var, j12 j12Var) {
        this.j = f5Var;
        this.k = false;
        this.l = 0;
        this.m = 0;
        this.n = j12Var;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        String strP0 = p0(environment);
        Writer writerK2 = environment.K2();
        j12 j12Var = this.n;
        if (j12Var != null) {
            j12Var.o(strP0, writerK2);
            return null;
        }
        writerK2.write(strP0);
        return null;
    }

    @Override // freemarker.core.w7
    boolean a0() {
        return true;
    }

    @Override // freemarker.core.w7
    boolean c0() {
        return true;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#{...}";
    }

    @Override // freemarker.core.w5
    protected String q0(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder("#{");
        String strN = this.j.n();
        if (z2) {
            strN = iq3.b(strN, '\"');
        }
        sb.append(strN);
        if (this.k) {
            sb.append(" ; ");
            sb.append("m");
            sb.append(this.l);
            sb.append("M");
            sb.append(this.m);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // freemarker.core.z7
    int s() {
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // freemarker.core.w5
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public String p0(Environment environment) throws TemplateException {
        Number numberW = this.j.W(environment);
        a aVar = this.o;
        if (aVar == null || !aVar.f21043b.equals(environment.P())) {
            synchronized (this) {
                aVar = this.o;
                if (aVar == null || !aVar.f21043b.equals(environment.P())) {
                    NumberFormat numberInstance = NumberFormat.getNumberInstance(environment.P());
                    if (this.k) {
                        numberInstance.setMinimumFractionDigits(this.l);
                        numberInstance.setMaximumFractionDigits(this.m);
                    } else {
                        numberInstance.setMinimumFractionDigits(0);
                        numberInstance.setMaximumFractionDigits(50);
                    }
                    numberInstance.setGroupingUsed(false);
                    this.o = new a(numberInstance, environment.P());
                    aVar = this.o;
                }
            }
        }
        return aVar.f21042a.format(numberW);
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.E;
        }
        if (i == 1) {
            return h7.H;
        }
        if (i == 2) {
            return h7.I;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            if (this.k) {
                return Integer.valueOf(this.l);
            }
            return null;
        }
        if (i != 2) {
            throw new IndexOutOfBoundsException();
        }
        if (this.k) {
            return Integer.valueOf(this.m);
        }
        return null;
    }

    d7(f5 f5Var, int i, int i2, j12 j12Var) {
        this.j = f5Var;
        this.k = true;
        this.l = i;
        this.m = i2;
        this.n = j12Var;
    }
}
