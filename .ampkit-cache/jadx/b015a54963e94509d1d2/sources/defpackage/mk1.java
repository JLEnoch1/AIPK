package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class mk1 implements b33 {
    public static final b33 d = d(Integer.MAX_VALUE, true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f24256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f24257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f24258c;

    private mk1(int i, boolean z, boolean z2) {
        this.f24256a = i;
        this.f24257b = z;
        this.f24258c = z2;
    }

    public static b33 d(int i, boolean z, boolean z2) {
        return new mk1(i, z, z2);
    }

    @Override // defpackage.b33
    public boolean a() {
        return this.f24258c;
    }

    @Override // defpackage.b33
    public boolean b() {
        return this.f24257b;
    }

    @Override // defpackage.b33
    public int c() {
        return this.f24256a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mk1)) {
            return false;
        }
        mk1 mk1Var = (mk1) obj;
        return this.f24256a == mk1Var.f24256a && this.f24257b == mk1Var.f24257b && this.f24258c == mk1Var.f24258c;
    }

    public int hashCode() {
        return (this.f24256a ^ (this.f24257b ? 4194304 : 0)) ^ (this.f24258c ? 8388608 : 0);
    }
}
