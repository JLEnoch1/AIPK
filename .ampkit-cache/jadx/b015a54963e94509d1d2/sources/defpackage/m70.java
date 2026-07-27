package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class m70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24115b;

    public m70(int i, int i2) {
        this.f24114a = i;
        this.f24115b = i2;
    }

    public final int a() {
        return this.f24115b;
    }

    public final int b() {
        return this.f24114a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m70)) {
            return false;
        }
        m70 m70Var = (m70) obj;
        return this.f24114a == m70Var.f24114a && this.f24115b == m70Var.f24115b;
    }

    public final int hashCode() {
        return this.f24114a ^ this.f24115b;
    }

    public final String toString() {
        return this.f24114a + "(" + this.f24115b + ')';
    }
}
