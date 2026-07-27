package y1;

import android.net.Uri;
import com.google.android.exoplayer2.s0;
import java.util.Map;
import q2.d0;
import q2.g0;
import w1.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements d0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14693a = p.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q2.o f14694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s0 f14696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f14698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f14700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final g0 f14701i;

    public e(q2.l lVar, q2.o oVar, int i6, s0 s0Var, int i7, Object obj, long j6, long j7) {
        this.f14701i = new g0(lVar);
        this.f14694b = (q2.o) com.google.android.exoplayer2.util.a.e(oVar);
        this.f14695c = i6;
        this.f14696d = s0Var;
        this.f14697e = i7;
        this.f14698f = obj;
        this.f14699g = j6;
        this.f14700h = j7;
    }

    public final long b() {
        return this.f14701i.q();
    }

    public final long d() {
        return this.f14700h - this.f14699g;
    }

    public final Map e() {
        return this.f14701i.s();
    }

    public final Uri f() {
        return this.f14701i.r();
    }
}
