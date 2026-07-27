package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class oy3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f25083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Double f25084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f25085c;
    private final Double d;

    public oy3(Boolean bool) {
        this(bool, null);
    }

    public Double a() {
        return this.d;
    }

    public Boolean b() {
        return this.f25085c;
    }

    public Double c() {
        return this.f25084b;
    }

    public Boolean d() {
        return this.f25083a;
    }

    public oy3(Boolean bool, Double d) {
        this(bool, d, Boolean.FALSE, null);
    }

    public oy3(Boolean bool, Double d, Boolean bool2, Double d2) {
        this.f25083a = bool;
        this.f25084b = d;
        this.f25085c = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.d = d2;
    }
}
