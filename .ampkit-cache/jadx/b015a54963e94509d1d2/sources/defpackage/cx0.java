package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class cx0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f19960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q83[] f19961c;

    public cx0(int i, int[] iArr, int i2, int i3, int i4) {
        this.f19959a = i;
        this.f19960b = iArr;
        float f = i4;
        this.f19961c = new q83[]{new q83(i2, f), new q83(i3, f)};
    }

    public q83[] a() {
        return this.f19961c;
    }

    public int[] b() {
        return this.f19960b;
    }

    public int c() {
        return this.f19959a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof cx0) && this.f19959a == ((cx0) obj).f19959a;
    }

    public int hashCode() {
        return this.f19959a;
    }
}
