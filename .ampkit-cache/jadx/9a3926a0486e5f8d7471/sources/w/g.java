package w;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f14102e = new g(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14106d;

    private g(int i6, int i7, int i8, int i9) {
        this.f14103a = i6;
        this.f14104b = i7;
        this.f14105c = i8;
        this.f14106d = i9;
    }

    public static g a(g gVar, g gVar2) {
        return b(Math.max(gVar.f14103a, gVar2.f14103a), Math.max(gVar.f14104b, gVar2.f14104b), Math.max(gVar.f14105c, gVar2.f14105c), Math.max(gVar.f14106d, gVar2.f14106d));
    }

    public static g b(int i6, int i7, int i8, int i9) {
        return (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) ? f14102e : new g(i6, i7, i8, i9);
    }

    public static g c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static g d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return Insets.of(this.f14103a, this.f14104b, this.f14105c, this.f14106d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f14106d == gVar.f14106d && this.f14103a == gVar.f14103a && this.f14105c == gVar.f14105c && this.f14104b == gVar.f14104b;
    }

    public int hashCode() {
        return (((((this.f14103a * 31) + this.f14104b) * 31) + this.f14105c) * 31) + this.f14106d;
    }

    public String toString() {
        return "Insets{left=" + this.f14103a + ", top=" + this.f14104b + ", right=" + this.f14105c + ", bottom=" + this.f14106d + '}';
    }
}
