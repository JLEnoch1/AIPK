package y0;

import com.google.android.exoplayer2.y1;
import com.google.common.base.h;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y1 f14658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v.a f14660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y1 f14662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v.a f14664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f14666j;

    public b(long j6, y1 y1Var, int i6, v.a aVar, long j7, y1 y1Var2, int i7, v.a aVar2, long j8, long j9) {
        this.f14657a = j6;
        this.f14658b = y1Var;
        this.f14659c = i6;
        this.f14660d = aVar;
        this.f14661e = j7;
        this.f14662f = y1Var2;
        this.f14663g = i7;
        this.f14664h = aVar2;
        this.f14665i = j8;
        this.f14666j = j9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f14657a == bVar.f14657a && this.f14659c == bVar.f14659c && this.f14661e == bVar.f14661e && this.f14663g == bVar.f14663g && this.f14665i == bVar.f14665i && this.f14666j == bVar.f14666j && h.a(this.f14658b, bVar.f14658b) && h.a(this.f14660d, bVar.f14660d) && h.a(this.f14662f, bVar.f14662f) && h.a(this.f14664h, bVar.f14664h);
    }

    public int hashCode() {
        return h.b(Long.valueOf(this.f14657a), this.f14658b, Integer.valueOf(this.f14659c), this.f14660d, Long.valueOf(this.f14661e), this.f14662f, Integer.valueOf(this.f14663g), this.f14664h, Long.valueOf(this.f14665i), Long.valueOf(this.f14666j));
    }
}
