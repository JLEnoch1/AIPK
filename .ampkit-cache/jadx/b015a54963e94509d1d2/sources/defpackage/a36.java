package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class a36 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h36 f1167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f1168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private sn6 f1169c;

    public final a36 a(Integer num) {
        this.f1168b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final a36 b(sn6 sn6Var) {
        this.f1169c = sn6Var;
        return this;
    }

    public final a36 c(h36 h36Var) {
        this.f1167a = h36Var;
        return this;
    }

    public final l36 e() {
        return new l36(this, null);
    }
}
