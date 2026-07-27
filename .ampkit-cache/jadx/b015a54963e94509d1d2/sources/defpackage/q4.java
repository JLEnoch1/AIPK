package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class q4 implements Comparable<q4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qx3 f25448a = new qx3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qx3 f25449b = new qx3();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(q4 q4Var) {
        int iCompare = Long.compare(this.f25448a.k(), q4Var.f25448a.k());
        return iCompare == 0 ? Long.compare(this.f25449b.k(), q4Var.f25449b.k()) : iCompare;
    }

    public final qx3 c() {
        return this.f25448a;
    }

    public final qx3 d() {
        return this.f25449b;
    }
}
