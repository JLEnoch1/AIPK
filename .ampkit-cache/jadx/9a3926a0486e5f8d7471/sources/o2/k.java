package o2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j[] f12673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12674c;

    public k(j... jVarArr) {
        this.f12673b = jVarArr;
        this.f12672a = jVarArr.length;
    }

    public j a(int i6) {
        return this.f12673b[i6];
    }

    public j[] b() {
        return (j[]) this.f12673b.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f12673b, ((k) obj).f12673b);
    }

    public int hashCode() {
        if (this.f12674c == 0) {
            this.f12674c = 527 + Arrays.hashCode(this.f12673b);
        }
        return this.f12674c;
    }
}
