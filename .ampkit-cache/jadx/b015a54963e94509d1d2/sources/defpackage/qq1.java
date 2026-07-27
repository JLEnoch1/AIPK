package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class qq1 extends zq1 implements Iterable<zq1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<zq1> f25671a = new ArrayList();

    @Override // defpackage.zq1
    public int a() {
        if (this.f25671a.size() == 1) {
            return this.f25671a.get(0).a();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof qq1) && ((qq1) obj).f25671a.equals(this.f25671a));
    }

    public int hashCode() {
        return this.f25671a.hashCode();
    }

    @Override // defpackage.zq1
    public long i() {
        if (this.f25671a.size() == 1) {
            return this.f25671a.get(0).i();
        }
        throw new IllegalStateException();
    }

    @Override // java.lang.Iterable
    public Iterator<zq1> iterator() {
        return this.f25671a.iterator();
    }

    @Override // defpackage.zq1
    public String j() {
        if (this.f25671a.size() == 1) {
            return this.f25671a.get(0).j();
        }
        throw new IllegalStateException();
    }

    public void o(zq1 zq1Var) {
        if (zq1Var == null) {
            zq1Var = ar1.f1900a;
        }
        this.f25671a.add(zq1Var);
    }

    public void p(String str) {
        this.f25671a.add(str == null ? ar1.f1900a : new lr1(str));
    }
}
