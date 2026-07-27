package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class es0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ds0> f20584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20586c;

    es0(List<ds0> list, int i, boolean z) {
        this.f20584a = new ArrayList(list);
        this.f20585b = i;
        this.f20586c = z;
    }

    List<ds0> a() {
        return this.f20584a;
    }

    int b() {
        return this.f20585b;
    }

    boolean c(List<ds0> list) {
        return this.f20584a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof es0)) {
            return false;
        }
        es0 es0Var = (es0) obj;
        return this.f20584a.equals(es0Var.a()) && this.f20586c == es0Var.f20586c;
    }

    public int hashCode() {
        return this.f20584a.hashCode() ^ Boolean.valueOf(this.f20586c).hashCode();
    }

    public String toString() {
        return "{ " + this.f20584a + " }";
    }
}
